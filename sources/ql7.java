// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ql7 extends FutureTask {
    public final /* synthetic */ gy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql7(gy gyVar, pl7 pl7Var) {
        super(pl7Var);
        this.a = gyVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        gy gyVar = this.a;
        AtomicBoolean atomicBoolean = gyVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            gyVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            gyVar.b(null);
        } catch (ExecutionException e2) {
            lec.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            lec.g("An error occurred while executing doInBackground()", th);
        }
    }
}
