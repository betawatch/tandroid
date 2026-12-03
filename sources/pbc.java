// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pbc extends m1a {
    public final /* synthetic */ acc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbc(acc accVar, Context context, rtb rtbVar) {
        super(context, 14.0f, rtbVar);
        this.f = accVar;
    }

    @Override // m1a
    public final void a(String str) {
        tab tabVar = this.f.w;
        sab sabVar = tabVar.T;
        int i = tabVar.c;
        if (tabVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(tabVar.O, true);
            tabVar.O = 0;
        }
        if (tabVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(tabVar.P, true);
            tabVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            tabVar.S = null;
            tabVar.G.clear();
            tabVar.J.clear();
            tabVar.F.clear();
            tabVar.e.b(false);
            tabVar.f();
        } else {
            tabVar.S = str.toLowerCase();
        }
        ol.r(sabVar);
        ol.e3(sabVar, 300L);
    }
}
