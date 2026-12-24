// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t33 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ lf1 d;
    public final /* synthetic */ v33 e;

    public t33(v33 v33Var, long j, Throwable th, Thread thread, lf1 lf1Var) {
        this.e = v33Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = lf1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        v33 v33Var = this.e;
        String e = v33Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        v33Var.c.g();
        bta btaVar = v33Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        btaVar.g(this.b, this.c, "crash", new ic4(e, j2, z94.a), true);
        try {
            if (!new File((File) v33Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        lf1 lf1Var = this.d;
        v33Var.a(false, lf1Var, false);
        v33Var.b(new u81().a, Boolean.FALSE);
        if (!v33Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) lf1Var.h).get()).getTask();
        g53 g53Var = (g53) v33Var.e.b;
        qb5 qb5Var = new qb5();
        qb5Var.a = this;
        return task.onSuccessTask(g53Var, qb5Var);
    }
}
