// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mza implements ip5 {
    public final /* synthetic */ a2b a;

    public mza(a2b a2bVar) {
        this.a = a2bVar;
    }

    @Override // ip5
    public final void a(jp5 jp5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        jp5Var.presentFragment(new yx1(bundle), true);
        p0b p0bVar = this.a.I;
        e eVar = p0bVar.r.k1;
        if (p0bVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(p0bVar.n, true);
            p0bVar.n = 0;
        }
        p0bVar.d.clear();
        p0bVar.e = false;
        p0bVar.h = false;
        p0bVar.E(0L);
        TLRPC.User a2 = eVar.getMessagesController().a2(Long.valueOf(p0bVar.F()));
        if (a2 != null) {
            eVar.getMessagesController().j3(a2, eVar.getClassGuid(), true, null);
        }
    }
}
