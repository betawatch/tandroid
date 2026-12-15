// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e6a extends hn3 {
    public final /* synthetic */ om3 g0;
    public final /* synthetic */ vl3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6a(vl3 vl3Var, dg9 dg9Var, Activity activity, int i, int i2, om3 om3Var) {
        super(dg9Var, activity, i, i2);
        this.h0 = vl3Var;
        this.g0 = om3Var;
    }

    @Override // rjc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        w5a w5aVar = this.h0.j0;
        w5aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            w5aVar.d.setText(hi6.M0(2131747813, null));
            w5aVar.e.setVisibility(8);
        } else {
            w5aVar.d.setText(hi6.M0(2131747877, null));
            w5aVar.e.setVisibility(0);
            w5aVar.e.setText(hi6.M0(2131747878, null));
        }
    }
}
