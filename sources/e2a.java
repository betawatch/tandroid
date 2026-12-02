// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class e2a extends sl3 {
    public final /* synthetic */ yk3 g0;
    public final /* synthetic */ fk3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2a(fk3 fk3Var, ub9 ub9Var, Activity activity, int i, int i2, yk3 yk3Var) {
        super(ub9Var, activity, i, i2);
        this.h0 = fk3Var;
        this.g0 = yk3Var;
    }

    @Override // qec
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        w1a w1aVar = this.h0.j0;
        w1aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            w1aVar.d.setText(ue6.M0(2131747885, null));
            w1aVar.e.setVisibility(8);
        } else {
            w1aVar.d.setText(ue6.M0(2131747949, null));
            w1aVar.e.setVisibility(0);
            w1aVar.e.setText(ue6.M0(2131747950, null));
        }
    }
}
