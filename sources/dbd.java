// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dbd extends fm5 {
    public final /* synthetic */ TaskCompletionSource b;

    public dbd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // fm5
    public final void T(Status status) {
        u2f.a(status, null, this.b);
    }
}
