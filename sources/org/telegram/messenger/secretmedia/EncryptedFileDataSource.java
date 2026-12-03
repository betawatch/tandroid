package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends qg0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(t8c t8cVar) {
        this();
        if (t8cVar != null) {
            addTransferListener(t8cVar);
        }
    }

    @Override // h93
    public void close() {
        try {
            this.fileInputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (this.opened) {
            this.opened = false;
            transferEnded();
        }
        this.fileInputStream = null;
        this.uri = null;
    }

    @Override // qg0, h93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // h93
    public Uri getUri() {
        return this.uri;
    }

    @Override // h93
    public long open(n93 n93Var) {
        this.uri = n93Var.a;
        File file = new File(n93Var.a.getPath());
        String name = file.getName();
        Pattern pattern = qe4.J;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), en4.o(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(n93Var.e);
        int length = (int) file.length();
        transferInitializing(n93Var);
        long j = n93Var.e;
        long j2 = length;
        if (j > j2) {
            throw new k93(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = n93Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(n93Var);
        long j4 = n93Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // z83
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.bytesRemaining;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        try {
            this.fileInputStream.read(bArr, i, min);
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.bytesRemaining -= min;
        bytesTransferred(min);
        return min;
    }

    public EncryptedFileDataSource() {
        super(false);
    }
}
