// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ot4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public ot4(FragmentContextView fragmentContextView) {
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
        String G = currentTime >= 86400 ? ki6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : bm.k0(currentTime);
        io ioVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = ki6.M0(2131742994, null);
        }
        ioVar.t(G, true, true);
        bm.g3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
