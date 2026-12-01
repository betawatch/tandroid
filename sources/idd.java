// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class idd extends ibd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ idd(oc4 oc4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // ibd
    public final void T(Status status, hk7 hk7Var) {
        switch (this.c) {
            case 0:
                q5f.b(status, hk7Var, this.d);
                break;
            default:
                super.T(status, hk7Var);
                break;
        }
    }

    @Override // ibd
    public final void V(Status status, jk7 jk7Var) {
        switch (this.c) {
            case 1:
                q5f.b(status, jk7Var, this.d);
                break;
            default:
                super.V(status, jk7Var);
                break;
        }
    }
}
