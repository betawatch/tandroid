// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b0i extends xcg {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0i(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // xcg
    public final void P(Status status, ys5 ys5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                jci.a(status, ys5Var, this.c);
                break;
        }
    }

    @Override // xcg
    public final void f(Status status, t64 t64Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                jci.a(status, t64Var, this.c);
                break;
        }
    }

    private final void T(Status status, t64 t64Var) {
    }

    private final void U(Status status, ys5 ys5Var) {
    }
}
