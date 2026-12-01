// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d2a extends sl3 {
    public final /* synthetic */ yk3 g0;
    public final /* synthetic */ fk3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2a(fk3 fk3Var, tb9 tb9Var, Activity activity, int i, int i2, yk3 yk3Var) {
        super(tb9Var, activity, i, i2);
        this.h0 = fk3Var;
        this.g0 = yk3Var;
    }

    @Override // oec
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        v1a v1aVar = this.h0.j0;
        v1aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            v1aVar.d.setText(ve6.M0(2131747890, null));
            v1aVar.e.setVisibility(8);
        } else {
            v1aVar.d.setText(ve6.M0(2131747954, null));
            v1aVar.e.setVisibility(0);
            v1aVar.e.setText(ve6.M0(2131747955, null));
        }
    }
}
