// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eya implements xo5 {
    public final /* synthetic */ t0b a;

    public eya(t0b t0bVar) {
        this.a = t0bVar;
    }

    @Override // xo5
    public final void a(yo5 yo5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        yo5Var.presentFragment(new qx1(bundle), true);
        iza izaVar = this.a.I;
        e eVar = izaVar.r.k1;
        if (izaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(izaVar.n, true);
            izaVar.n = 0;
        }
        izaVar.d.clear();
        izaVar.e = false;
        izaVar.h = false;
        izaVar.E(0L);
        TLRPC.User b2 = eVar.getMessagesController().b2(Long.valueOf(izaVar.F()));
        if (b2 != null) {
            eVar.getMessagesController().k3(b2, eVar.getClassGuid(), true, null);
        }
    }
}
