// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v08 {
    public float a;
    public float b;
    public z8b c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ y08 g;

    public v08(y08 y08Var, float f, float f2) {
        this.g = y08Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            z8b z8bVar = new z8b(new mt4(this.a));
            this.c = z8bVar;
            z8bVar.m = xr1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new y30(this, (byte) 7));
            this.c.a(new yy0(this, (byte) 6));
        }
        z8b z8bVar2 = this.c;
        if (!z8bVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            z8bVar2.b = f2;
            z8bVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        z8bVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        z8b z8bVar = this.c;
        return z8bVar != null && z8bVar.f;
    }

    public final void c(float f) {
        this.f = true;
        z8b z8bVar = this.c;
        if (z8bVar != null && z8bVar.f) {
            z8bVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
