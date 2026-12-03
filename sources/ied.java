// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ied extends icd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ied(jd4 jd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // icd
    public final void T(Status status, al7 al7Var) {
        switch (this.c) {
            case 0:
                q6f.b(status, al7Var, this.d);
                break;
            default:
                super.T(status, al7Var);
                break;
        }
    }

    @Override // icd
    public final void V(Status status, cl7 cl7Var) {
        switch (this.c) {
            case 1:
                q6f.b(status, cl7Var, this.d);
                break;
            default:
                super.V(status, cl7Var);
                break;
        }
    }
}
