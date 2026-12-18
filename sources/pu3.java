// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class pu3 extends d2c {
    public int c;

    public pu3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract v03 d();

    public Throwable f(Object obj) {
        ot2 ot2Var = obj instanceof ot2 ? (ot2) obj : null;
        if (ot2Var != null) {
            return ot2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        c1f.a(d().getContext(), new u13("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            v03 d = d();
            d.getClass();
            nu3 nu3Var = (nu3) d;
            w03 w03Var = nu3Var.e;
            Object obj = nu3Var.h;
            i13 context = w03Var.getContext();
            Object c = r3e.c(context, obj);
            z66 z66Var = null;
            wrc c2 = c != r3e.a ? l0f.c(w03Var, context, c) : null;
            try {
                i13 context2 = w03Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        z66Var = (z66) context2.get(bt7.b);
                    }
                }
                if (z66Var != null && !z66Var.isActive()) {
                    CancellationException cancellationException = z66Var.getCancellationException();
                    c(cancellationException);
                    w03Var.resumeWith(wjf.a(cancellationException));
                } else if (f != null) {
                    w03Var.resumeWith(new cu9(f));
                } else {
                    w03Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    r3e.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    r3e.a(context, c);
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
