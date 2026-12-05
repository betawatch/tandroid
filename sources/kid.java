// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kid extends acd {
    public final /* synthetic */ byte b;
    public final TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kid(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // acd
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                i8f.a(status, Boolean.valueOf(z), this.c);
                break;
        }
    }

    @Override // acd
    public final void R(Status status, d88 d88Var) {
        switch (this.b) {
            case 0:
                int i = l80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (!b) {
                    taskCompletionSource.setException(gzd.a(status));
                    break;
                } else {
                    taskCompletionSource.setResult(d88Var);
                    break;
                }
        }
    }

    @Override // acd
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                i8f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                break;
        }
    }
}
