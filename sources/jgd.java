// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jgd implements gd8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ hd8 c;

    public jgd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, hd8 hd8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = hd8Var;
    }

    @Override // gd8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(kzd.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        r4f.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        r4f.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.e0(basePendingResult.j()));
    }
}
