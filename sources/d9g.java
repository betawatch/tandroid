// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d9g extends d7g {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d9g(if4 if4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // d7g
    public final void T(Status status, oo7 oo7Var) {
        switch (this.c) {
            case 0:
                o3i.b(status, oo7Var, this.d);
                break;
            default:
                super.T(status, oo7Var);
                break;
        }
    }

    @Override // d7g
    public final void V(Status status, qo7 qo7Var) {
        switch (this.c) {
            case 1:
                o3i.b(status, qo7Var, this.d);
                break;
            default:
                super.V(status, qo7Var);
                break;
        }
    }
}
