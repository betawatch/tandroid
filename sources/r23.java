// default package

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class r23 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ le1 d;
    public final /* synthetic */ t23 e;

    public r23(t23 t23Var, long j, Throwable th, Thread thread, le1 le1Var) {
        this.e = t23Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = le1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        t23 t23Var = this.e;
        String e = t23Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        t23Var.c.h();
        kra kraVar = t23Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        kraVar.g(this.b, this.c, "crash", new cb4(e, j2, s84.a), true);
        try {
            if (!new File((File) t23Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        le1 le1Var = this.d;
        t23Var.a(false, le1Var, false);
        t23Var.b(new u71().a, Boolean.FALSE);
        return !t23Var.b.a() ? Tasks.forResult(null) : ((TaskCompletionSource) ((AtomicReference) le1Var.h).get()).getTask().onSuccessTask((d43) t23Var.e.b, new ha5(this, e));
    }
}
