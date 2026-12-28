// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r5g implements ef8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ ff8 c;

    public r5g(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, ff8 ff8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = ff8Var;
    }

    @Override // ef8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(bpg.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        dvh.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        dvh.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.f(basePendingResult.j()));
    }
}
