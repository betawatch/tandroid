// default package

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rjd {
    public nh6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile ly g;
    public volatile ly h;
    public final Semaphore i;
    public final Set j;

    public rjd(SignInHubActivity signInHubActivity, Set set) {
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
        ly lyVar = this.g;
        Executor executor = this.f;
        if (lyVar.b == 1) {
            lyVar.b = 2;
            executor.execute(lyVar.a);
            return;
        }
        int F = ft8.F(lyVar.b);
        if (F == 1) {
            vrb.b("Cannot execute task: the task is already running.");
        } else if (F != 2) {
            vrb.b("We should never reach this state");
        } else {
            vrb.b("Cannot execute task: the task has already been executed (a task can be executed only once)");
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
        ly lyVar = this.h;
        ly lyVar2 = this.g;
        if (lyVar != null) {
            lyVar2.getClass();
            this.g = null;
            return false;
        }
        lyVar2.getClass();
        ly lyVar3 = this.g;
        lyVar3.c.set(true);
        boolean cancel = lyVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new ly(this);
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
