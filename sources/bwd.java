// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bwd implements mn8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ nn8 c;

    public bwd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, nn8 nn8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = nn8Var;
    }

    @Override // mn8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(efe.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        zkf.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        zkf.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.a(basePendingResult.j()));
    }
}
