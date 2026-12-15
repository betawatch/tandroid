// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sfc extends w4a {
    public final /* synthetic */ dgc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sfc(dgc dgcVar, Context context, rxb rxbVar) {
        super(context, 14.0f, rxbVar);
        this.f = dgcVar;
    }

    @Override // w4a
    public final void a(String str) {
        teb tebVar = this.f.w;
        seb sebVar = tebVar.T;
        int i = tebVar.c;
        if (tebVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(tebVar.O, true);
            tebVar.O = 0;
        }
        if (tebVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(tebVar.P, true);
            tebVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            tebVar.S = null;
            tebVar.G.clear();
            tebVar.J.clear();
            tebVar.F.clear();
            tebVar.e.b(false);
            tebVar.f();
        } else {
            tebVar.S = str.toLowerCase();
        }
        bm.r(sebVar);
        bm.g3(sebVar, 300L);
    }
}
