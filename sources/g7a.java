// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g7a extends un3 {
    public final /* synthetic */ an3 j0;
    public final /* synthetic */ im3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7a(im3 im3Var, ch9 ch9Var, Activity activity, int i, int i2, an3 an3Var) {
        super(ch9Var, activity, i, i2);
        this.k0 = im3Var;
        this.j0 = an3Var;
    }

    @Override // f8f
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        y6a y6aVar = this.k0.m0;
        y6aVar.e(this.c0 || this.d0 || (arrayList = this.V) == null || !arrayList.isEmpty() || (arrayList2 = this.W) == null || !arrayList2.isEmpty() || (arrayList3 = this.Y) == null || !arrayList3.isEmpty() || (arrayList4 = this.X) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.h0)) {
            y6aVar.d.setText(fj6.M0(2131747703, null));
            y6aVar.e.setVisibility(8);
        } else {
            y6aVar.d.setText(fj6.M0(2131747767, null));
            y6aVar.e.setVisibility(0);
            y6aVar.e.setText(fj6.M0(2131747768, null));
        }
    }
}
