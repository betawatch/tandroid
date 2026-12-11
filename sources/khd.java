// default package

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class khd {
    public mg6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile ky g;
    public volatile ky h;
    public final Semaphore i;
    public final Set j;

    public khd(SignInHubActivity signInHubActivity, Set set) {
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
        ky kyVar = this.g;
        Executor executor = this.f;
        if (kyVar.b == 1) {
            kyVar.b = 2;
            executor.execute(kyVar.a);
            return;
        }
        int F = zr8.F(kyVar.b);
        if (F == 1) {
            xpb.d("Cannot execute task: the task is already running.");
        } else if (F != 2) {
            xpb.d("We should never reach this state");
        } else {
            xpb.d("Cannot execute task: the task has already been executed (a task can be executed only once)");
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
        ky kyVar = this.h;
        ky kyVar2 = this.g;
        if (kyVar != null) {
            kyVar2.getClass();
            this.g = null;
            return false;
        }
        kyVar2.getClass();
        ky kyVar3 = this.g;
        kyVar3.c.set(true);
        boolean cancel = kyVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new ky(this);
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
