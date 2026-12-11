// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jm7 extends FutureTask {
    public final /* synthetic */ ky a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm7(ky kyVar, im7 im7Var) {
        super(im7Var);
        this.a = kyVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        ky kyVar = this.a;
        AtomicBoolean atomicBoolean = kyVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            kyVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            kyVar.b(null);
        } catch (ExecutionException e2) {
            odc.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            odc.g("An error occurred while executing doInBackground()", th);
        }
    }
}
