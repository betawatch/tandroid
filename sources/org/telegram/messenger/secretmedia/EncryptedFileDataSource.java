package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends jh0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(m9f m9fVar) {
        this();
        if (m9fVar != null) {
            addTransferListener(m9fVar);
        }
    }

    @Override // p63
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

    @Override // jh0, p63
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // p63
    public Uri getUri() {
        return this.uri;
    }

    @Override // p63
    public long open(v63 v63Var) {
        this.uri = v63Var.a;
        File file = new File(v63Var.a.getPath());
        String name = file.getName();
        Pattern pattern = sc4.M;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), vd4.r(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(v63Var.e);
        int length = (int) file.length();
        transferInitializing(v63Var);
        long j = v63Var.e;
        long j2 = length;
        if (j > j2) {
            throw new s63(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = v63Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(v63Var);
        long j4 = v63Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // h63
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
