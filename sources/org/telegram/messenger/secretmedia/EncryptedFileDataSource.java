package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends vg0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(nac nacVar) {
        this();
        if (nacVar != null) {
            addTransferListener(nacVar);
        }
    }

    @Override // l93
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

    @Override // vg0, l93
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // l93
    public Uri getUri() {
        return this.uri;
    }

    @Override // l93
    public long open(r93 r93Var) {
        this.uri = r93Var.a;
        File file = new File(r93Var.a.getPath());
        String name = file.getName();
        Pattern pattern = df4.J;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), xg4.o(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(r93Var.e);
        int length = (int) file.length();
        transferInitializing(r93Var);
        long j = r93Var.e;
        long j2 = length;
        if (j > j2) {
            throw new o93(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = r93Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(r93Var);
        long j4 = r93Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // d93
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
