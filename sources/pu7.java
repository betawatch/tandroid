// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class pu7 {
    public float a;
    public float b;
    public l1b c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ su7 g;

    public pu7(su7 su7Var, float f, float f2) {
        this.g = su7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            l1b l1bVar = new l1b(new to4(this.a));
            this.c = l1bVar;
            l1bVar.m = xr1.n(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new p20(this, (byte) 7));
            this.c.a(new mx0(this, (byte) 6));
        }
        l1b l1bVar2 = this.c;
        if (!l1bVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            l1bVar2.b = f2;
            l1bVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        l1bVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        l1b l1bVar = this.c;
        return l1bVar != null && l1bVar.f;
    }

    public final void c(float f) {
        this.f = true;
        l1b l1bVar = this.c;
        if (l1bVar != null && l1bVar.f) {
            l1bVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.w1();
    }
}
