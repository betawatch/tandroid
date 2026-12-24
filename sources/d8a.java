// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class d8a extends hn3 {
    public final /* synthetic */ om3 g0;
    public final /* synthetic */ ul3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8a(ul3 ul3Var, bi9 bi9Var, Activity activity, int i, int i2, om3 om3Var) {
        super(bi9Var, activity, i, i2);
        this.h0 = ul3Var;
        this.g0 = om3Var;
    }

    @Override // jmc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        v7a v7aVar = this.h0.j0;
        v7aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            v7aVar.d.setText(wi6.M0(2131747764, null));
            v7aVar.e.setVisibility(8);
        } else {
            v7aVar.d.setText(wi6.M0(2131747828, null));
            v7aVar.e.setVisibility(0);
            v7aVar.e.setText(wi6.M0(2131747829, null));
        }
    }
}
