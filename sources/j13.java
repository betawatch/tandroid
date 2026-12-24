// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class j13 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ rd1 d;
    public final /* synthetic */ l13 e;

    public j13(l13 l13Var, long j, Throwable th, Thread thread, rd1 rd1Var) {
        this.e = l13Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = rd1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        l13 l13Var = this.e;
        String e = l13Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        l13Var.c.u();
        lla llaVar = l13Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        llaVar.g(this.b, this.c, "crash", new c84(e, j2, x54.a), true);
        try {
            if (!new File((File) l13Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        rd1 rd1Var = this.d;
        l13Var.a(false, rd1Var, false);
        l13Var.b(new a71().a, Boolean.FALSE);
        if (!l13Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) rd1Var.h).get()).getTask();
        w23 w23Var = (w23) l13Var.e.b;
        d65 d65Var = new d65();
        d65Var.a = this;
        return task.onSuccessTask(w23Var, d65Var);
    }
}
