// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class b04 extends o04 {
    public final /* synthetic */ o04 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b04(o04 o04Var, e eVar, Context context, rtb rtbVar, ArrayList arrayList) {
        super(eVar, context, rtbVar, arrayList);
        this.M1 = o04Var;
    }

    @Override // o04
    public final void B0() {
        this.M1.dismiss();
    }
}
