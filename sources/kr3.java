// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class kr3 extends hsb {
    public int c;

    public kr3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract gz2 d();

    public Throwable f(Object obj) {
        yr2 yr2Var = obj instanceof yr2 ? (yr2) obj : null;
        if (yr2Var != null) {
            return yr2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        nne.a(d().getContext(), new f03("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            gz2 d = d();
            d.getClass();
            ir3 ir3Var = (ir3) d;
            hz2 hz2Var = ir3Var.e;
            Object obj = ir3Var.h;
            tz2 context = hz2Var.getContext();
            Object c = jrd.c(context, obj);
            v06 v06Var = null;
            ohc c2 = c != jrd.a ? cne.c(hz2Var, context, c) : null;
            try {
                tz2 context2 = hz2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        v06Var = (v06) context2.get(dl5.c);
                    }
                }
                if (v06Var != null && !v06Var.isActive()) {
                    CancellationException cancellationException = v06Var.getCancellationException();
                    c(cancellationException);
                    hz2Var.resumeWith(f7f.a(cancellationException));
                } else if (f != null) {
                    hz2Var.resumeWith(new cm9(f));
                } else {
                    hz2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    jrd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    jrd.a(context, c);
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
