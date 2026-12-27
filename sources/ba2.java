// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ba2 implements o62 {
    public final /* synthetic */ ege a;
    public final /* synthetic */ y61 b;
    public final /* synthetic */ e c;

    public ba2(y61 y61Var, ege egeVar, e eVar) {
        this.a = egeVar;
        this.b = y61Var;
        this.c = eVar;
    }

    @Override // o62
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // o62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new yw8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // o62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new zw8((woa) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // o62
    public final void Y() {
    }
}
