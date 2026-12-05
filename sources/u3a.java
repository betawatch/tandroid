// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u3a extends jm3 {
    public final /* synthetic */ yk3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3a(yk3 yk3Var, td9 td9Var, Activity activity, int i, int i2) {
        super(td9Var, activity, i, i2, false, null);
        this.l0 = yk3Var;
    }

    @Override // ahc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        t3a t3aVar = this.l0.o0;
        t3aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        t3aVar.d.setText(ag6.M0(2131747845, null));
        t3aVar.e.setVisibility(8);
    }
}
