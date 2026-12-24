// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kmd implements yg8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ zg8 c;

    public kmd(BasePendingResult basePendingResult, TaskCompletionSource taskCompletionSource, zg8 zg8Var) {
        this.a = basePendingResult;
        this.b = taskCompletionSource;
        this.c = zg8Var;
    }

    @Override // yg8
    public final void a(Status status) {
        if (!status.b()) {
            this.b.setException(l5e.a(status));
            return;
        }
        BasePendingResult basePendingResult = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        raf.j("Result has already been consumed.", !basePendingResult.j);
        try {
            if (!basePendingResult.d.await(0L, timeUnit)) {
                basePendingResult.e(Status.n);
            }
        } catch (InterruptedException unused) {
            basePendingResult.e(Status.f);
        }
        raf.j("Result is not ready.", basePendingResult.g());
        this.b.setResult(this.c.x(basePendingResult.j()));
    }
}
