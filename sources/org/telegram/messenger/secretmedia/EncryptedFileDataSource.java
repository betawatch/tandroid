package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends sf0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(m5c m5cVar) {
        this();
        if (m5cVar != null) {
            addTransferListener(m5cVar);
        }
    }

    @Override // q73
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

    @Override // sf0, q73
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // q73
    public Uri getUri() {
        return this.uri;
    }

    @Override // q73
    public long open(w73 w73Var) {
        this.uri = w73Var.a;
        File file = new File(w73Var.a.getPath());
        String name = file.getName();
        Pattern pattern = tc4.J;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), me4.o(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(w73Var.e);
        int length = (int) file.length();
        transferInitializing(w73Var);
        long j = w73Var.e;
        long j2 = length;
        if (j > j2) {
            throw new t73(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = w73Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(w73Var);
        long j4 = w73Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // i73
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
