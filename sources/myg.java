// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class myg extends dbf {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ myg(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // dbf
    public final void P(Status status, w16 w16Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                t8h.a(status, w16Var, this.c);
                break;
        }
    }

    @Override // dbf
    public final void f(Status status, ic4 ic4Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                t8h.a(status, ic4Var, this.c);
                break;
        }
    }

    private final void T(Status status, ic4 ic4Var) {
    }

    private final void U(Status status, w16 w16Var) {
    }
}
