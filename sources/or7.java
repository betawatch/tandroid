// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class or7 {
    public float a;
    public float b;
    public jxa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ rr7 g;

    public or7(rr7 rr7Var, float f, float f2) {
        this.g = rr7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            jxa jxaVar = new jxa(new ao4(this.a));
            this.c = jxaVar;
            jxaVar.m = iq1.l(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new l20(this, (byte) 7));
            this.c.a(new lx0(this, (byte) 6));
        }
        jxa jxaVar2 = this.c;
        if (!jxaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            jxaVar2.b = f2;
            jxaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        jxaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        jxa jxaVar = this.c;
        return jxaVar != null && jxaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        jxa jxaVar = this.c;
        if (jxaVar != null && jxaVar.f) {
            jxaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.u1();
    }
}
