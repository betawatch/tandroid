// default package

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class swd {
    public ao6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile qz g;
    public volatile qz h;
    public final Semaphore i;
    public final Set j;

    public swd(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.i = new Semaphore(0);
        this.j = set;
    }

    public final void a() {
        if (this.h != null || this.g == null) {
            return;
        }
        this.g.getClass();
        if (this.f == null) {
            this.f = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        qz qzVar = this.g;
        Executor executor = this.f;
        if (qzVar.b == 1) {
            qzVar.b = 2;
            executor.execute(qzVar.a);
            return;
        }
        int F = j19.F(qzVar.b);
        if (F == 1) {
            w5c.h("Cannot execute task: the task is already running.");
        } else if (F != 2) {
            w5c.h("We should never reach this state");
        } else {
            w5c.h("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
    }

    public final boolean b() {
        if (this.g == null) {
            return false;
        }
        boolean z = this.b;
        if (!z) {
            if (z) {
                c();
            } else {
                this.e = true;
            }
        }
        qz qzVar = this.h;
        qz qzVar2 = this.g;
        if (qzVar != null) {
            qzVar2.getClass();
            this.g = null;
            return false;
        }
        qzVar2.getClass();
        qz qzVar3 = this.g;
        qzVar3.c.set(true);
        boolean cancel = qzVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new qz(this);
        a();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=0}");
        return sb.toString();
    }
}
