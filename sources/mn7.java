// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mn7 extends FutureTask {
    public final /* synthetic */ ly a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn7(ly lyVar, ln7 ln7Var) {
        super(ln7Var);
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
            rfc.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            rfc.h("An error occurred while executing doInBackground()", th);
        }
    }
}
