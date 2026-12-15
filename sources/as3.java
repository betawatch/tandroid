// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class as3 extends cub {
    public int c;

    public as3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract qz2 d();

    public Throwable f(Object obj) {
        js2 js2Var = obj instanceof js2 ? (js2) obj : null;
        if (js2Var != null) {
            return js2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        upe.a(d().getContext(), new p03("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            qz2 d = d();
            d.getClass();
            yr3 yr3Var = (yr3) d;
            rz2 rz2Var = yr3Var.e;
            Object obj = yr3Var.h;
            d03 context = rz2Var.getContext();
            Object c = itd.c(context, obj);
            u16 u16Var = null;
            hjc c2 = c != itd.a ? hpe.c(rz2Var, context, c) : null;
            try {
                d03 context2 = rz2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        u16Var = (u16) context2.get(cm5.c);
                    }
                }
                if (u16Var != null && !u16Var.isActive()) {
                    CancellationException cancellationException = u16Var.getCancellationException();
                    c(cancellationException);
                    rz2Var.resumeWith(e9f.a(cancellationException));
                } else if (f != null) {
                    rz2Var.resumeWith(new dn9(f));
                } else {
                    rz2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    itd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    itd.a(context, c);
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
