// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gea extends sq3 {
    public final /* synthetic */ yp3 j0;
    public final /* synthetic */ fp3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gea(fp3 fp3Var, pn9 pn9Var, Activity activity, int i, int i2, yp3 yp3Var) {
        super(pn9Var, activity, i, i2);
        this.k0 = fp3Var;
        this.j0 = yp3Var;
    }

    @Override // kce
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        yda ydaVar = this.k0.m0;
        ydaVar.e(this.c0 || this.d0 || (arrayList = this.V) == null || !arrayList.isEmpty() || (arrayList2 = this.W) == null || !arrayList2.isEmpty() || (arrayList3 = this.Y) == null || !arrayList3.isEmpty() || (arrayList4 = this.X) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.h0)) {
            ydaVar.d.setText(oo6.M0(2131747736, null));
            ydaVar.e.setVisibility(8);
        } else {
            ydaVar.d.setText(oo6.M0(2131747800, null));
            ydaVar.e.setVisibility(0);
            ydaVar.e.setText(oo6.M0(2131747801, null));
        }
    }
}
