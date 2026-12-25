// default package

import java.io.InputStream;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oc3 extends InputStream {
    public final kc3 a;
    public final qc3 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public oc3(kc3 kc3Var, qc3 qc3Var) {
        this.a = kc3Var;
        this.b = qc3Var;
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
        tjf.q(!this.e);
        boolean z = this.d;
        kc3 kc3Var = this.a;
        if (!z) {
            kc3Var.open(this.b);
            this.d = true;
        }
        int read = kc3Var.read(bArr, i, i2);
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
