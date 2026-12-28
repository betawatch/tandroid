// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pt7 {
    public float a;
    public float b;
    public xxa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ st7 g;

    public pt7(st7 st7Var, float f, float f2) {
        this.g = st7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            xxa xxaVar = new xxa(new op4(this.a));
            this.c = xxaVar;
            xxaVar.m = mq1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new j30(this, (byte) 7));
            this.c.a(new yx0(this, (byte) 6));
        }
        xxa xxaVar2 = this.c;
        if (!xxaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            xxaVar2.b = f2;
            xxaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        xxaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        xxa xxaVar = this.c;
        return xxaVar != null && xxaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        xxa xxaVar = this.c;
        if (xxaVar != null && xxaVar.f) {
            xxaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
