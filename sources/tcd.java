// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
