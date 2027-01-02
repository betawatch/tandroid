// default package

import java.io.InputStream;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t63 extends InputStream {
    public final p63 a;
    public final v63 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public t63(p63 p63Var, v63 v63Var) {
        this.a = p63Var;
        this.b = v63Var;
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
        d7i.q(!this.e);
        boolean z = this.d;
        p63 p63Var = this.a;
        if (!z) {
            p63Var.open(this.b);
            this.d = true;
        }
        int read = p63Var.read(bArr, i, i2);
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
