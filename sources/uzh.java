// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uzh extends tcg {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uzh(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // tcg
    public final void P(Status status, ar5 ar5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                tdi.a(status, ar5Var, this.c);
                break;
        }
    }

    @Override // tcg
    public final void f(Status status, b54 b54Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                tdi.a(status, b54Var, this.c);
                break;
        }
    }

    private final void T(Status status, b54 b54Var) {
    }

    private final void U(Status status, ar5 ar5Var) {
    }
}
