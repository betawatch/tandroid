// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fcd extends fad {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fcd(sb4 sb4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // fad
    public final void T(Status status, gj7 gj7Var) {
        switch (this.c) {
            case 0:
                n4f.b(status, gj7Var, this.d);
                break;
            default:
                super.T(status, gj7Var);
                break;
        }
    }

    @Override // fad
    public final void V(Status status, ij7 ij7Var) {
        switch (this.c) {
            case 1:
                n4f.b(status, ij7Var, this.d);
                break;
            default:
                super.V(status, ij7Var);
                break;
        }
    }
}
