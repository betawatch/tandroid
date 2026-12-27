// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e4 extends tv4 implements Runnable {
    public vk6 n;
    public Object r;

    public static e4 o(vk6 vk6Var, f15 f15Var) {
        e4 e4Var = new e4();
        vk6Var.getClass();
        e4Var.n = vk6Var;
        e4Var.r = f15Var;
        vk6Var.b(e4Var, bv3.a);
        return e4Var;
    }

    @Override // t2
    public final void d() {
        vk6 vk6Var = this.n;
        boolean z = false;
        if ((vk6Var != null) & (this.a instanceof h2)) {
            Object obj = this.a;
            if ((obj instanceof h2) && ((h2) obj).a) {
                z = true;
            }
            vk6Var.cancel(z);
        }
        this.n = null;
        this.r = null;
    }

    @Override // t2
    public final String j() {
        String str;
        vk6 vk6Var = this.n;
        Object obj = this.r;
        String j = super.j();
        if (vk6Var != null) {
            str = "inputFuture=[" + vk6Var + "], ";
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
        vk6 vk6Var = this.n;
        Object obj = this.r;
        if (((this.a instanceof h2) | (vk6Var == null)) || (obj == null)) {
            return;
        }
        this.n = null;
        if (vk6Var.isCancelled()) {
            n(vk6Var);
            return;
        }
        try {
            try {
                Object apply = ((f15) obj).apply(wtg.a(vk6Var));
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
