// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pgg extends peg {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pgg(mb4 mb4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // peg
    public final void T(Status status, th7 th7Var) {
        switch (this.c) {
            case 0:
                tdi.b(status, th7Var, this.d);
                break;
            default:
                super.T(status, th7Var);
                break;
        }
    }

    @Override // peg
    public final void V(Status status, vh7 vh7Var) {
        switch (this.c) {
            case 1:
                tdi.b(status, vh7Var, this.d);
                break;
            default:
                super.V(status, vh7Var);
                break;
        }
    }
}
