// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class kn7 extends FutureTask {
    public final /* synthetic */ ly a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn7(ly lyVar, jn7 jn7Var) {
        super(jn7Var);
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
            pfc.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            pfc.h("An error occurred while executing doInBackground()", th);
        }
    }
}
