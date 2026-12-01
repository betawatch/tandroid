// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q72 implements f42 {
    public final /* synthetic */ shc a;
    public final /* synthetic */ r41 b;
    public final /* synthetic */ e c;

    public q72(r41 r41Var, shc shcVar, e eVar) {
        this.a = shcVar;
        this.b = r41Var;
        this.c = eVar;
    }

    @Override // f42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new rl8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // f42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new sl8((mca) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // f42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // f42
    public final void S() {
    }
}
