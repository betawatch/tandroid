// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cja implements ud5 {
    public final /* synthetic */ sla a;

    public cja(sla slaVar) {
        this.a = slaVar;
    }

    @Override // ud5
    public final void a(vd5 vd5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        vd5Var.presentFragment(new cv1(bundle), true);
        gka gkaVar = this.a.S;
        e eVar = gkaVar.r.y1;
        if (gkaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(gkaVar.n, true);
            gkaVar.n = 0;
        }
        gkaVar.d.clear();
        gkaVar.e = false;
        gkaVar.h = false;
        gkaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(gkaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().f3(X1, eVar.getClassGuid(), true, null);
        }
    }
}
