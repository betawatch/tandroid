// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nad extends n8d {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nad(mb4 mb4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // n8d
    public final void T(Status status, di7 di7Var) {
        switch (this.c) {
            case 0:
                u2f.b(status, di7Var, this.d);
                break;
            default:
                super.T(status, di7Var);
                break;
        }
    }

    @Override // n8d
    public final void V(Status status, fi7 fi7Var) {
        switch (this.c) {
            case 1:
                u2f.b(status, fi7Var, this.d);
                break;
            default:
                super.V(status, fi7Var);
                break;
        }
    }
}
