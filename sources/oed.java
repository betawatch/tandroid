// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
