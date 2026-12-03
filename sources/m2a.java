// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m2a extends jm3 {
    public final /* synthetic */ yk3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2a(yk3 yk3Var, lc9 lc9Var, Activity activity, int i, int i2) {
        super(lc9Var, activity, i, i2, false, null);
        this.l0 = yk3Var;
    }

    @Override // kfc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        l2a l2aVar = this.l0.o0;
        l2aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        l2aVar.d.setText(of6.M0(2131747885, null));
        l2aVar.e.setVisibility(8);
    }
}
