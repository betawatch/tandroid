// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j82 implements x42 {
    public final /* synthetic */ cnc a;
    public final /* synthetic */ o51 b;
    public final /* synthetic */ e c;

    public j82(o51 o51Var, cnc cncVar, e eVar) {
        this.a = cncVar;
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
            cg4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new zp8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // x42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new aq8((sga) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // x42
    public final void T() {
    }
}
