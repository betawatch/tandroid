// default package

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dz2 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ n39 d;
    public final /* synthetic */ fz2 e;

    public dz2(fz2 fz2Var, long j, Throwable th, Thread thread, n39 n39Var) {
        this.e = fz2Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = n39Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        fz2 fz2Var = this.e;
        String e = fz2Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        fz2Var.c.d();
        xda xdaVar = fz2Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        xdaVar.g(this.b, this.c, "crash", new m64(e, j2, g44.a), true);
        try {
            if (!new File((File) fz2Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        n39 n39Var = this.d;
        fz2Var.a(false, n39Var, false);
        fz2Var.b(new z61().a, Boolean.FALSE);
        return !fz2Var.b.a() ? Tasks.forResult(null) : ((TaskCompletionSource) ((AtomicReference) n39Var.h).get()).getTask().onSuccessTask((p03) fz2Var.e.b, new tq9(this, e));
    }
}
