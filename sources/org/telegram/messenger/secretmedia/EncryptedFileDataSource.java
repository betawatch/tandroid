package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends ji0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(k5e k5eVar) {
        this();
        if (k5eVar != null) {
            addTransferListener(k5eVar);
        }
    }

    @Override // dc3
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

    @Override // ji0, dc3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // dc3
    public Uri getUri() {
        return this.uri;
    }

    @Override // dc3
    public long open(jc3 jc3Var) {
        this.uri = jc3Var.a;
        File file = new File(jc3Var.a.getPath());
        String name = file.getName();
        Pattern pattern = gk4.M;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), jl4.q(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(jc3Var.e);
        int length = (int) file.length();
        transferInitializing(jc3Var);
        long j = jc3Var.e;
        long j2 = length;
        if (j > j2) {
            throw new gc3(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = jc3Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(jc3Var);
        long j4 = jc3Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // vb3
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
