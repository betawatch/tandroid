// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bjd extends scd {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bjd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // scd
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                z8f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // scd
    public final void R(Status status, f98 f98Var) {
        switch (this.b) {
            case 0:
                int i = v80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(wzd.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(f98Var);
                    break;
                }
        }
    }

    @Override // scd
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                z8f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
