// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c0a extends vl3 {
    public final /* synthetic */ bl3 g0;
    public final /* synthetic */ hk3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0a(hk3 hk3Var, u99 u99Var, Activity activity, int i, int i2, bl3 bl3Var) {
        super(u99Var, activity, i, i2);
        this.h0 = hk3Var;
        this.g0 = bl3Var;
    }

    @Override // ncc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        uz9 uz9Var = this.h0.j0;
        uz9Var.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            uz9Var.d.setText(nd6.M0(2131747866, null));
            uz9Var.e.setVisibility(8);
        } else {
            uz9Var.d.setText(nd6.M0(2131747930, null));
            uz9Var.e.setVisibility(0);
            uz9Var.e.setText(nd6.M0(2131747931, null));
        }
    }
}
