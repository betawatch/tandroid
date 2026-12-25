// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sud implements mm8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ nm8 c;

    public sud(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, nm8 nm8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = nm8Var;
    }

    @Override // mm8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(aee.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        rjf.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        rjf.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.d(basePendingResult.j()));
    }
}
