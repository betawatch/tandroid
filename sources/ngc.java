// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ngc {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(dcc dccVar, ccc cccVar) {
        if (this.c > 0) {
            dccVar.a(this.d, this.e, this.f, this.g, cccVar);
            this.c = 0;
        }
    }

    public final void b(dcc dccVar, long j, int i, int i2, int i3, ccc cccVar) {
        k7f.o("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(dccVar, cccVar);
            }
        }
    }

    public final void c(cb4 cb4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        cb4Var.b(0, 10, bArr);
        cb4Var.i();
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
