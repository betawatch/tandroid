// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class oed implements rb8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ sb8 c;

    public oed(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, sb8 sb8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = sb8Var;
    }

    @Override // rb8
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
