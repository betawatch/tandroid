// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kt7 {
    public float a;
    public float b;
    public nza c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ nt7 g;

    public kt7(nt7 nt7Var, float f, float f2) {
        this.g = nt7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            nza nzaVar = new nza(new vo4(this.a));
            this.c = nzaVar;
            nzaVar.m = ds1.n(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        nza nzaVar2 = this.c;
        if (!nzaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            nzaVar2.b = f2;
            nzaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        nzaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        nza nzaVar = this.c;
        return nzaVar != null && nzaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        nza nzaVar = this.c;
        if (nzaVar != null && nzaVar.f) {
            nzaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.y1();
    }
}
