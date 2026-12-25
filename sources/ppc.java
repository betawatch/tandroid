// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ppc extends ida {
    public final /* synthetic */ aqc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ppc(aqc aqcVar, Context context, z6c z6cVar) {
        super(context, 14.0f, z6cVar);
        this.f = aqcVar;
    }

    @Override // ida
    public final void a(String str) {
        qnb qnbVar = this.f.w;
        pnb pnbVar = qnbVar.W;
        int i = qnbVar.c;
        if (qnbVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(qnbVar.R, true);
            qnbVar.R = 0;
        }
        if (qnbVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(qnbVar.S, true);
            qnbVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            qnbVar.V = null;
            qnbVar.J.clear();
            qnbVar.M.clear();
            qnbVar.I.clear();
            qnbVar.e.b(false);
            qnbVar.f();
        } else {
            qnbVar.V = str.toLowerCase();
        }
        cn.r(pnbVar);
        cn.h3(pnbVar, 300L);
    }
}
