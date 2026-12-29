// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mqa implements oj5, ora {
    public final /* synthetic */ nsa a;

    public /* synthetic */ mqa(nsa nsaVar) {
        this.a = nsaVar;
    }

    @Override // ora
    public final a8 X0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        nsa nsaVar = this.a;
        a8 e = nsaVar.h.e(0, i, str);
        if (z) {
            int i2 = yle.j7;
            e.d(nsaVar.e0(i2), nsaVar.e0(i2));
        }
        e.setOnClickListener(new fy2(this, z2, runnable));
        return e;
    }

    @Override // oj5
    public final void d(pj5 pj5Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", j);
        bundle.putBoolean("just_created_chat", true);
        pj5Var.presentFragment(new yv1(bundle), true);
        era eraVar = this.a.I;
        e eVar = eraVar.r.k1;
        if (eraVar.n != 0) {
            eVar.getConnectionsManager().cancelRequest(eraVar.n, true);
            eraVar.n = 0;
        }
        eraVar.d.clear();
        eraVar.e = false;
        eraVar.h = false;
        eraVar.E(0L);
        k2d b2 = eVar.getMessagesController().b2(Long.valueOf(eraVar.F()));
        if (b2 != null) {
            eVar.getMessagesController().i3(b2, eVar.getClassGuid(), true, null);
        }
    }

    @Override // ora
    public final void o0() {
        this.a.h.a(-1);
    }

    @Override // ora
    public final a8 q0(String str) {
        nva nvaVar = this.a.h;
        return nvaVar.d(0, 0, null, str, true, true, nvaVar.q0);
    }
}
