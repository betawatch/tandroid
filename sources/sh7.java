// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sh7 extends FutureTask {
    public final /* synthetic */ uy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh7(uy uyVar, rh7 rh7Var) {
        super(rh7Var);
        this.a = uyVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        uy uyVar = this.a;
        AtomicBoolean atomicBoolean = uyVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            uyVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            uyVar.b(null);
        } catch (ExecutionException e2) {
            o7f.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            o7f.g("An error occurred while executing doInBackground()", th);
        }
    }
}
