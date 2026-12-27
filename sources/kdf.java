// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kdf extends kbf {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kdf(zi4 zi4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // kbf
    public final void T(Status status, yt7 yt7Var) {
        switch (this.c) {
            case 0:
                h7h.b(status, yt7Var, this.d);
                break;
            default:
                super.T(status, yt7Var);
                break;
        }
    }

    @Override // kbf
    public final void V(Status status, au7 au7Var) {
        switch (this.c) {
            case 1:
                h7h.b(status, au7Var, this.d);
                break;
            default:
                super.V(status, au7Var);
                break;
        }
    }
}
