// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sic extends y6a {
    public final /* synthetic */ djc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sic(djc djcVar, Context context, k0c k0cVar) {
        super(context, 14.0f, k0cVar);
        this.f = djcVar;
    }

    @Override // y6a
    public final void a(String str) {
        ugb ugbVar = this.f.w;
        tgb tgbVar = ugbVar.T;
        int i = ugbVar.c;
        if (ugbVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(ugbVar.O, true);
            ugbVar.O = 0;
        }
        if (ugbVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(ugbVar.P, true);
            ugbVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            ugbVar.S = null;
            ugbVar.G.clear();
            ugbVar.J.clear();
            ugbVar.F.clear();
            ugbVar.e.b(false);
            ugbVar.f();
        } else {
            ugbVar.S = str.toLowerCase();
        }
        bm.r(tgbVar);
        bm.h3(tgbVar, 300L);
    }
}
