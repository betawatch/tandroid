// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ks4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public ks4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 == null || !(eVar instanceof cw1)) {
            fragmentContextView.l0 = false;
            return;
        }
        me2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? qf6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : pl.k0(currentTime);
        un unVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = qf6.M0(2131743076, null);
        }
        unVar.t(G, true, true);
        pl.f3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
