// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mcd implements w98 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ x98 c;

    public mcd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, x98 x98Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = x98Var;
    }

    @Override // w98
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(nvd.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        r0f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        r0f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.V(basePendingResult.j()));
    }
}
