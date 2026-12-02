package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends pg0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

    @Override // g93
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

    @Override // pg0, g93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // g93
    public Uri getUri() {
        return this.uri;
    }

    @Override // g93
    public long open(m93 m93Var) {
        this.uri = m93Var.a;
        File file = new File(m93Var.a.getPath());
        String name = file.getName();
        Pattern pattern = qe4.J;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), jg4.o(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(m93Var.e);
        int length = (int) file.length();
        transferInitializing(m93Var);
        long j = m93Var.e;
        long j2 = length;
        if (j > j2) {
            throw new j93(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = m93Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(m93Var);
        long j4 = m93Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // y83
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
