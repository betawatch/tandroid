// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oid implements ef8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ ff8 c;

    public oid(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, ff8 ff8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = ff8Var;
    }

    @Override // ef8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(p1e.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        z6f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        z6f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.w(basePendingResult.j()));
    }
}
