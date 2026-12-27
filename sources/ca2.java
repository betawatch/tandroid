// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ca2 implements p62 {
    public final /* synthetic */ qhe a;
    public final /* synthetic */ z61 b;
    public final /* synthetic */ e c;

    public ca2(z61 z61Var, qhe qheVar, e eVar) {
        this.a = qheVar;
        this.b = z61Var;
        this.c = eVar;
    }

    @Override // p62
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // p62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new yx8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // p62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new zx8((vpa) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // p62
    public final void Y() {
    }
}
