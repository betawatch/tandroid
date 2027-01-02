// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bo7 {
    public float a;
    public float b;
    public eoa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ eo7 g;

    public bo7(eo7 eo7Var, float f, float f2) {
        this.g = eo7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            eoa eoaVar = new eoa(new jl4(this.a));
            this.c = eoaVar;
            eoaVar.m = op1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new d30(this, (byte) 7));
            this.c.a(new jx0(this, (byte) 6));
        }
        eoa eoaVar2 = this.c;
        if (!eoaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            eoaVar2.b = f2;
            eoaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        eoaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        eoa eoaVar = this.c;
        return eoaVar != null && eoaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        eoa eoaVar = this.c;
        if (eoaVar != null && eoaVar.f) {
            eoaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
