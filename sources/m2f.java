// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m2f extends xed {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m2f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // xed
    public final void P(Status status, cw5 cw5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                hbf.a(status, cw5Var, this.c);
                break;
        }
    }

    @Override // xed
    public final void f(Status status, m84 m84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                hbf.a(status, m84Var, this.c);
                break;
        }
    }

    private final void T(Status status, m84 m84Var) {
    }

    private final void U(Status status, cw5 cw5Var) {
    }
}
