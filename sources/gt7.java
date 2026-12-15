// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gt7 {
    public float a;
    public float b;
    public jza c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ jt7 g;

    public gt7(jt7 jt7Var, float f, float f2) {
        this.g = jt7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            jza jzaVar = new jza(new so4(this.a));
            this.c = jzaVar;
            jzaVar.m = ds1.n(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        jza jzaVar2 = this.c;
        if (!jzaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            jzaVar2.b = f2;
            jzaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        jzaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        jza jzaVar = this.c;
        return jzaVar != null && jzaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        jza jzaVar = this.c;
        if (jzaVar != null && jzaVar.f) {
            jzaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.y1();
    }
}
