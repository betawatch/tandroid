// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hjd extends pr5 {
    public final /* synthetic */ TaskCompletionSource b;

    public hjd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // pr5
    public final void T(Status status) {
        dbf.a(status, null, this.b);
    }
}
