// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cgd extends ced {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cgd(wd4 wd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // ced
    public final void T(Status status, rl7 rl7Var) {
        switch (this.c) {
            case 0:
                n8f.b(status, rl7Var, this.d);
                break;
            default:
                super.T(status, rl7Var);
                break;
        }
    }

    @Override // ced
    public final void V(Status status, tl7 tl7Var) {
        switch (this.c) {
            case 1:
                n8f.b(status, tl7Var, this.d);
                break;
            default:
                super.V(status, tl7Var);
                break;
        }
    }
}
