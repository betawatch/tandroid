// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ha2 implements u62 {
    public final /* synthetic */ cxc a;
    public final /* synthetic */ d71 b;
    public final /* synthetic */ e c;

    public ha2(d71 d71Var, cxc cxcVar, e eVar) {
        this.a = cxcVar;
        this.b = d71Var;
        this.c = eVar;
    }

    @Override // u62
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // u62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new dx8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // u62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new ex8((dpa) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // u62
    public final void Y() {
    }
}
