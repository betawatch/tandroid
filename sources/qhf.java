// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qhf extends dbf {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qhf(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // dbf
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                t8h.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // dbf
    public final void R(Status status, li8 li8Var) {
        switch (this.b) {
            case 0:
                int i = fa0.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(pyf.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(li8Var);
                    break;
                }
        }
    }

    @Override // dbf
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                t8h.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
