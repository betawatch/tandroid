package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends ah0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(ufc ufcVar) {
        this();
        if (ufcVar != null) {
            addTransferListener(ufcVar);
        }
    }

    @Override // x93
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

    @Override // ah0, x93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // x93
    public Uri getUri() {
        return this.uri;
    }

    @Override // x93
    public long open(da3 da3Var) {
        this.uri = da3Var.a;
        File file = new File(da3Var.a.getPath());
        String name = file.getName();
        Pattern pattern = uf4.J;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), ho4.o(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(da3Var.e);
        int length = (int) file.length();
        transferInitializing(da3Var);
        long j = da3Var.e;
        long j2 = length;
        if (j > j2) {
            throw new aa3(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = da3Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(da3Var);
        long j4 = da3Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // p93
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
