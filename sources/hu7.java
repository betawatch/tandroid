// default package

import android.app.Activity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hu7 extends vdc {
    public final /* synthetic */ iu7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu7(iu7 iu7Var, Activity activity, rxb rxbVar) {
        super(activity, rxbVar);
        this.x = iu7Var;
    }

    @Override // vdc, oxb
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(vxb.u0(vxb.F6, this.x.getResourceProvider()));
    }
}
