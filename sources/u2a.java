// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class u2a extends lm3 {
    public final /* synthetic */ rl3 g0;
    public final /* synthetic */ yk3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2a(yk3 yk3Var, mc9 mc9Var, Activity activity, int i, int i2, rl3 rl3Var) {
        super(mc9Var, activity, i, i2);
        this.h0 = yk3Var;
        this.g0 = rl3Var;
    }

    @Override // lfc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        m2a m2aVar = this.h0.j0;
        m2aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            m2aVar.d.setText(pf6.M0(2131747885, null));
            m2aVar.e.setVisibility(8);
        } else {
            m2aVar.d.setText(pf6.M0(2131747949, null));
            m2aVar.e.setVisibility(0);
            m2aVar.e.setText(pf6.M0(2131747950, null));
        }
    }
}
