// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rda extends tp3 {
    public final /* synthetic */ io3 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rda(io3 io3Var, bn9 bn9Var, Activity activity, int i, int i2) {
        super(bn9Var, activity, i, i2, false, null);
        this.o0 = io3Var;
    }

    @Override // ksc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        qda qdaVar = this.o0.r0;
        qdaVar.e(this.f0 || this.g0 || (arrayList = this.Z) == null || !arrayList.isEmpty(), z);
        qdaVar.d.setText(on6.M0(2131747777, null));
        qdaVar.e.setVisibility(8);
    }
}
