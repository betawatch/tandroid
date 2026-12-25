// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bu7 extends FutureTask {
    public final /* synthetic */ qz a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu7(qz qzVar, au7 au7Var) {
        super(au7Var);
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
            qac.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            qac.h("An error occurred while executing doInBackground()", th);
        }
    }
}
