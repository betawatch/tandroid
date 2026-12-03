// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class n2a extends km3 {
    public final /* synthetic */ zk3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2a(zk3 zk3Var, mc9 mc9Var, Activity activity, int i, int i2) {
        super(mc9Var, activity, i, i2, false, null);
        this.l0 = zk3Var;
    }

    @Override // lfc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        m2a m2aVar = this.l0.o0;
        m2aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        m2aVar.d.setText(qf6.M0(2131747885, null));
        m2aVar.e.setVisibility(8);
    }
}
