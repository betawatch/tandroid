// default package

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
