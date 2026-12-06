// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class e4 extends jq4 implements Runnable {
    public lc6 n;
    public Object r;

    public static e4 o(lc6 lc6Var, kv4 kv4Var) {
        e4 e4Var = new e4();
        lc6Var.getClass();
        e4Var.n = lc6Var;
        e4Var.r = kv4Var;
        lc6Var.b(e4Var, tq3.a);
        return e4Var;
    }

    @Override // u2
    public final void d() {
        lc6 lc6Var = this.n;
        boolean z = false;
        if ((lc6Var != null) & (this.a instanceof i2)) {
            Object obj = this.a;
            if ((obj instanceof i2) && ((i2) obj).a) {
                z = true;
            }
            lc6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // u2
    public final String j() {
        String str;
        lc6 lc6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (lc6Var != null) {
            str = "inputFuture=[" + lc6Var + "], ";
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
        lc6 lc6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof i2) | (lc6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (lc6Var.isCancelled()) {
            n(lc6Var);
            return;
        }
        try {
            try {
                Object apply = ((kv4) obj).apply(yve.a(lc6Var));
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
