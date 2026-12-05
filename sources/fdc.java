// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fdc extends t2a {
    public final /* synthetic */ qdc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdc(qdc qdcVar, Context context, hvb hvbVar) {
        super(context, 14.0f, hvbVar);
        this.f = qdcVar;
    }

    @Override // t2a
    public final void a(String str) {
        gcb gcbVar = this.f.w;
        fcb fcbVar = gcbVar.T;
        int i = gcbVar.c;
        if (gcbVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(gcbVar.O, true);
            gcbVar.O = 0;
        }
        if (gcbVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(gcbVar.P, true);
            gcbVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            gcbVar.S = null;
            gcbVar.G.clear();
            gcbVar.J.clear();
            gcbVar.F.clear();
            gcbVar.e.b(false);
            gcbVar.f();
        } else {
            gcbVar.S = str.toLowerCase();
        }
        pl.r(fcbVar);
        pl.f3(fcbVar, 300L);
    }
}
