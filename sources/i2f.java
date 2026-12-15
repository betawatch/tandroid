// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class i2f extends ted {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i2f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // ted
    public final void P(Status status, zv5 zv5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                dbf.a(status, zv5Var, this.c);
                break;
        }
    }

    @Override // ted
    public final void f(Status status, l84 l84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                dbf.a(status, l84Var, this.c);
                break;
        }
    }

    private final void T(Status status, l84 l84Var) {
    }

    private final void U(Status status, zv5 zv5Var) {
    }
}
