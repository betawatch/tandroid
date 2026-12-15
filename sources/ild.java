// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ild extends xed {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ild(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // xed
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                hbf.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // xed
    public final void R(Status status, na8 na8Var) {
        switch (this.b) {
            case 0:
                int i = w80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(d2e.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(na8Var);
                    break;
                }
        }
    }

    @Override // xed
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                hbf.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
