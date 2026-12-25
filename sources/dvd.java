// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dvd extends nx5 {
    public final /* synthetic */ TaskCompletionSource b;

    public dvd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // nx5
    public final void T(Status status) {
        fnf.a(status, null, this.b);
    }
}
