// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j82 implements x42 {
    public final /* synthetic */ xmc a;
    public final /* synthetic */ o51 b;
    public final /* synthetic */ e c;

    public j82(o51 o51Var, xmc xmcVar, e eVar) {
        this.a = xmcVar;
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
            bg4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new wp8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // x42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new xp8((pga) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // x42
    public final void T() {
    }
}
