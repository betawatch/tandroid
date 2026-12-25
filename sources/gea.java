// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gea extends wq3 {
    public final /* synthetic */ lp3 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gea(lp3 lp3Var, un9 un9Var, Activity activity, int i, int i2) {
        super(un9Var, activity, i, i2, false, null);
        this.o0 = lp3Var;
    }

    @Override // jtc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        fea feaVar = this.o0.r0;
        feaVar.e(this.f0 || this.g0 || (arrayList = this.Z) == null || !arrayList.isEmpty(), z);
        feaVar.d.setText(uo6.M0(2131747736, null));
        feaVar.e.setVisibility(8);
    }
}
