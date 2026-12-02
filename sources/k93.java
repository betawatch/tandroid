// default package

import java.io.InputStream;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class k93 extends InputStream {
    public final g93 a;
    public final m93 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public k93(g93 g93Var, m93 m93Var) {
        this.a = g93Var;
        this.b = m93Var;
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
        w2f.p(!this.e);
        boolean z = this.d;
        g93 g93Var = this.a;
        if (!z) {
            g93Var.open(this.b);
            this.d = true;
        }
        int read = g93Var.read(bArr, i, i2);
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
