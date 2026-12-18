// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mz7 {
    public float a;
    public float b;
    public j7b c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ pz7 g;

    public mz7(pz7 pz7Var, float f, float f2) {
        this.g = pz7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            j7b j7bVar = new j7b(new ns4(this.a));
            this.c = j7bVar;
            j7bVar.m = fr1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new z20(this, (byte) 7));
            this.c.a(new ey0(this, (byte) 6));
        }
        j7b j7bVar2 = this.c;
        if (!j7bVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            j7bVar2.b = f2;
            j7bVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        j7bVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        j7b j7bVar = this.c;
        return j7bVar != null && j7bVar.f;
    }

    public final void c(float f) {
        this.f = true;
        j7b j7bVar = this.c;
        if (j7bVar != null && j7bVar.f) {
            j7bVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.F1();
    }
}
