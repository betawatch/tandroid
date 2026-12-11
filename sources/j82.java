// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j82 implements x42 {
    public final /* synthetic */ xkc a;
    public final /* synthetic */ o51 b;
    public final /* synthetic */ e c;

    public j82(o51 o51Var, xkc xkcVar, e eVar) {
        this.a = xkcVar;
        this.b = o51Var;
        this.c = eVar;
    }

    @Override // x42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new to8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // x42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new uo8((hfa) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // x42
    public final void T() {
    }
}
