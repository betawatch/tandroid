// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uu7 {
    public float a;
    public float b;
    public sza c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ xu7 g;

    public uu7(xu7 xu7Var, float f, float f2) {
        this.g = xu7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            sza szaVar = new sza(new pp4(this.a));
            this.c = szaVar;
            szaVar.m = oq1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new j30(this, (byte) 7));
            this.c.a(new yx0(this, (byte) 6));
        }
        sza szaVar2 = this.c;
        if (!szaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            szaVar2.b = f2;
            szaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        szaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        sza szaVar = this.c;
        return szaVar != null && szaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        sza szaVar = this.c;
        if (szaVar != null && szaVar.f) {
            szaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
