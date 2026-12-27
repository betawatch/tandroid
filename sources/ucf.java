// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ucf extends cmd {
    public final /* synthetic */ bmd d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ucf(bmd bmdVar, hg4[] hg4VarArr, boolean z, int i) {
        super(hg4VarArr, z, i);
        this.d = bmdVar;
    }

    @Override // cmd
    public final void c(rb5 rb5Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(rb5Var, taskCompletionSource);
    }
}
