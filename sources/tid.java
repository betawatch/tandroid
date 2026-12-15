// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tid extends tgd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tid(qe4 qe4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // tgd
    public final void T(Status status, nn7 nn7Var) {
        switch (this.c) {
            case 0:
                hbf.b(status, nn7Var, this.d);
                break;
            default:
                super.T(status, nn7Var);
                break;
        }
    }

    @Override // tgd
    public final void V(Status status, pn7 pn7Var) {
        switch (this.c) {
            case 1:
                hbf.b(status, pn7Var, this.d);
                break;
            default:
                super.V(status, pn7Var);
                break;
        }
    }
}
