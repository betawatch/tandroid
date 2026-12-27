// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class pv3 extends amd {
    public int c;

    public pv3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract o13 d();

    public Throwable f(Object obj) {
        iu2 iu2Var = obj instanceof iu2 ? (iu2) obj : null;
        if (iu2Var != null) {
            return iu2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        qlg.a(d().getContext(), new n23("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            o13 d = d();
            d.getClass();
            nv3 nv3Var = (nv3) d;
            p13 p13Var = nv3Var.e;
            Object obj = nv3Var.h;
            b23 context = p13Var.getContext();
            Object c = bof.c(context, obj);
            x76 x76Var = null;
            wbe c2 = c != bof.a ? hlg.c(p13Var, context, c) : null;
            try {
                b23 context2 = p13Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        x76Var = (x76) context2.get(vt7.b);
                    }
                }
                if (x76Var != null && !x76Var.isActive()) {
                    CancellationException cancellationException = x76Var.getCancellationException();
                    c(cancellationException);
                    p13Var.resumeWith(c4h.a(cancellationException));
                } else if (f != null) {
                    p13Var.resumeWith(new pu9(f));
                } else {
                    p13Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    bof.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    bof.a(context, c);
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
