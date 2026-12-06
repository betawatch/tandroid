// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class hr3 extends mrb {
    public int c;

    public hr3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract bz2 d();

    public Throwable f(Object obj) {
        tr2 tr2Var = obj instanceof tr2 ? (tr2) obj : null;
        if (tr2Var != null) {
            return tr2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        ume.a(d().getContext(), new a03("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            bz2 d = d();
            d.getClass();
            fr3 fr3Var = (fr3) d;
            cz2 cz2Var = fr3Var.e;
            Object obj = fr3Var.h;
            oz2 context = cz2Var.getContext();
            Object c = qqd.c(context, obj);
            rz5 rz5Var = null;
            ugc c2 = c != qqd.a ? jme.c(cz2Var, context, c) : null;
            try {
                oz2 context2 = cz2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        rz5Var = (rz5) context2.get(zj5.c);
                    }
                }
                if (rz5Var != null && !rz5Var.isActive()) {
                    CancellationException cancellationException = rz5Var.getCancellationException();
                    c(cancellationException);
                    cz2Var.resumeWith(i6f.a(cancellationException));
                } else if (f != null) {
                    cz2Var.resumeWith(new il9(f));
                } else {
                    cz2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    qqd.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    qqd.a(context, c);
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
