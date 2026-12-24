// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oy4 implements Runnable {
    public final /* synthetic */ FragmentContextView a;

    public oy4(FragmentContextView fragmentContextView) {
        this.a = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentContextView fragmentContextView = this.a;
        e eVar = fragmentContextView.h;
        if (fragmentContextView.j0 == null || !(eVar instanceof yx1)) {
            fragmentContextView.o0 = false;
            return;
        }
        fh2 groupCall = fragmentContextView.n.getGroupCall();
        if (groupCall == null || !groupCall.k()) {
            fragmentContextView.k0 = false;
            fragmentContextView.o0 = false;
            return;
        }
        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
        String G = currentTime >= 86400 ? xo6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : cn.k0(currentTime);
        jp jpVar = fragmentContextView.m0;
        if (!fragmentContextView.l0) {
            G = xo6.M0(2131742882, null);
        }
        jpVar.t(G, true, true);
        cn.h3(fragmentContextView.p0, 1000L);
        fragmentContextView.r.invalidate();
    }
}
