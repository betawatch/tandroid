// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class e82 implements r42 {
    public final /* synthetic */ cqc a;
    public final /* synthetic */ l51 b;
    public final /* synthetic */ e c;

    public e82(l51 l51Var, cqc cqcVar, e eVar) {
        this.a = cqcVar;
        this.b = l51Var;
        this.c = eVar;
    }

    @Override // r42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // r42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new pr8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // r42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new qr8((oia) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // r42
    public final void S() {
    }
}
