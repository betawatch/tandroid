// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dmd extends dkd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dmd(ne4 ne4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // dkd
    public final void T(Status status, po7 po7Var) {
        switch (this.c) {
            case 0:
                nef.b(status, po7Var, this.d);
                break;
            default:
                super.T(status, po7Var);
                break;
        }
    }

    @Override // dkd
    public final void V(Status status, ro7 ro7Var) {
        switch (this.c) {
            case 1:
                nef.b(status, ro7Var, this.d);
                break;
            default:
                super.V(status, ro7Var);
                break;
        }
    }
}
