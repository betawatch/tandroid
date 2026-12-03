// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t2a extends lm3 {
    public final /* synthetic */ rl3 g0;
    public final /* synthetic */ yk3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2a(yk3 yk3Var, lc9 lc9Var, Activity activity, int i, int i2, rl3 rl3Var) {
        super(lc9Var, activity, i, i2);
        this.h0 = yk3Var;
        this.g0 = rl3Var;
    }

    @Override // kfc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        l2a l2aVar = this.h0.j0;
        l2aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            l2aVar.d.setText(of6.M0(2131747885, null));
            l2aVar.e.setVisibility(8);
        } else {
            l2aVar.d.setText(of6.M0(2131747949, null));
            l2aVar.e.setVisibility(0);
            l2aVar.e.setText(of6.M0(2131747950, null));
        }
    }
}
