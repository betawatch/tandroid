// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gld extends ved {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gld(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // ved
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                fbf.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // ved
    public final void R(Status status, la8 la8Var) {
        switch (this.b) {
            case 0:
                int i = w80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(b2e.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(la8Var);
                    break;
                }
        }
    }

    @Override // ved
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                fbf.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
