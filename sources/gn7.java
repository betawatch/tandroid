// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gn7 extends FutureTask {
    public final /* synthetic */ ly a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn7(ly lyVar, fn7 fn7Var) {
        super(fn7Var);
        this.a = lyVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        ly lyVar = this.a;
        AtomicBoolean atomicBoolean = lyVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            lyVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            lyVar.b(null);
        } catch (ExecutionException e2) {
            gfc.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            gfc.h("An error occurred while executing doInBackground()", th);
        }
    }
}
