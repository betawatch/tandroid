// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d5a extends rn3 {
    public final /* synthetic */ hm3 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5a(hm3 hm3Var, kf9 kf9Var, Activity activity, int i, int i2) {
        super(kf9Var, activity, i, i2, false, null);
        this.o0 = hm3Var;
    }

    @Override // o4f
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        c5a c5aVar = this.o0.r0;
        c5aVar.e(this.f0 || this.g0 || (arrayList = this.Z) == null || !arrayList.isEmpty(), z);
        c5aVar.d.setText(ki6.M0(2131747736, null));
        c5aVar.e.setVisibility(8);
    }
}
