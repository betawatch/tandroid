// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n2a extends jm3 {
    public final /* synthetic */ yk3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2a(yk3 yk3Var, mc9 mc9Var, Activity activity, int i, int i2) {
        super(mc9Var, activity, i, i2, false, null);
        this.l0 = yk3Var;
    }

    @Override // lfc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        m2a m2aVar = this.l0.o0;
        m2aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        m2aVar.d.setText(pf6.M0(2131747885, null));
        m2aVar.e.setVisibility(8);
    }
}
