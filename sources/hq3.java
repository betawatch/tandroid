// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class hq3 extends yob {
    public int c;

    public hq3(int i) {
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
        ake.a(d().getContext(), new cz2("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            dy2 d = d();
            d.getClass();
            fq3 fq3Var = (fq3) d;
            ey2 ey2Var = fq3Var.e;
            Object obj = fq3Var.h;
            qy2 context = ey2Var.getContext();
            Object c = wnd.c(context, obj);
            hy5 hy5Var = null;
            bec c2 = c != wnd.a ? pje.c(ey2Var, context, c) : null;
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
                        hy5Var = (hy5) context2.get(qi5.c);
                    }
                }
                if (hy5Var != null && !hy5Var.isActive()) {
                    CancellationException cancellationException = hy5Var.getCancellationException();
                    c(cancellationException);
                    ey2Var.resumeWith(l3f.a(cancellationException));
                } else if (f != null) {
                    ey2Var.resumeWith(new bj9(f));
                } else {
                    ey2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    wnd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    wnd.a(context, c);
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
