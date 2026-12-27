// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e9e {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(m4e m4eVar, l4e l4eVar) {
        if (this.c > 0) {
            m4eVar.a(this.d, this.e, this.f, this.g, l4eVar);
            this.c = 0;
        }
    }

    public final void b(m4e m4eVar, long j, int i, int i2, int i3, l4e l4eVar) {
        v2h.p("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(m4eVar, l4eVar);
            }
        }
    }

    public final void c(mf4 mf4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        mf4Var.b(0, 10, bArr);
        mf4Var.s();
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
