// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b4a extends lm3 {
    public final /* synthetic */ rl3 g0;
    public final /* synthetic */ yk3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4a(yk3 yk3Var, td9 td9Var, Activity activity, int i, int i2, rl3 rl3Var) {
        super(td9Var, activity, i, i2);
        this.h0 = yk3Var;
        this.g0 = rl3Var;
    }

    @Override // ahc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        t3a t3aVar = this.h0.j0;
        t3aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            t3aVar.d.setText(ag6.M0(2131747845, null));
            t3aVar.e.setVisibility(8);
        } else {
            t3aVar.d.setText(ag6.M0(2131747909, null));
            t3aVar.e.setVisibility(0);
            t3aVar.e.setText(ag6.M0(2131747910, null));
        }
    }
}
