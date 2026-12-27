// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tff extends ix5 {
    public final /* synthetic */ TaskCompletionSource b;

    public tff(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // ix5
    public final void T(Status status) {
        t8h.a(status, null, this.b);
    }
}
