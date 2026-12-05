// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ir7 {
    public float a;
    public float b;
    public axa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ lr7 g;

    public ir7(lr7 lr7Var, float f, float f2) {
        this.g = lr7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            axa axaVar = new axa(new zn4(this.a));
            this.c = axaVar;
            axaVar.m = cq1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new g20(this, (byte) 7));
            this.c.a(new gx0(this, (byte) 6));
        }
        axa axaVar2 = this.c;
        if (!axaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            axaVar2.b = f2;
            axaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        axaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        axa axaVar = this.c;
        return axaVar != null && axaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        axa axaVar = this.c;
        if (axaVar != null && axaVar.f) {
            axaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.r1();
    }
}
