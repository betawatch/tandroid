// default package

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sl2 extends InputStream {
    public final dc3 a;
    public final byte[] b = new byte[1];
    public long c;

    public sl2(dc3 dc3Var, jc3 jc3Var) {
        this.a = dc3Var;
        try {
            this.c = dc3Var.open(jc3Var);
        } catch (IOException e) {
            mvd.j(e);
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
        dc3 dc3Var = this.a;
        byte[] bArr = this.b;
        int read = dc3Var.read(bArr, 0, 1);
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
