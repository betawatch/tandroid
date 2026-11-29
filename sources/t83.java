// default package

import java.io.InputStream;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t83 extends InputStream {
    public final p83 a;
    public final v83 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public t83(p83 p83Var, v83 v83Var) {
        this.a = p83Var;
        this.b = v83Var;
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
        kze.p(!this.e);
        boolean z = this.d;
        p83 p83Var = this.a;
        if (!z) {
            p83Var.open(this.b);
            this.d = true;
        }
        int read = p83Var.read(bArr, i, i2);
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
