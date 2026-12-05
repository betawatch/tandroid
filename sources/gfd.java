// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gfd extends hrb {
    public final /* synthetic */ grb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfd(grb grbVar, ab4[] ab4VarArr, boolean z, int i) {
        super(ab4VarArr, z, i);
        this.d = grbVar;
    }

    @Override // hrb
    public final void c(w35 w35Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(w35Var, taskCompletionSource);
    }
}
