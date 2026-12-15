// default package

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class m13 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ ud1 d;
    public final /* synthetic */ o13 e;

    public m13(o13 o13Var, long j, Throwable th, Thread thread, ud1 ud1Var) {
        this.e = o13Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = ud1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        o13 o13Var = this.e;
        String e = o13Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        o13Var.c.v();
        mja mjaVar = o13Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        mjaVar.g(this.b, this.c, "crash", new f84(e, j2, z54.a), true);
        try {
            if (!new File((File) o13Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        ud1 ud1Var = this.d;
        o13Var.a(false, ud1Var, false);
        o13Var.b(new d71().a, Boolean.FALSE);
        return !o13Var.b.a() ? Tasks.forResult(null) : ((TaskCompletionSource) ((AtomicReference) ud1Var.h).get()).getTask().onSuccessTask((y23) o13Var.e.b, new zv9(this, e));
    }
}
