// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class s03 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ gd1 d;
    public final /* synthetic */ u03 e;

    public s03(u03 u03Var, long j, Throwable th, Thread thread, gd1 gd1Var) {
        this.e = u03Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = gd1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        u03 u03Var = this.e;
        String e = u03Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        u03Var.c.A();
        rfa rfaVar = u03Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        rfaVar.g(this.b, this.c, "crash", new h74(e, j2, b54.a), true);
        try {
            if (!new File((File) u03Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        gd1 gd1Var = this.d;
        u03Var.a(false, gd1Var, false);
        u03Var.b(new p61().a, Boolean.FALSE);
        if (!u03Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) gd1Var.h).get()).getTask();
        e23 e23Var = (e23) u03Var.e.b;
        rfd rfdVar = new rfd();
        rfdVar.a = this;
        return task.onSuccessTask(e23Var, rfdVar);
    }
}
