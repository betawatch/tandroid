// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r33 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ jf1 d;
    public final /* synthetic */ t33 e;

    public r33(t33 t33Var, long j, Throwable th, Thread thread, jf1 jf1Var) {
        this.e = t33Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = jf1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        t33 t33Var = this.e;
        String e = t33Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        t33Var.c.g();
        bsa bsaVar = t33Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        bsaVar.g(this.b, this.c, "crash", new gc4(e, j2, x94.a), true);
        try {
            if (!new File((File) t33Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        jf1 jf1Var = this.d;
        t33Var.a(false, jf1Var, false);
        t33Var.b(new s81().a, Boolean.FALSE);
        if (!t33Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) jf1Var.h).get()).getTask();
        e53 e53Var = (e53) t33Var.e.b;
        ob5 ob5Var = new ob5();
        ob5Var.a = this;
        return task.onSuccessTask(e53Var, ob5Var);
    }
}
