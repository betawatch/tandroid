// default package

import java.io.InputStream;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ga3 extends InputStream {
    public final ca3 a;
    public final ia3 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public ga3(ca3 ca3Var, ia3 ia3Var) {
        this.a = ca3Var;
        this.b = ia3Var;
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
        o7f.p(!this.e);
        boolean z = this.d;
        ca3 ca3Var = this.a;
        if (!z) {
            ca3Var.open(this.b);
            this.d = true;
        }
        int read = ca3Var.read(bArr, i, i2);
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
