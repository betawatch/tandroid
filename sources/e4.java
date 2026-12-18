// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e4 extends wu4 implements Runnable {
    public uj6 n;
    public Object r;

    public static e4 o(uj6 uj6Var, h05 h05Var) {
        e4 e4Var = new e4();
        uj6Var.getClass();
        e4Var.n = uj6Var;
        e4Var.r = h05Var;
        uj6Var.b(e4Var, bu3.a);
        return e4Var;
    }

    @Override // t2
    public final void d() {
        uj6 uj6Var = this.n;
        boolean z = false;
        if ((uj6Var != null) & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z = true;
            }
            uj6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // t2
    public final String j() {
        String str;
        uj6 uj6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (uj6Var != null) {
            str = "inputFuture=[" + uj6Var + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (j != null) {
                return str.concat(j);
            }
            return null;
        }
        return str + "function=[" + obj + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        uj6 uj6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof h2) | (uj6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (uj6Var.isCancelled()) {
            n(uj6Var);
            return;
        }
        try {
            try {
                Object apply = ((h05) obj).apply(l9f.a(uj6Var));
                this.r = null;
                l(apply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    m(th);
                } finally {
                    this.r = null;
                }
            }
        } catch (Error e) {
            m(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            m(e2.getCause());
        } catch (Exception e3) {
            m(e3);
        }
    }
}
