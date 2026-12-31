// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g4 extends lp4 implements Runnable {
    public ib6 n;
    public Object r;

    public static g4 p(ib6 ib6Var, ru4 ru4Var) {
        g4 g4Var = new g4();
        ib6Var.getClass();
        g4Var.n = ib6Var;
        g4Var.r = ru4Var;
        ib6Var.b(g4Var, mq3.a);
        return g4Var;
    }

    @Override // o2
    public final void f() {
        ib6 ib6Var = this.n;
        boolean z = false;
        if ((ib6Var != null) & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z = true;
            }
            ib6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // o2
    public final String l() {
        String str;
        ib6 ib6Var = this.n;
        Object obj = this.r;
        String l = super.l();
        if (ib6Var != null) {
            str = "inputFuture=[" + ib6Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (l != null) {
                return str.concat(l);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        ib6 ib6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof h2) | (ib6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (ib6Var.isCancelled()) {
            o(ib6Var);
            return;
        }
        try {
            try {
                Object apply = ((ru4) obj).apply(hyh.a(ib6Var));
                this.r = null;
                m(apply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    n(th);
                } finally {
                    this.r = null;
                }
            }
        } catch (Error e) {
            n(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            n(e2.getCause());
        } catch (Exception e3) {
            n(e3);
        }
    }
}
