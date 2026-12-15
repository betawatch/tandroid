// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gid extends ggd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gid(ne4 ne4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // ggd
    public final void T(Status status, hn7 hn7Var) {
        switch (this.c) {
            case 0:
                taf.b(status, hn7Var, this.d);
                break;
            default:
                super.T(status, hn7Var);
                break;
        }
    }

    @Override // ggd
    public final void V(Status status, jn7 jn7Var) {
        switch (this.c) {
            case 1:
                taf.b(status, jn7Var, this.d);
                break;
            default:
                super.V(status, jn7Var);
                break;
        }
    }
}
