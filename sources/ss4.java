// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ss4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public ss4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 == null || !(eVar instanceof bw1)) {
            fragmentContextView.l0 = false;
            return;
        }
        le2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? ag6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : pl.k0(currentTime);
        un unVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = ag6.M0(2131743033, null);
        }
        unVar.t(G, true, true);
        pl.f3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
