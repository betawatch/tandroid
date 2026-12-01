// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class lbc {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(c7c c7cVar, b7c b7cVar) {
        if (this.c > 0) {
            c7cVar.a(this.d, this.e, this.f, this.g, b7cVar);
            this.c = 0;
        }
    }

    public final void b(c7c c7cVar, long j, int i, int i2, int i3, b7c b7cVar) {
        y1f.o("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(c7cVar, b7cVar);
            }
        }
    }

    public final void c(l94 l94Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        l94Var.b(0, 10, bArr);
        l94Var.k();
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
