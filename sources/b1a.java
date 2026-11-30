// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b1a extends al3 {
    public final /* synthetic */ gk3 g0;
    public final /* synthetic */ mj3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1a(mj3 mj3Var, ra9 ra9Var, Activity activity, int i, int i2, gk3 gk3Var) {
        super(ra9Var, activity, i, i2);
        this.h0 = mj3Var;
        this.g0 = gk3Var;
    }

    @Override // jdc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        t0a t0aVar = this.h0.j0;
        t0aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            t0aVar.d.setText(xd6.M0(2131747890, null));
            t0aVar.e.setVisibility(8);
        } else {
            t0aVar.d.setText(xd6.M0(2131747954, null));
            t0aVar.e.setVisibility(0);
            t0aVar.e.setText(xd6.M0(2131747955, null));
        }
    }
}
