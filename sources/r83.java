// default package

import java.io.InputStream;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class r83 extends InputStream {
    public final n83 a;
    public final t83 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public r83(n83 n83Var, t83 t83Var) {
        this.a = n83Var;
        this.b = t83Var;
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
        y1f.p(!this.e);
        boolean z = this.d;
        n83 n83Var = this.a;
        if (!z) {
            n83Var.open(this.b);
            this.d = true;
        }
        int read = n83Var.read(bArr, i, i2);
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
