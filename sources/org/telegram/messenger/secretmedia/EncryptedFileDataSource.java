package org.telegram.messenger.secretmedia;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Pattern;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class EncryptedFileDataSource extends mi0 {
    private int bytesRemaining;
    EncryptedFileInputStream fileInputStream;
    private boolean opened;
    private Uri uri;

    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
    public static class EncryptedFileDataSourceException extends IOException {
        public EncryptedFileDataSourceException(Throwable th) {
            super(th);
        }
    }

    @Deprecated
    public EncryptedFileDataSource(kmc kmcVar) {
        this();
        if (kmcVar != null) {
            addTransferListener(kmcVar);
        }
    }

    @Override // kc3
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

    @Override // mi0, kc3
    public Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    @Override // kc3
    public Uri getUri() {
        return this.uri;
    }

    @Override // kc3
    public long open(qc3 qc3Var) {
        this.uri = qc3Var.a;
        File file = new File(qc3Var.a.getPath());
        String name = file.getName();
        Pattern pattern = mk4.M;
        EncryptedFileInputStream encryptedFileInputStream = new EncryptedFileInputStream(file, new File(a.b.getCacheDir(), pl4.q(name, ".key")));
        this.fileInputStream = encryptedFileInputStream;
        encryptedFileInputStream.skip(qc3Var.e);
        int length = (int) file.length();
        transferInitializing(qc3Var);
        long j = qc3Var.e;
        long j2 = length;
        if (j > j2) {
            throw new nc3(2008);
        }
        int i = (int) (j2 - j);
        this.bytesRemaining = i;
        long j3 = qc3Var.f;
        if (j3 != -1) {
            this.bytesRemaining = (int) Math.min(i, j3);
        }
        this.opened = true;
        transferStarted(qc3Var);
        long j4 = qc3Var.f;
        return j4 != -1 ? j4 : this.bytesRemaining;
    }

    @Override // cc3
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
