// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jjd extends zcd {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jjd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // zcd
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                i9f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // zcd
    public final void R(Status status, p98 p98Var) {
        switch (this.b) {
            case 0:
                int i = v80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(d0e.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(p98Var);
                    break;
                }
        }
    }

    @Override // zcd
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                i9f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
