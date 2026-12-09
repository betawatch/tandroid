// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class at4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public at4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 == null || !(eVar instanceof kw1)) {
            fragmentContextView.l0 = false;
            return;
        }
        ue2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? kh6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : bm.k0(currentTime);
        ho hoVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = kh6.M0(2131743025, null);
        }
        hoVar.t(G, true, true);
        bm.g3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
