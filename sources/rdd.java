// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rdd extends upb {
    public final /* synthetic */ tpb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rdd(tpb tpbVar, bb4[] bb4VarArr, boolean z, int i) {
        super(bb4VarArr, z, i);
        this.d = tpbVar;
    }

    @Override // upb
    public final void c(o35 o35Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(o35Var, taskCompletionSource);
    }
}
