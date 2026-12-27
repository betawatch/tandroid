// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ffa extends tq3 {
    public final /* synthetic */ zp3 j0;
    public final /* synthetic */ gp3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffa(gp3 gp3Var, oo9 oo9Var, Activity activity, int i, int i2, zp3 zp3Var) {
        super(oo9Var, activity, i, i2);
        this.k0 = gp3Var;
        this.j0 = zp3Var;
    }

    @Override // wde
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        xea xeaVar = this.k0.m0;
        xeaVar.e(this.c0 || this.d0 || (arrayList = this.V) == null || !arrayList.isEmpty() || (arrayList2 = this.W) == null || !arrayList2.isEmpty() || (arrayList3 = this.Y) == null || !arrayList3.isEmpty() || (arrayList4 = this.X) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.h0)) {
            xeaVar.d.setText(qo6.M0(2131747736, null));
            xeaVar.e.setVisibility(8);
        } else {
            xeaVar.d.setText(qo6.M0(2131747800, null));
            xeaVar.e.setVisibility(0);
            xeaVar.e.setText(qo6.M0(2131747801, null));
        }
    }
}
