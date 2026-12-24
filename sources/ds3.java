// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ds3 extends jwb {
    public int c;

    public ds3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract nz2 d();

    public Throwable f(Object obj) {
        hs2 hs2Var = obj instanceof hs2 ? (hs2) obj : null;
        if (hs2Var != null) {
            return hs2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        pse.a(d().getContext(), new m03("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            nz2 d = d();
            d.getClass();
            bs3 bs3Var = (bs3) d;
            oz2 oz2Var = bs3Var.e;
            Object obj = bs3Var.h;
            a03 context = oz2Var.getContext();
            Object c = qwd.c(context, obj);
            f26 f26Var = null;
            vlc c2 = c != qwd.a ? ese.c(oz2Var, context, c) : null;
            try {
                a03 context2 = oz2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        f26Var = (f26) context2.get(nm5.c);
                    }
                }
                if (f26Var != null && !f26Var.isActive()) {
                    CancellationException cancellationException = f26Var.getCancellationException();
                    c(cancellationException);
                    oz2Var.resumeWith(jcf.a(cancellationException));
                } else if (f != null) {
                    oz2Var.resumeWith(new ap9(f));
                } else {
                    oz2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    qwd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    qwd.a(context, c);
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
