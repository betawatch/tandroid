// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l33 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ ff1 d;
    public final /* synthetic */ n33 e;

    public l33(n33 n33Var, long j, Throwable th, Thread thread, ff1 ff1Var) {
        this.e = n33Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = ff1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        n33 n33Var = this.e;
        String e = n33Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        n33Var.c.c();
        tsa tsaVar = n33Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        tsaVar.g(this.b, this.c, "crash", new bc4(e, j2, t94.a), true);
        try {
            if (!new File((File) n33Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        ff1 ff1Var = this.d;
        n33Var.a(false, ff1Var, false);
        n33Var.b(new o81().a, Boolean.FALSE);
        if (!n33Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) ff1Var.h).get()).getTask();
        y43 y43Var = (y43) n33Var.e.b;
        xv6 xv6Var = new xv6();
        xv6Var.a = this;
        return task.onSuccessTask(y43Var, xv6Var);
    }
}
