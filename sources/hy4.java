// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hy4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public hy4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.j0 == null || !(eVar instanceof qx1)) {
            fragmentContextView.o0 = false;
            return;
        }
        vg2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.k0 = false;
            fragmentContextView.o0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? oo6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : an.k0(currentTime);
        hp hpVar = fragmentContextView.m0;
        if (!fragmentContextView.l0) {
            G = oo6.M0(2131742885, null);
        }
        hpVar.t(G, true, true);
        an.i3(fragmentContextView.p0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
