// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l04 extends y04 {
    public final /* synthetic */ y04 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l04(y04 y04Var, e eVar, Context context, iwb iwbVar, ArrayList arrayList) {
        super(eVar, context, iwbVar, arrayList);
        this.M1 = y04Var;
    }

    @Override // y04
    public final void B0() {
        this.M1.dismiss();
    }
}
