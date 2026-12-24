// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e4 extends aw4 implements Runnable {
    public dl6 n;
    public Object r;

    public static e4 o(dl6 dl6Var, m15 m15Var) {
        e4 e4Var = new e4();
        dl6Var.getClass();
        e4Var.n = dl6Var;
        e4Var.r = m15Var;
        dl6Var.b(e4Var, iv3.a);
        return e4Var;
    }

    @Override // t2
    public final void d() {
        dl6 dl6Var = this.n;
        boolean z = false;
        if ((dl6Var != null) & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z = true;
            }
            dl6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // t2
    public final String j() {
        String str;
        dl6 dl6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (dl6Var != null) {
            str = "inputFuture=[" + dl6Var + "], ";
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
        dl6 dl6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof h2) | (dl6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (dl6Var.isCancelled()) {
            n(dl6Var);
            return;
        }
        try {
            try {
                Object apply = ((m15) obj).apply(ybf.a(dl6Var));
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
