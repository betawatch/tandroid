// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        if (fragmentContextView.g0 == null || !(eVar instanceof zv1)) {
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
        String G = currentTime >= 86400 ? wi6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : bm.k0(currentTime);
        io ioVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = wi6.M0(2131742913, null);
        }
        ioVar.t(G, true, true);
        bm.h3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
