// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lu7 extends FutureTask {
    public final /* synthetic */ oz a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu7(oz ozVar, ku7 ku7Var) {
        super(ku7Var);
        this.a = ozVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        oz ozVar = this.a;
        AtomicBoolean atomicBoolean = ozVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            ozVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            ozVar.b(null);
        } catch (ExecutionException e2) {
            zwd.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            zwd.h("An error occurred while executing doInBackground()", th);
        }
    }
}
