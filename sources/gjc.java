// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gjc {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(wec wecVar, vec vecVar) {
        if (this.c > 0) {
            wecVar.a(this.d, this.e, this.f, this.g, vecVar);
            this.c = 0;
        }
    }

    public final void b(wec wecVar, long j, int i, int i2, int i3, vec vecVar) {
        uaf.o("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(wecVar, vecVar);
            }
        }
    }

    public final void c(ab4 ab4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        ab4Var.b(0, 10, bArr);
        ab4Var.i();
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
