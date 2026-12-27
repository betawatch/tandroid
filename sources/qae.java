// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qae {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(z5e z5eVar, y5e y5eVar) {
        if (this.c > 0) {
            z5eVar.a(this.d, this.e, this.f, this.g, y5eVar);
            this.c = 0;
        }
    }

    public final void b(z5e z5eVar, long j, int i, int i2, int i3, y5e y5eVar) {
        i4h.p("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(z5eVar, y5eVar);
            }
        }
    }

    public final void c(nf4 nf4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        nf4Var.b(0, 10, bArr);
        nf4Var.s();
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
