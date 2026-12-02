// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class qdd implements bb8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ cb8 c;

    public qdd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, cb8 cb8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = cb8Var;
    }

    @Override // bb8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(rwd.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        x1f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        x1f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.J(basePendingResult.j()));
    }
}
