// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oq7 {
    public float a;
    public float b;
    public ata c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ rq7 g;

    public oq7(rq7 rq7Var, float f, float f2) {
        this.g = rq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            ata ataVar = new ata(new dn4(this.a));
            this.c = ataVar;
            ataVar.m = vp1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new e30(this, (byte) 7));
            this.c.a(new nx0(this, (byte) 6));
        }
        ata ataVar2 = this.c;
        if (!ataVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            ataVar2.b = f2;
            ataVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        ataVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        ata ataVar = this.c;
        return ataVar != null && ataVar.f;
    }

    public final void c(float f) {
        this.f = true;
        ata ataVar = this.c;
        if (ataVar != null && ataVar.f) {
            ataVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
