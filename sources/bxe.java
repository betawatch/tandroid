// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bxe extends m9d {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bxe(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // m9d
    public final void P(Status status, qs5 qs5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                q5f.a(status, qs5Var, this.c);
                break;
        }
    }

    @Override // m9d
    public final void f(Status status, u64 u64Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                q5f.a(status, u64Var, this.c);
                break;
        }
    }

    private final void T(Status status, u64 u64Var) {
    }

    private final void U(Status status, qs5 qs5Var) {
    }
}
