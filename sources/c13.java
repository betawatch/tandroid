// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c13 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ rd1 d;
    public final /* synthetic */ e13 e;

    public c13(e13 e13Var, long j, Throwable th, Thread thread, rd1 rd1Var) {
        this.e = e13Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = rd1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        e13 e13Var = this.e;
        String e = e13Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        e13Var.c.x();
        fia fiaVar = e13Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        fiaVar.g(this.b, this.c, "crash", new p74(e, j2, k54.a), true);
        try {
            if (!new File((File) e13Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        rd1 rd1Var = this.d;
        e13Var.a(false, rd1Var, false);
        e13Var.b(new a71().a, Boolean.FALSE);
        if (!e13Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).getTask();
        o23 o23Var = (o23) e13Var.e.b;
        oo6 oo6Var = new oo6();
        oo6Var.a = this;
        return task.onSuccessTask(o23Var, oo6Var);
    }
}
