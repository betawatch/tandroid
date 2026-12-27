// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v44 extends h54 {
    public final /* synthetic */ h54 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v44(h54 h54Var, e eVar, Context context, bqd bqdVar, ArrayList arrayList) {
        super(eVar, context, bqdVar, arrayList);
        this.P1 = h54Var;
    }

    @Override // h54
    public final void C0() {
        this.P1.dismiss();
    }
}
