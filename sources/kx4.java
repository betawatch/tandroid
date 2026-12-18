// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kx4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public kx4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.j0 == null || !(eVar instanceof zw1)) {
            fragmentContextView.o0 = false;
            return;
        }
        bg2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.k0 = false;
            fragmentContextView.o0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? on6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : cm.k0(currentTime);
        jo joVar = fragmentContextView.m0;
        if (!fragmentContextView.l0) {
            G = on6.M0(2131742958, null);
        }
        joVar.t(G, true, true);
        cm.g3(fragmentContextView.p0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
