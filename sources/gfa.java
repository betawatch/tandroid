// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gfa extends yq3 {
    public final /* synthetic */ np3 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfa(np3 np3Var, uo9 uo9Var, Activity activity, int i, int i2) {
        super(uo9Var, activity, i, i2, false, null);
        this.o0 = np3Var;
    }

    @Override // suc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        ffa ffaVar = this.o0.r0;
        ffaVar.e(this.f0 || this.g0 || (arrayList = this.Z) == null || !arrayList.isEmpty(), z);
        ffaVar.d.setText(xo6.M0(2131747733, null));
        ffaVar.e.setVisibility(8);
    }
}
