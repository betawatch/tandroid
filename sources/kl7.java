// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kl7 extends FutureTask {
    public final /* synthetic */ ay a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl7(ay ayVar, jl7 jl7Var) {
        super(jl7Var);
        this.a = ayVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        ay ayVar = this.a;
        AtomicBoolean atomicBoolean = ayVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            ayVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            ayVar.b(null);
        } catch (ExecutionException e2) {
            ucc.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            ucc.g("An error occurred while executing doInBackground()", th);
        }
    }
}
