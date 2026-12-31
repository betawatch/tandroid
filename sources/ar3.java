// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ar3 extends vqe {
    public int c;

    public ar3(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract hx2 d();

    public Throwable f(Object obj) {
        fq2 fq2Var = obj instanceof fq2 ? (fq2) obj : null;
        if (fq2Var != null) {
            return fq2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        wqh.a(d().getContext(), new gy2("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            hx2 d = d();
            d.getClass();
            yq3 yq3Var = (yq3) d;
            ix2 ix2Var = yq3Var.e;
            Object obj = yq3Var.h;
            ux2 context = ix2Var.getContext();
            Object c = hrg.c(context, obj);
            xy5 xy5Var = null;
            wff c2 = c != hrg.a ? sqh.c(ix2Var, context, c) : null;
            try {
                ux2 context2 = ix2Var.getContext();
                Object i = i();
                Throwable f = f(i);
                if (f == null) {
                    int i2 = this.c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        xy5Var = (xy5) context2.get(fk7.c);
                    }
                }
                if (xy5Var != null && !xy5Var.isActive()) {
                    CancellationException cancellationException = xy5Var.getCancellationException();
                    c(cancellationException);
                    ix2Var.resumeWith(x7i.a(cancellationException));
                } else if (f != null) {
                    ix2Var.resumeWith(new oi9(f));
                } else {
                    ix2Var.resumeWith(g(i));
                }
                if (c2 == null || c2.S()) {
                    hrg.a(context, c);
                }
            } catch (Throwable th) {
                if (c2 == null || c2.S()) {
                    hrg.a(context, c);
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
