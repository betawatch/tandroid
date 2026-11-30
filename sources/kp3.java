// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class kp3 extends kmb {
    public int c;

    public kp3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract ix2 d();

    public Throwable f(Object obj) {
        hq2 hq2Var = obj instanceof hq2 ? (hq2) obj : null;
        if (hq2Var != null) {
            return hq2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        pge.a(d().getContext(), new hy2("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ix2 d = d();
            d.getClass();
            ip3 ip3Var = (ip3) d;
            jx2 jx2Var = ip3Var.e;
            Object obj = ip3Var.h;
            vx2 context = jx2Var.getContext();
            Object c = ukd.c(context, obj);
            fw5 fw5Var = null;
            pbc c2 = c != ukd.a ? d7e.c(jx2Var, context, c) : null;
            try {
                vx2 context2 = jx2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        fw5Var = (fw5) context2.get(og5.c);
                    }
                }
                if (fw5Var != null && !fw5Var.isActive()) {
                    CancellationException cancellationException = fw5Var.getCancellationException();
                    c(cancellationException);
                    jx2Var.resumeWith(k0f.a(cancellationException));
                } else if (f != null) {
                    jx2Var.resumeWith(new qg9(f));
                } else {
                    jx2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    ukd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    ukd.a(context, c);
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
