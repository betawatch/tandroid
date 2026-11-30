// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gz2 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ jc1 d;
    public final /* synthetic */ iz2 e;

    public gz2(iz2 iz2Var, long j, Throwable th, Thread thread, jc1 jc1Var) {
        this.e = iz2Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = jc1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        iz2 iz2Var = this.e;
        String e = iz2Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        iz2Var.c.r();
        yda ydaVar = iz2Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        ydaVar.g(this.b, this.c, "crash", new r54(e, j2, k34.a), true);
        try {
            if (!new File((File) iz2Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        jc1 jc1Var = this.d;
        iz2Var.a(false, jc1Var, false);
        iz2Var.b(new s51().a, Boolean.FALSE);
        if (!iz2Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) jc1Var.h).get()).getTask();
        s03 s03Var = (s03) iz2Var.e.b;
        o15 o15Var = new o15();
        o15Var.a = this;
        return task.onSuccessTask(s03Var, o15Var);
    }
}
