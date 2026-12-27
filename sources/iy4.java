// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iy4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public iy4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.j0 == null || !(eVar instanceof rx1)) {
            fragmentContextView.o0 = false;
            return;
        }
        wg2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.k0 = false;
            fragmentContextView.o0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? qo6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : an.k0(currentTime);
        hp hpVar = fragmentContextView.m0;
        if (!fragmentContextView.l0) {
            G = qo6.M0(2131742885, null);
        }
        hpVar.t(G, true, true);
        an.i3(fragmentContextView.p0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
