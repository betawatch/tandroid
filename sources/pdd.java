// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pdd implements ab8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ bb8 c;

    public pdd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, bb8 bb8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = bb8Var;
    }

    @Override // ab8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(qwd.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        w1f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        w1f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.J(basePendingResult.j()));
    }
}
