// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s72 implements l42 {
    public final /* synthetic */ rfc a;
    public final /* synthetic */ f51 b;
    public final /* synthetic */ e c;

    public s72(f51 f51Var, rfc rfcVar, e eVar) {
        this.a = rfcVar;
        this.b = f51Var;
        this.c = eVar;
    }

    @Override // l42
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new oj8((String) arrayList.get(0)));
        }
        this.b.a(true);
    }

    @Override // l42
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new pj8((iaa) arrayList.get(0)));
        }
        this.b.a(true);
    }

    @Override // l42
    public final void y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // l42
    public final void S() {
    }
}
