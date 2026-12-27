// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sdf implements im8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ jm8 c;

    public sdf(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, jm8 jm8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = jm8Var;
    }

    @Override // im8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(bxf.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        t2h.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        t2h.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.e(basePendingResult.j()));
    }
}
