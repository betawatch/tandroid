// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class toh extends n1g {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ toh(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // n1g
    public final void P(Status status, gw5 gw5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                wzh.a(status, gw5Var, this.c);
                break;
        }
    }

    @Override // n1g
    public final void f(Status status, t84 t84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                wzh.a(status, t84Var, this.c);
                break;
        }
    }

    private final void T(Status status, t84 t84Var) {
    }

    private final void U(Status status, gw5 gw5Var) {
    }
}
