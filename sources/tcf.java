// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tcf extends jpd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tcf(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // jpd
    public final void P(Status status, x06 x06Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                amf.a(status, x06Var, this.c);
                break;
        }
    }

    @Override // jpd
    public final void f(Status status, jb4 jb4Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                amf.a(status, jb4Var, this.c);
                break;
        }
    }

    private final void T(Status status, jb4 jb4Var) {
    }

    private final void U(Status status, x06 x06Var) {
    }
}
