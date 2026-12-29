// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class qs3 extends she {
    public int c;

    public qs3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract wy2 d();

    public Throwable f(Object obj) {
        vr2 vr2Var = obj instanceof vr2 ? (vr2) obj : null;
        if (vr2Var != null) {
            return vr2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        iih.a(d().getContext(), new vz2("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            wy2 d = d();
            d.getClass();
            os3 os3Var = (os3) d;
            xy2 xy2Var = os3Var.e;
            Object obj = os3Var.h;
            jz2 context = xy2Var.getContext();
            Object c = ojg.c(context, obj);
            i26 i26Var = null;
            r7f c2 = c != ojg.a ? qhh.c(xy2Var, context, c) : null;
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
                        i26Var = (i26) context2.get(lo7.b);
                    }
                }
                if (i26Var != null && !i26Var.isActive()) {
                    CancellationException cancellationException = i26Var.getCancellationException();
                    c(cancellationException);
                    xy2Var.resumeWith(wzh.a(cancellationException));
                } else if (f != null) {
                    xy2Var.resumeWith(new bo9(f));
                } else {
                    xy2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    ojg.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    ojg.a(context, c);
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
