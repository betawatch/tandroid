// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cma implements qg5 {
    public final /* synthetic */ toa a;

    public cma(toa toaVar) {
        this.a = toaVar;
    }

    @Override // qg5
    public final void a(rg5 rg5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        rg5Var.presentFragment(new bw1(bundle), true);
        gna gnaVar = this.a.S;
        e eVar = gnaVar.r.y1;
        if (gnaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(gnaVar.n, true);
            gnaVar.n = 0;
        }
        gnaVar.d.clear();
        gnaVar.e = false;
        gnaVar.h = false;
        gnaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(gnaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().e3(X1, eVar.getClassGuid(), true, null);
        }
    }
}
