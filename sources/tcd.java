// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tcd extends bpb {
    public final /* synthetic */ apb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcd(apb apbVar, ga4[] ga4VarArr, boolean z, int i) {
        super(ga4VarArr, z, i);
        this.d = apbVar;
    }

    @Override // bpb
    public final void c(s25 s25Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(s25Var, taskCompletionSource);
    }
}
