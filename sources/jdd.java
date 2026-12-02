// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class jdd extends jbd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jdd(nc4 nc4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // jbd
    public final void T(Status status, hk7 hk7Var) {
        switch (this.c) {
            case 0:
                r5f.b(status, hk7Var, this.d);
                break;
            default:
                super.T(status, hk7Var);
                break;
        }
    }

    @Override // jbd
    public final void V(Status status, jk7 jk7Var) {
        switch (this.c) {
            case 1:
                r5f.b(status, jk7Var, this.d);
                break;
            default:
                super.V(status, jk7Var);
                break;
        }
    }
}
