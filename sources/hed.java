// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hed extends hcd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hed(id4 id4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // hcd
    public final void T(Status status, zk7 zk7Var) {
        switch (this.c) {
            case 0:
                p6f.b(status, zk7Var, this.d);
                break;
            default:
                super.T(status, zk7Var);
                break;
        }
    }

    @Override // hcd
    public final void V(Status status, bl7 bl7Var) {
        switch (this.c) {
            case 1:
                p6f.b(status, bl7Var, this.d);
                break;
            default:
                super.V(status, bl7Var);
                break;
        }
    }
}
