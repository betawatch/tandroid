// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k33 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ ef1 d;
    public final /* synthetic */ m33 e;

    public k33(m33 m33Var, long j, Throwable th, Thread thread, ef1 ef1Var) {
        this.e = m33Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = ef1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        m33 m33Var = this.e;
        String e = m33Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        m33Var.c.c();
        ura uraVar = m33Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        uraVar.g(this.b, this.c, "crash", new ac4(e, j2, s94.a), true);
        try {
            if (!new File((File) m33Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        ef1 ef1Var = this.d;
        m33Var.a(false, ef1Var, false);
        m33Var.b(new n81().a, Boolean.FALSE);
        if (!m33Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) ef1Var.h).get()).getTask();
        x43 x43Var = (x43) m33Var.e.b;
        vv6 vv6Var = new vv6();
        vv6Var.a = this;
        return task.onSuccessTask(x43Var, vv6Var);
    }
}
