// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b6g extends tr5 {
    public final /* synthetic */ TaskCompletionSource b;

    public b6g(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // tr5
    public final void T(Status status) {
        wzh.a(status, null, this.b);
    }
}
