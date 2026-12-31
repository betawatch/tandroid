// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hdf {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(m8f m8fVar, l8f l8fVar) {
        if (this.c > 0) {
            m8fVar.a(this.d, this.e, this.f, this.g, l8fVar);
            this.c = 0;
        }
    }

    public final void b(m8f m8fVar, long j, int i, int i2, int i3, l8f l8fVar) {
        a7i.p("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(m8fVar, l8fVar);
            }
        }
    }

    public final void c(x94 x94Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        x94Var.c(0, 10, bArr);
        x94Var.t();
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
