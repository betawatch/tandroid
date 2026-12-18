// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gtd extends frd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gtd(di4 di4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // frd
    public final void T(Status status, et7 et7Var) {
        switch (this.c) {
            case 0:
                amf.b(status, et7Var, this.d);
                break;
            default:
                super.T(status, et7Var);
                break;
        }
    }

    @Override // frd
    public final void V(Status status, gt7 gt7Var) {
        switch (this.c) {
            case 1:
                amf.b(status, gt7Var, this.d);
                break;
            default:
                super.V(status, gt7Var);
                break;
        }
    }
}
