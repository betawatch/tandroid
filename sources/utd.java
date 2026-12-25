// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class utd extends a3c {
    public final /* synthetic */ z2c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public utd(z2c z2cVar, ng4[] ng4VarArr, boolean z, int i) {
        super(ng4VarArr, z, i);
        this.d = z2cVar;
    }

    @Override // a3c
    public final void c(vb5 vb5Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(vb5Var, taskCompletionSource);
    }
}
