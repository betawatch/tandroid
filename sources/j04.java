// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j04 extends w04 {
    public final /* synthetic */ w04 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j04(w04 w04Var, e eVar, Context context, ewb ewbVar, ArrayList arrayList) {
        super(eVar, context, ewbVar, arrayList);
        this.M1 = w04Var;
    }

    @Override // w04
    public final void B0() {
        this.M1.dismiss();
    }
}
