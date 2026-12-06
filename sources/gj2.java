// default package

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gj2 extends InputStream {
    public final l93 a;
    public final byte[] b = new byte[1];
    public long c;

    public gj2(l93 l93Var, r93 r93Var) {
        this.a = l93Var;
        try {
            this.c = l93Var.open(r93Var);
        } catch (IOException e) {
            fpb.d(e);
            throw null;
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) this.c;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        l93 l93Var = this.a;
        byte[] bArr = this.b;
        int read = l93Var.read(bArr, 0, 1);
        this.c--;
        if (read == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int read = this.a.read(bArr, i, i2);
        this.c -= read;
        return read;
    }
}
