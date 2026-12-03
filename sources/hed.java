// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hed extends hcd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hed(jd4 jd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // hcd
    public final void T(Status status, al7 al7Var) {
        switch (this.c) {
            case 0:
                p6f.b(status, al7Var, this.d);
                break;
            default:
                super.T(status, al7Var);
                break;
        }
    }

    @Override // hcd
    public final void V(Status status, cl7 cl7Var) {
        switch (this.c) {
            case 1:
                p6f.b(status, cl7Var, this.d);
                break;
            default:
                super.V(status, cl7Var);
                break;
        }
    }
}
