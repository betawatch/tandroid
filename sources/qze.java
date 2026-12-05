// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qze extends acd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qze(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // acd
    public final void P(Status status, st5 st5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                i8f.a(status, st5Var, this.c);
                break;
        }
    }

    @Override // acd
    public final void f(Status status, o74 o74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                i8f.a(status, o74Var, this.c);
                break;
        }
    }

    private final void T(Status status, o74 o74Var) {
    }

    private final void U(Status status, st5 st5Var) {
    }
}
