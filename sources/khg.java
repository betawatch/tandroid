// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class khg extends po5 {
    public final /* synthetic */ TaskCompletionSource b;

    public khg(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // po5
    public final void T(Status status) {
        jci.a(status, null, this.b);
    }
}
