// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bgf extends o9f {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bgf(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // o9f
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                h7h.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // o9f
    public final void R(Status status, lh8 lh8Var) {
        switch (this.b) {
            case 0:
                int i = fa0.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(bxf.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(lh8Var);
                    break;
                }
        }
    }

    @Override // o9f
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                h7h.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
