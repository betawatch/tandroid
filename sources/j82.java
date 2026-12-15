// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class j82 implements x42 {
    public final /* synthetic */ qmc a;
    public final /* synthetic */ o51 b;
    public final /* synthetic */ e c;

    public j82(o51 o51Var, qmc qmcVar, e eVar) {
        this.a = qmcVar;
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
            zf4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new tp8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // x42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new up8((mga) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // x42
    public final void T() {
    }
}
