// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class axd extends oqd {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ axd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // oqd
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                fnf.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // oqd
    public final void R(Status status, qh8 qh8Var) {
        switch (this.b) {
            case 0:
                int i = ha0.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(aee.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(qh8Var);
                    break;
                }
        }
    }

    @Override // oqd
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                fnf.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
