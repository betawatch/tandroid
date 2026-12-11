// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ogd extends oed {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ogd(zd4 zd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // oed
    public final void T(Status status, km7 km7Var) {
        switch (this.c) {
            case 0:
                z8f.b(status, km7Var, this.d);
                break;
            default:
                super.T(status, km7Var);
                break;
        }
    }

    @Override // oed
    public final void V(Status status, mm7 mm7Var) {
        switch (this.c) {
            case 1:
                z8f.b(status, mm7Var, this.d);
                break;
            default:
                super.V(status, mm7Var);
                break;
        }
    }
}
