// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j1f {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(axe axeVar, zwe zweVar) {
        if (this.c > 0) {
            axeVar.a(this.d, this.e, this.f, this.g, zweVar);
            this.c = 0;
        }
    }

    public final void b(axe axeVar, long j, int i, int i2, int i3, zwe zweVar) {
        evh.p("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(axeVar, zweVar);
            }
        }
    }

    public final void c(xb4 xb4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        xb4Var.e(0, 10, bArr);
        xb4Var.t();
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
