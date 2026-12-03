// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class aye extends mad {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aye(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // mad
    public final void P(Status status, kt5 kt5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                q6f.a(status, kt5Var, this.c);
                break;
        }
    }

    @Override // mad
    public final void f(Status status, o74 o74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                q6f.a(status, o74Var, this.c);
                break;
        }
    }

    private final void T(Status status, o74 o74Var) {
    }

    private final void U(Status status, kt5 kt5Var) {
    }
}
