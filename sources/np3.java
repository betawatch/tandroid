// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class np3 extends snb {
    public int c;

    public np3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract kx2 d();

    public Throwable f(Object obj) {
        iq2 iq2Var = obj instanceof iq2 ? (iq2) obj : null;
        if (iq2Var != null) {
            return iq2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        tie.a(d().getContext(), new jy2("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            kx2 d = d();
            d.getClass();
            lp3 lp3Var = (lp3) d;
            lx2 lx2Var = lp3Var.e;
            Object obj = lp3Var.h;
            xx2 context = lx2Var.getContext();
            Object c = smd.c(context, obj);
            ix5 ix5Var = null;
            wcc c2 = c != smd.a ? iie.c(lx2Var, context, c) : null;
            try {
                xx2 context2 = lx2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        ix5Var = (ix5) context2.get(sh5.c);
                    }
                }
                if (ix5Var != null && !ix5Var.isActive()) {
                    CancellationException cancellationException = ix5Var.getCancellationException();
                    c(cancellationException);
                    lx2Var.resumeWith(e2f.a(cancellationException));
                } else if (f != null) {
                    lx2Var.resumeWith(new xh9(f));
                } else {
                    lx2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    smd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    smd.a(context, c);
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
