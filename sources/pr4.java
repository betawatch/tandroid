// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class pr4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public pr4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.g0 == null || !(eVar instanceof ov1)) {
            fragmentContextView.l0 = false;
            return;
        }
        yd2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.h0 = false;
            fragmentContextView.l0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? ue6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : gl.k0(currentTime);
        gn gnVar = fragmentContextView.j0;
        if (!fragmentContextView.i0) {
            G = ue6.M0(2131743079, null);
        }
        gnVar.t(G, true, true);
        gl.e3(fragmentContextView.m0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
