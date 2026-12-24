// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class nld extends lwb {
    public final /* synthetic */ kwb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nld(kwb kwbVar, vb4[] vb4VarArr, boolean z, int i) {
        super(vb4VarArr, z, i);
        this.d = kwbVar;
    }

    @Override // lwb
    public final void c(k65 k65Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(k65Var, taskCompletionSource);
    }
}
