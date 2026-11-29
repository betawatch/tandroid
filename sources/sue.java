// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sue extends d7d {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sue(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // d7d
    public final void P(Status status, lr5 lr5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                g3f.a(status, lr5Var, this.c);
                break;
        }
    }

    @Override // d7d
    public final void f(Status status, r64 r64Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                g3f.a(status, r64Var, this.c);
                break;
        }
    }

    private final void T(Status status, r64 r64Var) {
    }

    private final void U(Status status, lr5 lr5Var) {
    }
}
