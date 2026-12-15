// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bid extends bub {
    public final /* synthetic */ aub d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bid(aub aubVar, yb4[] yb4VarArr, boolean z, int i) {
        super(yb4VarArr, z, i);
        this.d = aubVar;
    }

    @Override // bub
    public final void c(z55 z55Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(z55Var, taskCompletionSource);
    }
}
