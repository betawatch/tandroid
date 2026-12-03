// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d82 implements s42 {
    public final /* synthetic */ pic a;
    public final /* synthetic */ d51 b;
    public final /* synthetic */ e c;

    public d82(d51 d51Var, pic picVar, e eVar) {
        this.a = picVar;
        this.b = d51Var;
        this.c = eVar;
    }

    @Override // s42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new hm8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // s42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new im8((bda) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // s42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // s42
    public final void T() {
    }
}
