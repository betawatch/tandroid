// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fhg extends rm5 {
    public final /* synthetic */ TaskCompletionSource b;

    public fhg(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override // rm5
    public final void T(Status status) {
        tdi.a(status, null, this.b);
    }
}
