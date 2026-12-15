// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rgc {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(hcc hccVar, gcc gccVar) {
        if (this.c > 0) {
            hccVar.a(this.d, this.e, this.f, this.g, gccVar);
            this.c = 0;
        }
    }

    public final void b(hcc hccVar, long j, int i, int i2, int i3, gcc gccVar) {
        o7f.o("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(hccVar, gccVar);
            }
        }
    }

    public final void c(db4 db4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        db4Var.b(0, 10, bArr);
        db4Var.i();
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
