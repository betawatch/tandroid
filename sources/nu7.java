// default package

import android.app.Activity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nu7 extends gec {
    public final /* synthetic */ ou7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu7(ou7 ou7Var, Activity activity, cyb cybVar) {
        super(activity, cybVar);
        this.x = ou7Var;
    }

    @Override // gec, zxb
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(gyb.u0(gyb.F6, this.x.getResourceProvider()));
    }
}
