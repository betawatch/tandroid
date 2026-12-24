// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pu7 extends FutureTask {
    public final /* synthetic */ qz a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu7(qz qzVar, ou7 ou7Var) {
        super(ou7Var);
        this.a = qzVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        qz qzVar = this.a;
        AtomicBoolean atomicBoolean = qzVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            qzVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            qzVar.b(null);
        } catch (ExecutionException e2) {
            w5c.i("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            w5c.i("An error occurred while executing doInBackground()", th);
        }
    }
}
