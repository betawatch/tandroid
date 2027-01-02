// default package

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lhg {
    public bc6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile uy g;
    public volatile uy h;
    public final Semaphore i;
    public final Set j;

    public lhg(SignInHubActivity signInHubActivity, Set set) {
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
        uy uyVar = this.g;
        Executor executor = this.f;
        if (uyVar.b == 1) {
            uyVar.b = 2;
            executor.execute(uyVar.a);
            return;
        }
        int F = qm8.F(uyVar.b);
        if (F == 1) {
            fce.b("Cannot execute task: the task is already running.");
        } else if (F != 2) {
            fce.b("We should never reach this state");
        } else {
            fce.b("Cannot execute task: the task has already been executed (a task can be executed only once)");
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
        uy uyVar = this.h;
        uy uyVar2 = this.g;
        if (uyVar != null) {
            uyVar2.getClass();
            this.g = null;
            return false;
        }
        uyVar2.getClass();
        uy uyVar3 = this.g;
        uyVar3.c.set(true);
        boolean cancel = uyVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new uy(this);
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
