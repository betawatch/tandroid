package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends ji0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(w6e w6eVar) {
        this();
        if (w6eVar != null) {
            addTransferListener(w6eVar);
        }
    }

    @Override // ec3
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

    @Override // ji0, ec3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // ec3
    public Uri getUri() {
        return this.uri;
    }

    @Override // ec3
    public long open(kc3 kc3Var) {
        this.uri = kc3Var.a;
        File file = new File(kc3Var.a.getPath());
        String name = file.getName();
        Pattern pattern = hk4.M;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), kl4.q(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(kc3Var.e);
        int length = (int) file.length();
        transferInitializing(kc3Var);
        long j = kc3Var.e;
        long j2 = length;
        if (j > j2) {
            throw new hc3(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = kc3Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(kc3Var);
        long j4 = kc3Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // wb3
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
