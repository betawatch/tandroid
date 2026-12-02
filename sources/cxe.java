// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class cxe extends n9d {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cxe(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // n9d
    public final void P(Status status, ps5 ps5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                r5f.a(status, ps5Var, this.c);
                break;
        }
    }

    @Override // n9d
    public final void f(Status status, t64 t64Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                r5f.a(status, t64Var, this.c);
                break;
        }
    }

    private final void T(Status status, t64 t64Var) {
    }

    private final void U(Status status, ps5 ps5Var) {
    }
}
