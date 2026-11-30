// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        if (fragmentContextView.g0 == null || !(eVar instanceof cv1)) {
            fragmentContextView.l0 = false;
            return;
        }
        ed2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? xd6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : hl.k0(currentTime);
        hn hnVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = xd6.M0(2131743084, null);
        }
        hnVar.t(G, true, true);
        hl.e3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
