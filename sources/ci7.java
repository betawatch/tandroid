// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ci7 extends FutureTask {
    public final /* synthetic */ nx a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci7(nx nxVar, bi7 bi7Var) {
        super(bi7Var);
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
            wtb.j("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            wtb.j("An error occurred while executing doInBackground()", th);
        }
    }
}
