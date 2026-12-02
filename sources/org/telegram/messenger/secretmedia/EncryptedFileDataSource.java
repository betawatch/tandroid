package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends cg0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(a8c a8cVar) {
        this();
        if (a8cVar != null) {
            addTransferListener(a8cVar);
        }
    }

    @Override // n83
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

    @Override // cg0, n83
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // n83
    public Uri getUri() {
        return this.uri;
    }

    @Override // n83
    public long open(t83 t83Var) {
        this.uri = t83Var.a;
        File file = new File(t83Var.a.getPath());
        String name = file.getName();
        Pattern pattern = ud4.J;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), nf4.p(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(t83Var.e);
        int length = (int) file.length();
        transferInitializing(t83Var);
        long j = t83Var.e;
        long j2 = length;
        if (j > j2) {
            throw new q83(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = t83Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(t83Var);
        long j4 = t83Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // f83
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
