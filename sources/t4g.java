// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t4g extends yee {
    public final /* synthetic */ xee d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4g(xee xeeVar, sc4[] sc4VarArr, boolean z, int i) {
        super(sc4VarArr, z, i);
        this.d = xeeVar;
    }

    @Override // yee
    public final void c(p75 p75Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(p75Var, taskCompletionSource);
    }
}
