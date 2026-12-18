// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class otd implements am8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ bm8 c;

    public otd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, bm8 bm8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = bm8Var;
    }

    @Override // am8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(nce.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        mif.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        mif.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.d(basePendingResult.j()));
    }
}
