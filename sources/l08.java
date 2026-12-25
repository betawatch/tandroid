// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l08 {
    public float a;
    public float b;
    public h8b c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ o08 g;

    public l08(o08 o08Var, float f, float f2) {
        this.g = o08Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            h8b h8bVar = new h8b(new rt4(this.a));
            this.c = h8bVar;
            h8bVar.m = bs1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new a40(this, (byte) 7));
            this.c.a(new cz0(this, (byte) 6));
        }
        h8b h8bVar2 = this.c;
        if (!h8bVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            h8bVar2.b = f2;
            h8bVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        h8bVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        h8b h8bVar = this.c;
        return h8bVar != null && h8bVar.f;
    }

    public final void c(float f) {
        this.f = true;
        h8b h8bVar = this.c;
        if (h8bVar != null && h8bVar.f) {
            h8bVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
