// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v34 extends h44 {
    public final /* synthetic */ h44 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v34(h44 h44Var, e eVar, Context context, f6c f6cVar, ArrayList arrayList) {
        super(eVar, context, f6cVar, arrayList);
        this.P1 = h44Var;
    }

    @Override // h44
    public final void B0() {
        this.P1.dismiss();
    }
}
