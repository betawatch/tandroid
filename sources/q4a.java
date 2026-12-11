// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q4a extends sm3 {
    public final /* synthetic */ hl3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4a(hl3 hl3Var, ye9 ye9Var, Activity activity, int i, int i2) {
        super(ye9Var, activity, i, i2, false, null);
        this.l0 = hl3Var;
    }

    @Override // rhc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        p4a p4aVar = this.l0.o0;
        p4aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        p4aVar.d.setText(jh6.M0(2131747829, null));
        p4aVar.e.setVisibility(8);
    }
}
