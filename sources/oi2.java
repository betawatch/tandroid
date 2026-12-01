// default package

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class oi2 extends InputStream {
    public final n83 a;
    public final byte[] b = new byte[1];
    public long c;

    public oi2(n83 n83Var, t83 t83Var) {
        this.a = n83Var;
        try {
            this.c = n83Var.open(t83Var);
        } catch (IOException e) {
            rmb.h(e);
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
        n83 n83Var = this.a;
        byte[] bArr = this.b;
        int read = n83Var.read(bArr, 0, 1);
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
