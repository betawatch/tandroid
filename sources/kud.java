// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kud extends ksd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kud(fj4 fj4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // ksd
    public final void T(Status status, cu7 cu7Var) {
        switch (this.c) {
            case 0:
                fnf.b(status, cu7Var, this.d);
                break;
            default:
                super.T(status, cu7Var);
                break;
        }
    }

    @Override // ksd
    public final void V(Status status, eu7 eu7Var) {
        switch (this.c) {
            case 1:
                fnf.b(status, eu7Var, this.d);
                break;
            default:
                super.V(status, eu7Var);
                break;
        }
    }
}
