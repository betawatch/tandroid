// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ndd extends d7d {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ndd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // d7d
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                g3f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // d7d
    public final void R(Status status, c48 c48Var) {
        switch (this.b) {
            case 0:
                int i = n80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(gud.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(c48Var);
                    break;
                }
        }
    }

    @Override // d7d
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                g3f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
