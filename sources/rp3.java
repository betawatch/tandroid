// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class rp3 extends are {
    public int c;

    public rp3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract iw2 d();

    public Throwable f(Object obj) {
        jp2 jp2Var = obj instanceof jp2 ? (jp2) obj : null;
        if (jp2Var != null) {
            return jp2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        tqh.a(d().getContext(), new gx2("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            iw2 d = d();
            d.getClass();
            pp3 pp3Var = (pp3) d;
            jw2 jw2Var = pp3Var.e;
            Object obj = pp3Var.h;
            uw2 context = jw2Var.getContext();
            Object c = arg.c(context, obj);
            vw5 vw5Var = null;
            vff c2 = c != arg.a ? oqh.c(jw2Var, context, c) : null;
            try {
                uw2 context2 = jw2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        vw5Var = (vw5) context2.get(qh7.c);
                    }
                }
                if (vw5Var != null && !vw5Var.isActive()) {
                    CancellationException cancellationException = vw5Var.getCancellationException();
                    c(cancellationException);
                    jw2Var.resumeWith(d8i.a(cancellationException));
                } else if (f != null) {
                    jw2Var.resumeWith(new te9(f));
                } else {
                    jw2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    arg.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    arg.a(context, c);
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
