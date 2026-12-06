// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uze extends gcd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uze(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // gcd
    public final void P(Status status, zt5 zt5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                n8f.a(status, zt5Var, this.c);
                break;
        }
    }

    @Override // gcd
    public final void f(Status status, s74 s74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                n8f.a(status, s74Var, this.c);
                break;
        }
    }

    private final void T(Status status, s74 s74Var) {
    }

    private final void U(Status status, zt5 zt5Var) {
    }
}
