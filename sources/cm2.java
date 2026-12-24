// default package

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cm2 extends InputStream {
    public final mc3 a;
    public final byte[] b = new byte[1];
    public long c;

    public cm2(mc3 mc3Var, sc3 sc3Var) {
        this.a = mc3Var;
        try {
            this.c = mc3Var.open(sc3Var);
        } catch (IOException e) {
            w5c.m(e);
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
        mc3 mc3Var = this.a;
        byte[] bArr = this.b;
        int read = mc3Var.read(bArr, 0, 1);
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
