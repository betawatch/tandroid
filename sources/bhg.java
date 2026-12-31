// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bhg implements ac8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ bc8 c;

    public bhg(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, bc8 bc8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = bc8Var;
    }

    @Override // ac8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(j0h.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        z6i.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        z6i.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.e(basePendingResult.j()));
    }
}
