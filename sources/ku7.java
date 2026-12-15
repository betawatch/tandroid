// default package

import android.app.Activity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ku7 extends cec {
    public final /* synthetic */ lu7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku7(lu7 lu7Var, Activity activity, yxb yxbVar) {
        super(activity, yxbVar);
        this.x = lu7Var;
    }

    @Override // cec, vxb
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(cyb.u0(cyb.F6, this.x.getResourceProvider()));
    }
}
