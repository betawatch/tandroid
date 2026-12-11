// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class f0f extends scd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // scd
    public final void P(Status status, cv5 cv5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                z8f.a(status, cv5Var, this.c);
                break;
        }
    }

    @Override // scd
    public final void f(Status status, v74 v74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                z8f.a(status, v74Var, this.c);
                break;
        }
    }

    private final void T(Status status, v74 v74Var) {
    }

    private final void U(Status status, cv5 cv5Var) {
    }
}
