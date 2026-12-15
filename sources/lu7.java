// default package

import android.app.Activity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lu7 extends eec {
    public final /* synthetic */ mu7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu7(mu7 mu7Var, Activity activity, ayb aybVar) {
        super(activity, aybVar);
        this.x = mu7Var;
    }

    @Override // eec, xxb
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(eyb.u0(eyb.F6, this.x.getResourceProvider()));
    }
}
