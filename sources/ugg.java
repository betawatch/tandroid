// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ugg extends teg {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ugg(fd4 fd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // teg
    public final void T(Status status, ik7 ik7Var) {
        switch (this.c) {
            case 0:
                jci.b(status, ik7Var, this.d);
                break;
            default:
                super.T(status, ik7Var);
                break;
        }
    }

    @Override // teg
    public final void V(Status status, kk7 kk7Var) {
        switch (this.c) {
            case 1:
                jci.b(status, kk7Var, this.d);
                break;
            default:
                super.V(status, kk7Var);
                break;
        }
    }
}
