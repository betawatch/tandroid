// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j5g extends j3g {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j5g(hf4 hf4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // j3g
    public final void T(Status status, jn7 jn7Var) {
        switch (this.c) {
            case 0:
                wzh.b(status, jn7Var, this.d);
                break;
            default:
                super.T(status, jn7Var);
                break;
        }
    }

    @Override // j3g
    public final void V(Status status, ln7 ln7Var) {
        switch (this.c) {
            case 1:
                wzh.b(status, ln7Var, this.d);
                break;
            default:
                super.V(status, ln7Var);
                break;
        }
    }
}
