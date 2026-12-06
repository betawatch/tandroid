// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class us4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public us4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 == null || !(eVar instanceof gw1)) {
            fragmentContextView.l0 = false;
            return;
        }
        qe2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? fg6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : ul.k0(currentTime);
        zn znVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = fg6.M0(2131743034, null);
        }
        znVar.t(G, true, true);
        ul.f3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
