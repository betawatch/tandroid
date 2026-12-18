// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class b35 implements Cloneable {
    public final d35 a;
    public d35 b;

    public b35(d35 d35Var) {
        this.a = d35Var;
        if (d35Var.g()) {
            nn6.k("Default instance must be immutable.");
            throw null;
        }
        this.b = d35Var.i();
    }

    public final d35 a() {
        d35 b = b();
        b.getClass();
        if (d35.f(b, true)) {
            return b;
        }
        throw new esc();
    }

    public final d35 b() {
        boolean g = this.b.g();
        d35 d35Var = this.b;
        if (!g) {
            return d35Var;
        }
        d35Var.getClass();
        oc9 oc9Var = oc9.c;
        oc9Var.getClass();
        oc9Var.a(d35Var.getClass()).c(d35Var);
        d35Var.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        d35 i = this.a.i();
        d35 d35Var = this.b;
        oc9 oc9Var = oc9.c;
        oc9Var.getClass();
        oc9Var.a(i.getClass()).b(i, d35Var);
        this.b = i;
    }

    public final Object clone() {
        b35 b35Var = (b35) this.a.c(5);
        b35Var.b = b();
        return b35Var;
    }
}
