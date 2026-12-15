// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jjd extends qr5 {
    public final /* synthetic */ TaskCompletionSource b;

    public jjd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // qr5
    public final void T(Status status) {
        fbf.a(status, null, this.b);
    }
}
