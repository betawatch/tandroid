// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rid extends rgd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rid(qe4 qe4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // rgd
    public final void T(Status status, ln7 ln7Var) {
        switch (this.c) {
            case 0:
                fbf.b(status, ln7Var, this.d);
                break;
            default:
                super.T(status, ln7Var);
                break;
        }
    }

    @Override // rgd
    public final void V(Status status, nn7 nn7Var) {
        switch (this.c) {
            case 1:
                fbf.b(status, nn7Var, this.d);
                break;
            default:
                super.V(status, nn7Var);
                break;
        }
    }
}
