// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tgd extends pp5 {
    public final /* synthetic */ TaskCompletionSource b;

    public tgd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // pp5
    public final void T(Status status) {
        n8f.a(status, null, this.b);
    }
}
