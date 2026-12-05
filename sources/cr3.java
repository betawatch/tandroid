// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class cr3 extends frb {
    public int c;

    public cr3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract wy2 d();

    public Throwable f(Object obj) {
        pr2 pr2Var = obj instanceof pr2 ? (pr2) obj : null;
        if (pr2Var != null) {
            return pr2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        ome.a(d().getContext(), new vz2("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            wy2 d = d();
            d.getClass();
            ar3 ar3Var = (ar3) d;
            xy2 xy2Var = ar3Var.e;
            Object obj = ar3Var.h;
            jz2 context = xy2Var.getContext();
            Object c = mqd.c(context, obj);
            mz5 mz5Var = null;
            ngc c2 = c != mqd.a ? dme.c(xy2Var, context, c) : null;
            try {
                jz2 context2 = xy2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        mz5Var = (mz5) context2.get(tj5.c);
                    }
                }
                if (mz5Var != null && !mz5Var.isActive()) {
                    CancellationException cancellationException = mz5Var.getCancellationException();
                    c(cancellationException);
                    xy2Var.resumeWith(e6f.a(cancellationException));
                } else if (f != null) {
                    xy2Var.resumeWith(new xk9(f));
                } else {
                    xy2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    mqd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    mqd.a(context, c);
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
