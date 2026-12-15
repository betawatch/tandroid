// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mu1 extends xp0 {
    public final /* synthetic */ pu1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu1(pu1 pu1Var, Context context, int i, ayb aybVar) {
        super(i, aybVar, context);
        this.f = pu1Var;
    }

    @Override // xp0
    public final int getSideMenuWidth() {
        gw1 gw1Var = this.f.R;
        int i = gw1.Pd;
        return gw1Var.l7();
    }
}
