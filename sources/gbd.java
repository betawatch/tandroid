// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gbd implements a98 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ b98 c;

    public gbd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, b98 b98Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = b98Var;
    }

    @Override // a98
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(gud.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        hze.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        hze.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.V(basePendingResult.j()));
    }
}
