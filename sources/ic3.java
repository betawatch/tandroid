// default package

import java.io.InputStream;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ic3 extends InputStream {
    public final ec3 a;
    public final kc3 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public ic3(ec3 ec3Var, kc3 kc3Var) {
        this.a = ec3Var;
        this.b = kc3Var;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.e) {
            return;
        }
        this.a.close();
        this.e = true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        i4h.q(!this.e);
        boolean z = this.d;
        ec3 ec3Var = this.a;
        if (!z) {
            ec3Var.open(this.b);
            this.d = true;
        }
        int read = ec3Var.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        return read;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
