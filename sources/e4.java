// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e4 extends pq4 implements Runnable {
    public qd6 n;
    public Object r;

    public static e4 o(qd6 qd6Var, pv4 pv4Var) {
        e4 e4Var = new e4();
        qd6Var.getClass();
        e4Var.n = qd6Var;
        e4Var.r = pv4Var;
        qd6Var.b(e4Var, wq3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        qd6 qd6Var = this.n;
        boolean z = false;
        if ((qd6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            qd6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        qd6 qd6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (qd6Var != null) {
            str = "inputFuture=[" + qd6Var + "], ";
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
        qd6 qd6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (qd6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (qd6Var.isCancelled()) {
            n(qd6Var);
            return;
        }
        try {
            try {
                Object apply = ((pv4) obj).apply(rwe.a(qd6Var));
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
