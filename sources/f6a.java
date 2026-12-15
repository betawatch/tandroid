// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class f6a extends hn3 {
    public final /* synthetic */ om3 g0;
    public final /* synthetic */ vl3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6a(vl3 vl3Var, eg9 eg9Var, Activity activity, int i, int i2, om3 om3Var) {
        super(eg9Var, activity, i, i2);
        this.h0 = vl3Var;
        this.g0 = om3Var;
    }

    @Override // tjc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        x5a x5aVar = this.h0.j0;
        x5aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            x5aVar.d.setText(ii6.M0(2131747813, null));
            x5aVar.e.setVisibility(8);
        } else {
            x5aVar.d.setText(ii6.M0(2131747877, null));
            x5aVar.e.setVisibility(0);
            x5aVar.e.setText(ii6.M0(2131747878, null));
        }
    }
}
