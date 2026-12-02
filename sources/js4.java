// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class js4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public js4(FragmentContextView fragmentContextView) {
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
        String G = currentTime >= 86400 ? pf6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : ol.k0(currentTime);
        tn tnVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = pf6.M0(2131743078, null);
        }
        tnVar.t(G, true, true);
        ol.e3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
