// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c04 extends p04 {
    public final /* synthetic */ p04 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c04(p04 p04Var, e eVar, Context context, hvb hvbVar, ArrayList arrayList) {
        super(eVar, context, hvbVar, arrayList);
        this.M1 = p04Var;
    }

    @Override // p04
    public final void B0() {
        this.M1.dismiss();
    }
}
