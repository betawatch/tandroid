// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dz3 extends qz3 {
    public final /* synthetic */ qz3 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz3(qz3 qz3Var, e eVar, Context context, wqb wqbVar, ArrayList arrayList) {
        super(eVar, context, wqbVar, arrayList);
        this.Q1 = qz3Var;
    }

    @Override // qz3
    public final void H0() {
        this.Q1.dismiss();
    }
}
