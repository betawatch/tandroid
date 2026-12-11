// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class js7 {
    public float a;
    public float b;
    public zxa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ ms7 g;

    public js7(ms7 ms7Var, float f, float f2) {
        this.g = ms7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            zxa zxaVar = new zxa(new eo4(this.a));
            this.c = zxaVar;
            zxaVar.m = kq1.l(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        zxa zxaVar2 = this.c;
        if (!zxaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            zxaVar2.b = f2;
            zxaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        zxaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        zxa zxaVar = this.c;
        return zxaVar != null && zxaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        zxa zxaVar = this.c;
        if (zxaVar != null && zxaVar.f) {
            zxaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.z1();
    }
}
