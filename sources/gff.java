// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gff extends xrd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gff(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // xrd
    public final void P(Status status, e26 e26Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                nof.a(status, e26Var, this.c);
                break;
        }
    }

    @Override // xrd
    public final void f(Status status, pc4 pc4Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                nof.a(status, pc4Var, this.c);
                break;
        }
    }

    private final void T(Status status, pc4 pc4Var) {
    }

    private final void U(Status status, e26 e26Var) {
    }
}
