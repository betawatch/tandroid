package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends lh0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(olc olcVar) {
        this();
        if (olcVar != null) {
            addTransferListener(olcVar);
        }
    }

    @Override // ib3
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

    @Override // lh0, ib3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // ib3
    public Uri getUri() {
        return this.uri;
    }

    @Override // ib3
    public long open(ob3 ob3Var) {
        this.uri = ob3Var.a;
        File file = new File(ob3Var.a.getPath());
        String name = file.getName();
        Pattern pattern = kj4.M;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), nk4.q(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(ob3Var.e);
        int length = (int) file.length();
        transferInitializing(ob3Var);
        long j = ob3Var.e;
        long j2 = length;
        if (j > j2) {
            throw new lb3(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = ob3Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(ob3Var);
        long j4 = ob3Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // ab3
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
