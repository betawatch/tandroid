// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oq4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public oq4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 == null || !(eVar instanceof cv1)) {
            fragmentContextView.l0 = false;
            return;
        }
        dd2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? sc6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : gl.k0(currentTime);
        gn gnVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = sc6.M0(2131743084, null);
        }
        gnVar.t(G, true, true);
        gl.e3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
