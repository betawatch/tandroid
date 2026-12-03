// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
