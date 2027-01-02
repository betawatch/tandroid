// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q2 extends uyg {
    @Override // uyg
    public final boolean a(o2 o2Var, l2 l2Var, l2 l2Var2) {
        synchronized (o2Var) {
            if (o2Var.b != l2Var) {
                return false;
            }
            o2Var.b = l2Var2;
            return true;
        }
    }

    @Override // uyg
    public final boolean b(u2 u2Var, Object obj, Object obj2) {
        synchronized (u2Var) {
            if (u2Var.a != obj) {
                return false;
            }
            u2Var.a = obj2;
            return true;
        }
    }

    @Override // uyg
    public final boolean c(u2 u2Var, t2 t2Var, t2 t2Var2) {
        synchronized (u2Var) {
            if (u2Var.c != t2Var) {
                return false;
            }
            u2Var.c = t2Var2;
            return true;
        }
    }

    @Override // uyg
    public final l2 d(o2 o2Var) {
        l2 l2Var;
        l2 l2Var2 = l2.d;
        synchronized (o2Var) {
            l2Var = o2Var.b;
            if (l2Var != l2Var2) {
                o2Var.b = l2Var2;
            }
        }
        return l2Var;
    }

    @Override // uyg
    public final t2 e(o2 o2Var) {
        t2 t2Var;
        t2 t2Var2 = t2.c;
        synchronized (o2Var) {
            t2Var = o2Var.c;
            if (t2Var != t2Var2) {
                o2Var.c = t2Var2;
            }
        }
        return t2Var;
    }

    @Override // uyg
    public final void f(t2 t2Var, t2 t2Var2) {
        t2Var.b = t2Var2;
    }

    @Override // uyg
    public final void g(t2 t2Var, Thread thread) {
        t2Var.a = thread;
    }
}
