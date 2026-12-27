// default package

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kef {
    public rn6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile oz g;
    public volatile oz h;
    public final Semaphore i;
    public final Set j;

    public kef(SignInHubActivity signInHubActivity, Set set) {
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
        oz ozVar = this.g;
        Executor executor = this.f;
        if (ozVar.b == 1) {
            ozVar.b = 2;
            executor.execute(ozVar.a);
            return;
        }
        int F = g09.F(ozVar.b);
        if (F == 1) {
            ujd.b("Cannot execute task: the task is already running.");
        } else if (F != 2) {
            ujd.b("We should never reach this state");
        } else {
            ujd.b("Cannot execute task: the task has already been executed (a task can be executed only once)");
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
        oz ozVar = this.h;
        oz ozVar2 = this.g;
        if (ozVar != null) {
            ozVar2.getClass();
            this.g = null;
            return false;
        }
        ozVar2.getClass();
        oz ozVar3 = this.g;
        ozVar3.c.set(true);
        boolean cancel = ozVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new oz(this);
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
