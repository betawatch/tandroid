// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l4a extends rm3 {
    public final /* synthetic */ xl3 g0;
    public final /* synthetic */ el3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4a(el3 el3Var, ce9 ce9Var, Activity activity, int i, int i2, xl3 xl3Var) {
        super(ce9Var, activity, i, i2);
        this.h0 = el3Var;
        this.g0 = xl3Var;
    }

    @Override // hhc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        d4a d4aVar = this.h0.j0;
        d4aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            d4aVar.d.setText(fg6.M0(2131747846, null));
            d4aVar.e.setVisibility(8);
        } else {
            d4aVar.d.setText(fg6.M0(2131747910, null));
            d4aVar.e.setVisibility(0);
            d4aVar.e.setText(fg6.M0(2131747911, null));
        }
    }
}
