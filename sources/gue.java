// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gue extends r6d {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gue(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // r6d
    public final void P(Status status, pq5 pq5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                u2f.a(status, pq5Var, this.c);
                break;
        }
    }

    @Override // r6d
    public final void f(Status status, w54 w54Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                u2f.a(status, w54Var, this.c);
                break;
        }
    }

    private final void T(Status status, w54 w54Var) {
    }

    private final void U(Status status, pq5 pq5Var) {
    }
}
