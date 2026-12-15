// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class as3 extends ztb {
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
        spe.a(d().getContext(), new p03("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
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
            Object c = gtd.c(context, obj);
            s16 s16Var = null;
            fjc c2 = c != gtd.a ? fpe.c(rz2Var, context, c) : null;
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
                        s16Var = (s16) context2.get(am5.c);
                    }
                }
                if (s16Var != null && !s16Var.isActive()) {
                    CancellationException cancellationException = s16Var.getCancellationException();
                    c(cancellationException);
                    rz2Var.resumeWith(c9f.a(cancellationException));
                } else if (f != null) {
                    rz2Var.resumeWith(new bn9(f));
                } else {
                    rz2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    gtd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    gtd.a(context, c);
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
