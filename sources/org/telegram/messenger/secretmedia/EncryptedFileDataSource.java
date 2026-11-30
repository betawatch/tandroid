package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends sf0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(t6c t6cVar) {
        this();
        if (t6cVar != null) {
            addTransferListener(t6cVar);
        }
    }

    @Override // t73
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

    @Override // sf0, t73
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // t73
    public Uri getUri() {
        return this.uri;
    }

    @Override // t73
    public long open(z73 z73Var) {
        this.uri = z73Var.a;
        File file = new File(z73Var.a.getPath());
        String name = file.getName();
        Pattern pattern = zc4.J;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), se4.p(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(z73Var.e);
        int length = (int) file.length();
        transferInitializing(z73Var);
        long j = z73Var.e;
        long j2 = length;
        if (j > j2) {
            throw new w73(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = z73Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(z73Var);
        long j4 = z73Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // l73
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
