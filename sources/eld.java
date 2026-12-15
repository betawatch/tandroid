// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class eld extends ted {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eld(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // ted
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                dbf.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // ted
    public final void R(Status status, ka8 ka8Var) {
        switch (this.b) {
            case 0:
                int i = w80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(z1e.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(ka8Var);
                    break;
                }
        }
    }

    @Override // ted
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                dbf.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
