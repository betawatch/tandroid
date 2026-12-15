// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bqa implements ij5 {
    public final /* synthetic */ tsa a;

    public bqa(tsa tsaVar) {
        this.a = tsaVar;
    }

    @Override // ij5
    public final void a(jj5 jj5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        jj5Var.presentFragment(new gw1(bundle), true);
        gra graVar = this.a.S;
        e eVar = graVar.r.y1;
        if (graVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(graVar.n, true);
            graVar.n = 0;
        }
        graVar.d.clear();
        graVar.e = false;
        graVar.h = false;
        graVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(graVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}
