// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class chd implements le8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ me8 c;

    public chd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, me8 me8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = me8Var;
    }

    @Override // le8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(d0e.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        o5f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        o5f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.B(basePendingResult.j()));
    }
}
