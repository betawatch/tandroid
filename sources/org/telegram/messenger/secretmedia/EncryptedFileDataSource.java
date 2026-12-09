package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends ah0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(hbc hbcVar) {
        this();
        if (hbcVar != null) {
            addTransferListener(hbcVar);
        }
    }

    @Override // q93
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

    @Override // ah0, q93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // q93
    public Uri getUri() {
        return this.uri;
    }

    @Override // q93
    public long open(w93 w93Var) {
        this.uri = w93Var.a;
        File file = new File(w93Var.a.getPath());
        String name = file.getName();
        Pattern pattern = hf4.J;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), bh4.o(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(w93Var.e);
        int length = (int) file.length();
        transferInitializing(w93Var);
        long j = w93Var.e;
        long j2 = length;
        if (j > j2) {
            throw new t93(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = w93Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(w93Var);
        long j4 = w93Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // i93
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
