// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dt7 extends FutureTask {
    public final /* synthetic */ qy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt7(qy qyVar, ct7 ct7Var) {
        super(ct7Var);
        this.a = qyVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        qy qyVar = this.a;
        AtomicBoolean atomicBoolean = qyVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            qyVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            qyVar.b(null);
        } catch (ExecutionException e2) {
            nhc.k("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            nhc.k("An error occurred while executing doInBackground()", th);
        }
    }
}
