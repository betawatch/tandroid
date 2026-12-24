// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tvd extends ttd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tvd(hj4 hj4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // ttd
    public final void T(Status status, qu7 qu7Var) {
        switch (this.c) {
            case 0:
                nof.b(status, qu7Var, this.d);
                break;
            default:
                super.T(status, qu7Var);
                break;
        }
    }

    @Override // ttd
    public final void V(Status status, su7 su7Var) {
        switch (this.c) {
            case 1:
                nof.b(status, su7Var, this.d);
                break;
            default:
                super.V(status, su7Var);
                break;
        }
    }
}
