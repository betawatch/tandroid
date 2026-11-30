// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fj7 extends FutureTask {
    public final /* synthetic */ nx a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj7(nx nxVar, ej7 ej7Var) {
        super(ej7Var);
        this.a = nxVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        nx nxVar = this.a;
        AtomicBoolean atomicBoolean = nxVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            nxVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            nxVar.b(null);
        } catch (ExecutionException e2) {
            fhc.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            fhc.g("An error occurred while executing doInBackground()", th);
        }
    }
}
