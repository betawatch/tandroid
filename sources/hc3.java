// default package

import java.io.InputStream;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hc3 extends InputStream {
    public final dc3 a;
    public final jc3 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public hc3(dc3 dc3Var, jc3 jc3Var) {
        this.a = dc3Var;
        this.b = jc3Var;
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
        v2h.q(!this.e);
        boolean z = this.d;
        dc3 dc3Var = this.a;
        if (!z) {
            dc3Var.open(this.b);
            this.d = true;
        }
        int read = dc3Var.read(bArr, i, i2);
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
