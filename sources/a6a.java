// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class a6a extends fn3 {
    public final /* synthetic */ vl3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6a(vl3 vl3Var, gg9 gg9Var, Activity activity, int i, int i2) {
        super(gg9Var, activity, i, i2, false, null);
        this.l0 = vl3Var;
    }

    @Override // vjc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        z5a z5aVar = this.l0.o0;
        z5aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        z5aVar.d.setText(ki6.M0(2131747813, null));
        z5aVar.e.setVisibility(8);
    }
}
