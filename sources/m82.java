// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m82 implements b52 {
    public final /* synthetic */ glc a;
    public final /* synthetic */ o51 b;
    public final /* synthetic */ e c;

    public m82(o51 o51Var, glc glcVar, e eVar) {
        this.a = glcVar;
        this.b = o51Var;
        this.c = eVar;
    }

    @Override // b52
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // b52
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new dp8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // b52
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new ep8((pfa) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // b52
    public final void T() {
    }
}
