// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hk7 extends FutureTask {
    public final /* synthetic */ vy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk7(vy vyVar, gk7 gk7Var) {
        super(gk7Var);
        this.a = vyVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        vy vyVar = this.a;
        AtomicBoolean atomicBoolean = vyVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            vyVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            vyVar.b(null);
        } catch (ExecutionException e2) {
            v8f.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            v8f.h("An error occurred while executing doInBackground()", th);
        }
    }
}
