// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d82 implements s42 {
    public final /* synthetic */ ubf a;
    public final /* synthetic */ x51 b;
    public final /* synthetic */ e c;

    public d82(x51 x51Var, ubf ubfVar, e eVar) {
        this.a = ubfVar;
        this.b = x51Var;
        this.c = eVar;
    }

    @Override // s42
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // s42
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new gr8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // s42
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new hr8((nha) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // s42
    public final void a0() {
    }
}
