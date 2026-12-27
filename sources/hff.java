// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hff implements in8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ jn8 c;

    public hff(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, jn8 jn8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = jn8Var;
    }

    @Override // in8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(pyf.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        g4h.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        g4h.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.a(basePendingResult.j()));
    }
}
