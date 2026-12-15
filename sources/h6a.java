// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h6a extends hn3 {
    public final /* synthetic */ om3 g0;
    public final /* synthetic */ vl3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6a(vl3 vl3Var, gg9 gg9Var, Activity activity, int i, int i2, om3 om3Var) {
        super(gg9Var, activity, i, i2);
        this.h0 = vl3Var;
        this.g0 = om3Var;
    }

    @Override // vjc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        z5a z5aVar = this.h0.j0;
        z5aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            z5aVar.d.setText(ki6.M0(2131747813, null));
            z5aVar.e.setVisibility(8);
        } else {
            z5aVar.d.setText(ki6.M0(2131747877, null));
            z5aVar.e.setVisibility(0);
            z5aVar.e.setText(ki6.M0(2131747878, null));
        }
    }
}
