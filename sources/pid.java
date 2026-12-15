// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pid extends pgd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pid(pe4 pe4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // pgd
    public final void T(Status status, kn7 kn7Var) {
        switch (this.c) {
            case 0:
                dbf.b(status, kn7Var, this.d);
                break;
            default:
                super.T(status, kn7Var);
                break;
        }
    }

    @Override // pgd
    public final void V(Status status, mn7 mn7Var) {
        switch (this.c) {
            case 1:
                dbf.b(status, mn7Var, this.d);
                break;
            default:
                super.V(status, mn7Var);
                break;
        }
    }
}
