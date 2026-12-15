// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class e4 extends dr4 implements Runnable {
    public qe6 n;
    public Object r;

    public static e4 o(qe6 qe6Var, fw4 fw4Var) {
        e4 e4Var = new e4();
        qe6Var.getClass();
        e4Var.n = qe6Var;
        e4Var.r = fw4Var;
        qe6Var.b(e4Var, mr3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        qe6 qe6Var = this.n;
        boolean z = false;
        if ((qe6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            qe6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        qe6 qe6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (qe6Var != null) {
            str = "inputFuture=[" + qe6Var + "], ";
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
        qe6 qe6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (qe6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (qe6Var.isCancelled()) {
            n(qe6Var);
            return;
        }
        try {
            try {
                Object apply = ((fw4) obj).apply(rye.a(qe6Var));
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
