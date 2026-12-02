// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
