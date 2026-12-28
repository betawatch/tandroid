// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k5a extends tn3 {
    public final /* synthetic */ zm3 j0;
    public final /* synthetic */ hm3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5a(hm3 hm3Var, kf9 kf9Var, Activity activity, int i, int i2, zm3 zm3Var) {
        super(kf9Var, activity, i, i2);
        this.k0 = hm3Var;
        this.j0 = zm3Var;
    }

    @Override // o4f
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        c5a c5aVar = this.k0.m0;
        c5aVar.e(this.c0 || this.d0 || (arrayList = this.V) == null || !arrayList.isEmpty() || (arrayList2 = this.W) == null || !arrayList2.isEmpty() || (arrayList3 = this.Y) == null || !arrayList3.isEmpty() || (arrayList4 = this.X) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.h0)) {
            c5aVar.d.setText(ki6.M0(2131747736, null));
            c5aVar.e.setVisibility(8);
        } else {
            c5aVar.d.setText(ki6.M0(2131747800, null));
            c5aVar.e.setVisibility(0);
            c5aVar.e.setText(ki6.M0(2131747801, null));
        }
    }
}
