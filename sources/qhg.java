// default package

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qhg {
    public de6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile vy g;
    public volatile vy h;
    public final Semaphore i;
    public final Set j;

    public qhg(SignInHubActivity signInHubActivity, Set set) {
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
        vy vyVar = this.g;
        Executor executor = this.f;
        if (vyVar.b == 1) {
            vyVar.b = 2;
            executor.execute(vyVar.a);
            return;
        }
        int F = qp8.F(vyVar.b);
        if (F == 1) {
            une.b("Cannot execute task: the task is already running.");
        } else if (F != 2) {
            une.b("We should never reach this state");
        } else {
            une.b("Cannot execute task: the task has already been executed (a task can be executed only once)");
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
        vy vyVar = this.h;
        vy vyVar2 = this.g;
        if (vyVar != null) {
            vyVar2.getClass();
            this.g = null;
            return false;
        }
        vyVar2.getClass();
        vy vyVar3 = this.g;
        vyVar3.c.set(true);
        boolean cancel = vyVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new vy(this);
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
