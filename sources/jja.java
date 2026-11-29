// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jja implements qe5 {
    public final /* synthetic */ zla a;

    public jja(zla zlaVar) {
        this.a = zlaVar;
    }

    @Override // qe5
    public final void a(re5 re5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        re5Var.presentFragment(new zv1(bundle), true);
        nka nkaVar = this.a.S;
        e eVar = nkaVar.r.y1;
        if (nkaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(nkaVar.n, true);
            nkaVar.n = 0;
        }
        nkaVar.d.clear();
        nkaVar.e = false;
        nkaVar.h = false;
        nkaVar.E(0L);
        TLRPC.User Y1 = eVar.getMessagesController().Y1(Long.valueOf(nkaVar.F()));
        if (Y1 != null) {
            eVar.getMessagesController().g3(Y1, eVar.getClassGuid(), true, null);
        }
    }
}
