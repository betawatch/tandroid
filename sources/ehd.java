// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ehd extends sq5 {
    public final /* synthetic */ TaskCompletionSource b;

    public ehd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // sq5
    public final void T(Status status) {
        z8f.a(status, null, this.b);
    }
}
