// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ecc {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(v7c v7cVar, u7c u7cVar) {
        if (this.c > 0) {
            v7cVar.a(this.d, this.e, this.f, this.g, u7cVar);
            this.c = 0;
        }
    }

    public final void b(v7c v7cVar, long j, int i, int i2, int i3, u7c u7cVar) {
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
                a(v7cVar, u7cVar);
            }
        }
    }

    public final void c(ga4 ga4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        ga4Var.b(0, 10, bArr);
        ga4Var.h();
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
