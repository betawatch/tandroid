// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hpc {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(rkc rkcVar, qkc qkcVar) {
        if (this.c > 0) {
            rkcVar.a(this.d, this.e, this.f, this.g, qkcVar);
            this.c = 0;
        }
    }

    public final void b(rkc rkcVar, long j, int i, int i2, int i3, qkc qkcVar) {
        nif.p("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(rkcVar, qkcVar);
            }
        }
    }

    public final void c(qe4 qe4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        qe4Var.e(0, 10, bArr);
        qe4Var.t();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                r1 = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (r1 == 0) {
            return;
        }
        this.b = true;
    }
}
