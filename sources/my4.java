// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class my4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public my4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.j0 == null || !(eVar instanceof wx1)) {
            fragmentContextView.o0 = false;
            return;
        }
        dh2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.k0 = false;
            fragmentContextView.o0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? uo6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : cn.k0(currentTime);
        jp jpVar = fragmentContextView.m0;
        if (!fragmentContextView.l0) {
            G = uo6.M0(2131742885, null);
        }
        jpVar.t(G, true, true);
        cn.h3(fragmentContextView.p0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
