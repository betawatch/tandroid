// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q2 extends bzg {
    @Override // bzg
    public final boolean a(o2 o2Var, l2 l2Var, l2 l2Var2) {
        synchronized (o2Var) {
            if (o2Var.b != l2Var) {
                return false;
            }
            o2Var.b = l2Var2;
            return true;
        }
    }

    @Override // bzg
    public final boolean b(u2 u2Var, Object obj, Object obj2) {
        synchronized (u2Var) {
            if (u2Var.a != obj) {
                return false;
            }
            u2Var.a = obj2;
            return true;
        }
    }

    @Override // bzg
    public final boolean c(u2 u2Var, t2 t2Var, t2 t2Var2) {
        synchronized (u2Var) {
            if (u2Var.c != t2Var) {
                return false;
            }
            u2Var.c = t2Var2;
            return true;
        }
    }

    @Override // bzg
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

    @Override // bzg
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

    @Override // bzg
    public final void f(t2 t2Var, t2 t2Var2) {
        t2Var.b = t2Var2;
    }

    @Override // bzg
    public final void g(t2 t2Var, Thread thread) {
        t2Var.a = thread;
    }
}
