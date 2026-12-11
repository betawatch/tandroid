// default package

import java.io.InputStream;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class s93 extends InputStream {
    public final o93 a;
    public final u93 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public s93(o93 o93Var, u93 u93Var) {
        this.a = o93Var;
        this.b = u93Var;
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
        g5f.p(!this.e);
        boolean z = this.d;
        o93 o93Var = this.a;
        if (!z) {
            o93Var.open(this.b);
            this.d = true;
        }
        int read = o93Var.read(bArr, i, i2);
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
