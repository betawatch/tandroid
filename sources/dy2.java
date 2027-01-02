// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dy2 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ e09 d;
    public final /* synthetic */ fy2 e;

    public dy2(fy2 fy2Var, long j, Throwable th, Thread thread, e09 e09Var) {
        this.e = fy2Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = e09Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        fy2 fy2Var = this.e;
        String e = fy2Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        fy2Var.c.j();
        k9a k9aVar = fy2Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        k9aVar.g(this.b, this.c, "crash", new u44(e, j2, n24.a), true);
        try {
            if (!new File((File) fy2Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        e09 e09Var = this.d;
        fy2Var.a(false, e09Var, false);
        fy2Var.b(new t61().a, Boolean.FALSE);
        if (!fy2Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) e09Var.h).get()).getTask();
        pz2 pz2Var = (pz2) fy2Var.e.b;
        t25 t25Var = new t25();
        t25Var.a = this;
        return task.onSuccessTask(pz2Var, t25Var);
    }
}
