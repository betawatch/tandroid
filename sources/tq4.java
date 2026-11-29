// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tq4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public tq4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 == null || !(eVar instanceof zv1)) {
            fragmentContextView.l0 = false;
            return;
        }
        be2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? nd6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : hm.j0(currentTime);
        io ioVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = nd6.M0(2131743060, null);
        }
        ioVar.t(G, true, true);
        hm.d3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
