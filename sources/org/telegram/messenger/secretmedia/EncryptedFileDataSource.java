package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends mi0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(snc sncVar) {
        this();
        if (sncVar != null) {
            addTransferListener(sncVar);
        }
    }

    @Override // mc3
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

    @Override // mi0, mc3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // mc3
    public Uri getUri() {
        return this.uri;
    }

    @Override // mc3
    public long open(sc3 sc3Var) {
        this.uri = sc3Var.a;
        File file = new File(sc3Var.a.getPath());
        String name = file.getName();
        Pattern pattern = ok4.M;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), rl4.q(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(sc3Var.e);
        int length = (int) file.length();
        transferInitializing(sc3Var);
        long j = sc3Var.e;
        long j2 = length;
        if (j > j2) {
            throw new pc3(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = sc3Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(sc3Var);
        long j4 = sc3Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // ec3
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
