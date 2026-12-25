// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nea extends yq3 {
    public final /* synthetic */ eq3 j0;
    public final /* synthetic */ lp3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nea(lp3 lp3Var, un9 un9Var, Activity activity, int i, int i2, eq3 eq3Var) {
        super(un9Var, activity, i, i2);
        this.k0 = lp3Var;
        this.j0 = eq3Var;
    }

    @Override // jtc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        fea feaVar = this.k0.m0;
        feaVar.e(this.c0 || this.d0 || (arrayList = this.V) == null || !arrayList.isEmpty() || (arrayList2 = this.W) == null || !arrayList2.isEmpty() || (arrayList3 = this.Y) == null || !arrayList3.isEmpty() || (arrayList4 = this.X) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.h0)) {
            feaVar.d.setText(uo6.M0(2131747736, null));
            feaVar.e.setVisibility(8);
        } else {
            feaVar.d.setText(uo6.M0(2131747800, null));
            feaVar.e.setVisibility(0);
            feaVar.e.setText(uo6.M0(2131747801, null));
        }
    }
}
