// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class b5f {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(e0f e0fVar, d0f d0fVar) {
        if (this.c > 0) {
            e0fVar.a(this.d, this.e, this.f, this.g, d0fVar);
            this.c = 0;
        }
    }

    public final void b(e0f e0fVar, long j, int i, int i2, int i3, d0f d0fVar) {
        wyh.p("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(e0fVar, d0fVar);
            }
        }
    }

    public final void c(yb4 yb4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        yb4Var.e(0, 10, bArr);
        yb4Var.t();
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
