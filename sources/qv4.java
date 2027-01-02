// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class qv4 implements Cloneable {
    public final sv4 a;
    public sv4 b;

    public qv4(sv4 sv4Var) {
        this.a = sv4Var;
        if (sv4Var.g()) {
            ld6.l("Default instance must be immutable.");
            throw null;
        }
        this.b = sv4Var.i();
    }

    public final sv4 a() {
        sv4 b = b();
        b.getClass();
        if (sv4.f(b, true)) {
            return b;
        }
        throw new dgf();
    }

    public final sv4 b() {
        boolean g = this.b.g();
        sv4 sv4Var = this.b;
        if (!g) {
            return sv4Var;
        }
        sv4Var.getClass();
        hy8 hy8Var = hy8.c;
        hy8Var.getClass();
        hy8Var.a(sv4Var.getClass()).c(sv4Var);
        sv4Var.h();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        sv4 i = this.a.i();
        sv4 sv4Var = this.b;
        hy8 hy8Var = hy8.c;
        hy8Var.getClass();
        hy8Var.a(i.getClass()).b(i, sv4Var);
        this.b = i;
    }

    public final Object clone() {
        qv4 qv4Var = (qv4) this.a.c(5);
        qv4Var.b = b();
        return qv4Var;
    }
}
