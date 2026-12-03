// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
