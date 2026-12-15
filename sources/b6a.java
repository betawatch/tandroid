// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class b6a extends hn3 {
    public final /* synthetic */ nm3 g0;
    public final /* synthetic */ ul3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6a(ul3 ul3Var, ag9 ag9Var, Activity activity, int i, int i2, nm3 nm3Var) {
        super(ag9Var, activity, i, i2);
        this.h0 = ul3Var;
        this.g0 = nm3Var;
    }

    @Override // kjc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        t5a t5aVar = this.h0.j0;
        t5aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            t5aVar.d.setText(fi6.M0(2131747813, null));
            t5aVar.e.setVisibility(8);
        } else {
            t5aVar.d.setText(fi6.M0(2131747877, null));
            t5aVar.e.setVisibility(0);
            t5aVar.e.setText(fi6.M0(2131747878, null));
        }
    }
}
