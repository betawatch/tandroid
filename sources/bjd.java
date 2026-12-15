// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bjd implements kf8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ lf8 c;

    public bjd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, lf8 lf8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = lf8Var;
    }

    @Override // kf8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(d2e.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        n7f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        n7f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.w(basePendingResult.j()));
    }
}
