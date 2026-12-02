// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
