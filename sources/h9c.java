// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class h9c {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(y4c y4cVar, x4c x4cVar) {
        if (this.c > 0) {
            y4cVar.a(this.d, this.e, this.f, this.g, x4cVar);
            this.c = 0;
        }
    }

    public final void b(y4c y4cVar, long j, int i, int i2, int i3, x4c x4cVar) {
        kze.o("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(y4cVar, x4cVar);
            }
        }
    }

    public final void c(i94 i94Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        i94Var.b(0, 10, bArr);
        i94Var.h();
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
