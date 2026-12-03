// default package

import java.io.InputStream;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class l93 extends InputStream {
    public final h93 a;
    public final n93 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public l93(h93 h93Var, n93 n93Var) {
        this.a = h93Var;
        this.b = n93Var;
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
        v2f.p(!this.e);
        boolean z = this.d;
        h93 h93Var = this.a;
        if (!z) {
            h93Var.open(this.b);
            this.d = true;
        }
        int read = h93Var.read(bArr, i, i2);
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
