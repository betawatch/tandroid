// default package

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tl2 extends InputStream {
    public final ec3 a;
    public final byte[] b = new byte[1];
    public long c;

    public tl2(ec3 ec3Var, kc3 kc3Var) {
        this.a = ec3Var;
        try {
            this.c = ec3Var.open(kc3Var);
        } catch (IOException e) {
            zwd.j(e);
            throw null;
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) this.c;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        ec3 ec3Var = this.a;
        byte[] bArr = this.b;
        int read = ec3Var.read(bArr, 0, 1);
        this.c--;
        if (read == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int read = this.a.read(bArr, i, i2);
        this.c -= read;
        return read;
    }
}
