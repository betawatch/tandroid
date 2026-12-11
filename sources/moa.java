// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class moa implements ii5 {
    public final /* synthetic */ era a;

    public moa(era eraVar) {
        this.a = eraVar;
    }

    @Override // ii5
    public final void a(ji5 ji5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        ji5Var.presentFragment(new hw1(bundle), true);
        rpa rpaVar = this.a.S;
        e eVar = rpaVar.r.y1;
        if (rpaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(rpaVar.n, true);
            rpaVar.n = 0;
        }
        rpaVar.d.clear();
        rpaVar.e = false;
        rpaVar.h = false;
        rpaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(rpaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}
