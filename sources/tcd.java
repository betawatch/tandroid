// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
