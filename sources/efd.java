// default package

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class efd {
    public re6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile zx g;
    public volatile zx h;
    public final Semaphore i;
    public final Set j;

    public efd(SignInHubActivity signInHubActivity, Set set) {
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
        zx zxVar = this.g;
        Executor executor = this.f;
        if (zxVar.b == 1) {
            zxVar.b = 2;
            executor.execute(zxVar.a);
            return;
        }
        int F = np8.F(zxVar.b);
        if (F == 1) {
            jnb.g("Cannot execute task: the task is already running.");
        } else if (F != 2) {
            jnb.g("We should never reach this state");
        } else {
            jnb.g("Cannot execute task: the task has already been executed (a task can be executed only once)");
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
        zx zxVar = this.h;
        zx zxVar2 = this.g;
        if (zxVar != null) {
            zxVar2.getClass();
            this.g = null;
            return false;
        }
        zxVar2.getClass();
        zx zxVar3 = this.g;
        zxVar3.c.set(true);
        boolean cancel = zxVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new zx(this);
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
