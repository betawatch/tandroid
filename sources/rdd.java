// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rdd extends tpb {
    public final /* synthetic */ spb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rdd(spb spbVar, ab4[] ab4VarArr, boolean z, int i) {
        super(ab4VarArr, z, i);
        this.d = spbVar;
    }

    @Override // tpb
    public final void c(m35 m35Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(m35Var, taskCompletionSource);
    }
}
