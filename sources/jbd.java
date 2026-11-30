// default package

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jbd {
    public wb6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile nx g;
    public volatile nx h;
    public final Semaphore i;
    public final Set j;

    public jbd(SignInHubActivity signInHubActivity, Set set) {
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
        nx nxVar = this.g;
        Executor executor = this.f;
        if (nxVar.b == 1) {
            nxVar.b = 2;
            executor.execute(nxVar.a);
            return;
        }
        int F = km8.F(nxVar.b);
        if (F == 1) {
            wtb.i("Cannot execute task: the task is already running.");
        } else if (F != 2) {
            wtb.i("We should never reach this state");
        } else {
            wtb.i("Cannot execute task: the task has already been executed (a task can be executed only once)");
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
        nx nxVar = this.h;
        nx nxVar2 = this.g;
        if (nxVar != null) {
            nxVar2.getClass();
            this.g = null;
            return false;
        }
        nxVar2.getClass();
        nx nxVar3 = this.g;
        nxVar3.c.set(true);
        boolean cancel = nxVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new nx(this);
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
