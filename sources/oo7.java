// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class oo7 extends FutureTask {
    public final /* synthetic */ ly a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo7(ly lyVar, no7 no7Var) {
        super(no7Var);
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
            xhc.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            xhc.h("An error occurred while executing doInBackground()", th);
        }
    }
}
