// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class in7 extends FutureTask {
    public final /* synthetic */ zy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in7(zy zyVar, hn7 hn7Var) {
        super(hn7Var);
        this.a = zyVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        zy zyVar = this.a;
        AtomicBoolean atomicBoolean = zyVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            zyVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            zyVar.b(null);
        } catch (ExecutionException e2) {
            wte.i("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            wte.i("An error occurred while executing doInBackground()", th);
        }
    }
}
