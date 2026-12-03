// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dma implements rg5 {
    public final /* synthetic */ uoa a;

    public dma(uoa uoaVar) {
        this.a = uoaVar;
    }

    @Override // rg5
    public final void a(sg5 sg5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        sg5Var.presentFragment(new bw1(bundle), true);
        hna hnaVar = this.a.S;
        e eVar = hnaVar.r.y1;
        if (hnaVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(hnaVar.n, true);
            hnaVar.n = 0;
        }
        hnaVar.d.clear();
        hnaVar.e = false;
        hnaVar.h = false;
        hnaVar.E(0L);
        TLRPC.User X1 = eVar.getMessagesController().X1(Long.valueOf(hnaVar.F()));
        if (X1 != null) {
            eVar.getMessagesController().e3(X1, eVar.getClassGuid(), true, null);
        }
    }
}
