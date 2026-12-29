// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nsh extends h5g {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nsh(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // h5g
    public final void P(Status status, iw5 iw5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                o3i.a(status, iw5Var, this.c);
                break;
        }
    }

    @Override // h5g
    public final void f(Status status, u84 u84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                o3i.a(status, u84Var, this.c);
                break;
        }
    }

    private final void T(Status status, u84 u84Var) {
    }

    private final void U(Status status, iw5 iw5Var) {
    }
}
