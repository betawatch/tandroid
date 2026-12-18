// default package

import java.io.InputStream;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mb3 extends InputStream {
    public final ib3 a;
    public final ob3 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public mb3(ib3 ib3Var, ob3 ob3Var) {
        this.a = ib3Var;
        this.b = ob3Var;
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
        nif.q(!this.e);
        boolean z = this.d;
        ib3 ib3Var = this.a;
        if (!z) {
            ib3Var.open(this.b);
            this.d = true;
        }
        int read = ib3Var.read(bArr, i, i2);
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
