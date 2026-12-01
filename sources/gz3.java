// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class gz3 extends tz3 {
    public final /* synthetic */ tz3 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz3(tz3 tz3Var, e eVar, Context context, atb atbVar, ArrayList arrayList) {
        super(eVar, context, atbVar, arrayList);
        this.M1 = tz3Var;
    }

    @Override // tz3
    public final void B0() {
        this.M1.dismiss();
    }
}
