// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k2f extends ved {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k2f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // ved
    public final void P(Status status, aw5 aw5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                fbf.a(status, aw5Var, this.c);
                break;
        }
    }

    @Override // ved
    public final void f(Status status, m84 m84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                fbf.a(status, m84Var, this.c);
                break;
        }
    }

    private final void T(Status status, m84 m84Var) {
    }

    private final void U(Status status, aw5 aw5Var) {
    }
}
