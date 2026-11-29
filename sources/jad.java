// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jad extends ymb {
    public final /* synthetic */ xmb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jad(xmb xmbVar, da4[] da4VarArr, boolean z, int i) {
        super(da4VarArr, z, i);
        this.d = xmbVar;
    }

    @Override // ymb
    public final void c(w15 w15Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(w15Var, taskCompletionSource);
    }
}
