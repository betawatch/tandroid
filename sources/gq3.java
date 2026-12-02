// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class gq3 extends zob {
    public int c;

    public gq3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract dy2 d();

    public Throwable f(Object obj) {
        br2 br2Var = obj instanceof br2 ? (br2) obj : null;
        if (br2Var != null) {
            return br2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        bke.a(d().getContext(), new cz2("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            dy2 d = d();
            d.getClass();
            eq3 eq3Var = (eq3) d;
            ey2 ey2Var = eq3Var.e;
            Object obj = eq3Var.h;
            qy2 context = ey2Var.getContext();
            Object c = xnd.c(context, obj);
            gy5 gy5Var = null;
            dec c2 = c != xnd.a ? qje.c(ey2Var, context, c) : null;
            try {
                qy2 context2 = ey2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        gy5Var = (gy5) context2.get(pi5.c);
                    }
                }
                if (gy5Var != null && !gy5Var.isActive()) {
                    CancellationException cancellationException = gy5Var.getCancellationException();
                    c(cancellationException);
                    ey2Var.resumeWith(m3f.a(cancellationException));
                } else if (f != null) {
                    ey2Var.resumeWith(new bj9(f));
                } else {
                    ey2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    xnd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    xnd.a(context, c);
                }
                throw th;
            }
        } catch (Throwable th2) {
            h(th2);
        }
    }

    public void c(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
