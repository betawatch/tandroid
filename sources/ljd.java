// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ljd extends sr5 {
    public final /* synthetic */ TaskCompletionSource b;

    public ljd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // sr5
    public final void T(Status status) {
        hbf.a(status, null, this.b);
    }
}
