// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class sdd extends upb {
    public final /* synthetic */ tpb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdd(tpb tpbVar, bb4[] bb4VarArr, boolean z, int i) {
        super(bb4VarArr, z, i);
        this.d = tpbVar;
    }

    @Override // upb
    public final void c(n35 n35Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(n35Var, taskCompletionSource);
    }
}
