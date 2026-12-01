// default package

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eed {
    public yd6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile mx g;
    public volatile mx h;
    public final Semaphore i;
    public final Set j;

    public eed(SignInHubActivity signInHubActivity, Set set) {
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
        mx mxVar = this.g;
        Executor executor = this.f;
        if (mxVar.b == 1) {
            mxVar.b = 2;
            executor.execute(mxVar.a);
            return;
        }
        int F = yo8.F(mxVar.b);
        if (F == 1) {
            qmb.g("Cannot execute task: the task is already running.");
        } else if (F != 2) {
            qmb.g("We should never reach this state");
        } else {
            qmb.g("Cannot execute task: the task has already been executed (a task can be executed only once)");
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
        mx mxVar = this.h;
        mx mxVar2 = this.g;
        if (mxVar != null) {
            mxVar2.getClass();
            this.g = null;
            return false;
        }
        mxVar2.getClass();
        mx mxVar3 = this.g;
        mxVar3.c.set(true);
        boolean cancel = mxVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new mx(this);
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
