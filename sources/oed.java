// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oed implements qb8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ rb8 c;

    public oed(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, rb8 rb8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = rb8Var;
    }

    @Override // qb8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(qxd.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        u2f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        u2f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.D(basePendingResult.j()));
    }
}
