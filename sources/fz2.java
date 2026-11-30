// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fz2 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ v09 d;
    public final /* synthetic */ hz2 e;

    public fz2(hz2 hz2Var, long j, Throwable th, Thread thread, v09 v09Var) {
        this.e = hz2Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = v09Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        hz2 hz2Var = this.e;
        String e = hz2Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        hz2Var.c.i();
        sca scaVar = hz2Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        scaVar.g(this.b, this.c, "crash", new p54(e, j2, h34.a), true);
        try {
            if (!new File((File) hz2Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        v09 v09Var = this.d;
        hz2Var.a(false, v09Var, false);
        hz2Var.b(new s51().a, Boolean.FALSE);
        if (!hz2Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) v09Var.h).get()).getTask();
        r03 r03Var = (r03) hz2Var.e.b;
        t05 t05Var = new t05();
        t05Var.a = this;
        return task.onSuccessTask(r03Var, t05Var);
    }
}
