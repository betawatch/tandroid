// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class qv3 extends jnd {
    public int c;

    public qv3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract p13 d();

    public Throwable f(Object obj) {
        ju2 ju2Var = obj instanceof ju2 ? (ju2) obj : null;
        if (ju2Var != null) {
            return ju2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        bng.a(d().getContext(), new o23("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            p13 d = d();
            d.getClass();
            ov3 ov3Var = (ov3) d;
            q13 q13Var = ov3Var.e;
            Object obj = ov3Var.h;
            c23 context = q13Var.getContext();
            Object c = opf.c(context, obj);
            z76 z76Var = null;
            ide c2 = c != opf.a ? lmg.c(q13Var, context, c) : null;
            try {
                c23 context2 = q13Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        z76Var = (z76) context2.get(ju7.b);
                    }
                }
                if (z76Var != null && !z76Var.isActive()) {
                    CancellationException cancellationException = z76Var.getCancellationException();
                    c(cancellationException);
                    q13Var.resumeWith(q5h.a(cancellationException));
                } else if (f != null) {
                    q13Var.resumeWith(new ov9(f));
                } else {
                    q13Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    opf.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    opf.a(context, c);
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
