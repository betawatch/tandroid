// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class e82 implements t42 {
    public final /* synthetic */ qic a;
    public final /* synthetic */ e51 b;
    public final /* synthetic */ e c;

    public e82(e51 e51Var, qic qicVar, e eVar) {
        this.a = qicVar;
        this.b = e51Var;
        this.c = eVar;
    }

    @Override // t42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new im8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // t42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new jm8((cda) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // t42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // t42
    public final void T() {
    }
}
