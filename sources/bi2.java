// default package

import android.app.Activity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bi2 extends s35 {
    public final /* synthetic */ ji2 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi2(ji2 ji2Var, Activity activity, ji2 ji2Var2) {
        super(activity, ji2Var2);
        this.i1 = ji2Var;
    }

    @Override // s35
    public final void z0() {
        ji2 ji2Var = this.i1;
        ji2Var.getMessagesController().Q(ji2Var.getParentActivity(), ji2Var.n, ji2Var, new ff1(this, (byte) 26));
    }
}
