package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends ah0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(fdc fdcVar) {
        this();
        if (fdcVar != null) {
            addTransferListener(fdcVar);
        }
    }

    @Override // ca3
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

    @Override // ah0, ca3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // ca3
    public Uri getUri() {
        return this.uri;
    }

    @Override // ca3
    public long open(ia3 ia3Var) {
        this.uri = ia3Var.a;
        File file = new File(ia3Var.a.getPath());
        String name = file.getName();
        Pattern pattern = xf4.J;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), jo4.o(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(ia3Var.e);
        int length = (int) file.length();
        transferInitializing(ia3Var);
        long j = ia3Var.e;
        long j2 = length;
        if (j > j2) {
            throw new fa3(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = ia3Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(ia3Var);
        long j4 = ia3Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // u93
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
