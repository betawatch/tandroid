// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nfa extends ar3 {
    public final /* synthetic */ gq3 j0;
    public final /* synthetic */ np3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nfa(np3 np3Var, uo9 uo9Var, Activity activity, int i, int i2, gq3 gq3Var) {
        super(uo9Var, activity, i, i2);
        this.k0 = np3Var;
        this.j0 = gq3Var;
    }

    @Override // suc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        ffa ffaVar = this.k0.m0;
        ffaVar.e(this.c0 || this.d0 || (arrayList = this.V) == null || !arrayList.isEmpty() || (arrayList2 = this.W) == null || !arrayList2.isEmpty() || (arrayList3 = this.Y) == null || !arrayList3.isEmpty() || (arrayList4 = this.X) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.h0)) {
            ffaVar.d.setText(xo6.M0(2131747733, null));
            ffaVar.e.setVisibility(8);
        } else {
            ffaVar.d.setText(xo6.M0(2131747797, null));
            ffaVar.e.setVisibility(0);
            ffaVar.e.setText(xo6.M0(2131747798, null));
        }
    }
}
