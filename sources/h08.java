// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h08 {
    public float a;
    public float b;
    public a8b c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ k08 g;

    public h08(k08 k08Var, float f, float f2) {
        this.g = k08Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            a8b a8bVar = new a8b(new lt4(this.a));
            this.c = a8bVar;
            a8bVar.m = wr1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new y30(this, (byte) 7));
            this.c.a(new yy0(this, (byte) 6));
        }
        a8b a8bVar2 = this.c;
        if (!a8bVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            a8bVar2.b = f2;
            a8bVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        a8bVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        a8b a8bVar = this.c;
        return a8bVar != null && a8bVar.f;
    }

    public final void c(float f) {
        this.f = true;
        a8b a8bVar = this.c;
        if (a8bVar != null && a8bVar.f) {
            a8bVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
