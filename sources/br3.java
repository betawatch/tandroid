// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class br3 extends spb {
    public int c;

    public br3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract wy2 d();

    public Throwable f(Object obj) {
        or2 or2Var = obj instanceof or2 ? (or2) obj : null;
        if (or2Var != null) {
            return or2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        ale.a(d().getContext(), new vz2("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            wy2 d = d();
            d.getClass();
            zq3 zq3Var = (zq3) d;
            xy2 xy2Var = zq3Var.e;
            Object obj = zq3Var.h;
            jz2 context = xy2Var.getContext();
            Object c = xod.c(context, obj);
            bz5 bz5Var = null;
            yec c2 = c != xod.a ? pke.c(xy2Var, context, c) : null;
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
                        bz5Var = (bz5) context2.get(kj5.c);
                    }
                }
                if (bz5Var != null && !bz5Var.isActive()) {
                    CancellationException cancellationException = bz5Var.getCancellationException();
                    c(cancellationException);
                    xy2Var.resumeWith(k4f.a(cancellationException));
                } else if (f != null) {
                    xy2Var.resumeWith(new rj9(f));
                } else {
                    xy2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    xod.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    xod.a(context, c);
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
