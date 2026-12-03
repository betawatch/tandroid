// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dcc {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(u7c u7cVar, t7c t7cVar) {
        if (this.c > 0) {
            u7cVar.a(this.d, this.e, this.f, this.g, t7cVar);
            this.c = 0;
        }
    }

    public final void b(u7c u7cVar, long j, int i, int i2, int i3, t7c t7cVar) {
        v2f.o("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(u7cVar, t7cVar);
            }
        }
    }

    public final void c(fa4 fa4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        fa4Var.b(0, 10, bArr);
        fa4Var.h();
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
