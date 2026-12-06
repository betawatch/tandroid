// default package

import java.io.InputStream;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class p93 extends InputStream {
    public final l93 a;
    public final r93 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public p93(l93 l93Var, r93 r93Var) {
        this.a = l93Var;
        this.b = r93Var;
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
        u4f.p(!this.e);
        boolean z = this.d;
        l93 l93Var = this.a;
        if (!z) {
            l93Var.open(this.b);
            this.d = true;
        }
        int read = l93Var.read(bArr, i, i2);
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
