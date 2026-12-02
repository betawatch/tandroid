// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ped implements rb8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ sb8 c;

    public ped(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, sb8 sb8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = sb8Var;
    }

    @Override // rb8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(rxd.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        v2f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        v2f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.D(basePendingResult.j()));
    }
}
