// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fgd extends jsb {
    public final /* synthetic */ isb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgd(isb isbVar, ib4[] ib4VarArr, boolean z, int i) {
        super(ib4VarArr, z, i);
        this.d = isbVar;
    }

    @Override // jsb
    public final void c(h55 h55Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(h55Var, taskCompletionSource);
    }
}
