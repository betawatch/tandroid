// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gk7 extends FutureTask {
    public final /* synthetic */ mx a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk7(mx mxVar, fk7 fk7Var) {
        super(fk7Var);
        this.a = mxVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        mx mxVar = this.a;
        AtomicBoolean atomicBoolean = mxVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            mxVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            mxVar.b(null);
        } catch (ExecutionException e2) {
            kic.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            kic.g("An error occurred while executing doInBackground()", th);
        }
    }
}
