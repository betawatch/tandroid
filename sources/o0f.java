// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class o0f extends zcd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // zcd
    public final void P(Status status, dv5 dv5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                i9f.a(status, dv5Var, this.c);
                break;
        }
    }

    @Override // zcd
    public final void f(Status status, w74 w74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                i9f.a(status, w74Var, this.c);
                break;
        }
    }

    private final void T(Status status, w74 w74Var) {
    }

    private final void U(Status status, dv5 dv5Var) {
    }
}
