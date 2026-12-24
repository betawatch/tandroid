// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ja2 implements w62 {
    public final /* synthetic */ kyc a;
    public final /* synthetic */ f71 b;
    public final /* synthetic */ e c;

    public ja2(f71 f71Var, kyc kycVar, e eVar) {
        this.a = kycVar;
        this.b = f71Var;
        this.c = eVar;
    }

    @Override // w62
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // w62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new dy8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // w62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new ey8((dqa) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // w62
    public final void Y() {
    }
}
