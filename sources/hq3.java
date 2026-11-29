// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class hq3 extends wmb {
    public int c;

    public hq3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract fy2 d();

    public Throwable f(Object obj) {
        er2 er2Var = obj instanceof er2 ? (er2) obj : null;
        if (er2Var != null) {
            return er2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        hhe.a(d().getContext(), new ez2("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            fy2 d = d();
            d.getClass();
            fq3 fq3Var = (fq3) d;
            gy2 gy2Var = fq3Var.e;
            Object obj = fq3Var.h;
            sy2 context = gy2Var.getContext();
            Object c = lld.c(context, obj);
            ax5 ax5Var = null;
            acc c2 = c != lld.a ? wge.c(gy2Var, context, c) : null;
            try {
                sy2 context2 = gy2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        ax5Var = (ax5) context2.get(jh5.c);
                    }
                }
                if (ax5Var != null && !ax5Var.isActive()) {
                    CancellationException cancellationException = ax5Var.getCancellationException();
                    c(cancellationException);
                    gy2Var.resumeWith(w0f.a(cancellationException));
                } else if (f != null) {
                    gy2Var.resumeWith(new ah9(f));
                } else {
                    gy2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    lld.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    lld.a(context, c);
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
