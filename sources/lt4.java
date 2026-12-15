// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lt4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public lt4(FragmentContextView fragmentContextView) {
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
        ze2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? fi6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : bm.k0(currentTime);
        io ioVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = fi6.M0(2131742994, null);
        }
        ioVar.t(G, true, true);
        bm.g3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
