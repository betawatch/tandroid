// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class no7 extends FutureTask {
    public final /* synthetic */ zy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no7(zy zyVar, mo7 mo7Var) {
        super(mo7Var);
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
            cze.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            cze.g("An error occurred while executing doInBackground()", th);
        }
    }
}
