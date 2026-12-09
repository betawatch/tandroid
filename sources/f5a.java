// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f5a extends vm3 {
    public final /* synthetic */ bm3 g0;
    public final /* synthetic */ il3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5a(il3 il3Var, hf9 hf9Var, Activity activity, int i, int i2, bm3 bm3Var) {
        super(hf9Var, activity, i, i2);
        this.h0 = il3Var;
        this.g0 = bm3Var;
    }

    @Override // bic
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        x4a x4aVar = this.h0.j0;
        x4aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            x4aVar.d.setText(kh6.M0(2131747837, null));
            x4aVar.e.setVisibility(8);
        } else {
            x4aVar.d.setText(kh6.M0(2131747901, null));
            x4aVar.e.setVisibility(0);
            x4aVar.e.setText(kh6.M0(2131747902, null));
        }
    }
}
