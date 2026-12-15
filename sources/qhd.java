// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qhd extends rtb {
    public final /* synthetic */ qtb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qhd(qtb qtbVar, vb4[] vb4VarArr, boolean z, int i) {
        super(vb4VarArr, z, i);
        this.d = qtbVar;
    }

    @Override // rtb
    public final void c(w55 w55Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(w55Var, taskCompletionSource);
    }
}
