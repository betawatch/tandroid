// default package

import java.io.InputStream;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        q4f.p(!this.e);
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
