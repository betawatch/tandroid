// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ku4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FragmentContextView b;

    public /* synthetic */ ku4(FragmentContextView fragmentContextView, byte b) {
        this.a = b;
        this.b = fragmentContextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        FragmentContextView fragmentContextView = this.b;
        switch (b) {
            case 0:
                e eVar = fragmentContextView.h;
                if (fragmentContextView.j0 != null && (eVar instanceof yv1)) {
                    oe2 groupCall = fragmentContextView.n.getGroupCall();
                    if (groupCall != null && groupCall.k()) {
                        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
                        String G = currentTime >= 86400 ? fj6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : nm.k0(currentTime);
                        uo uoVar = fragmentContextView.m0;
                        if (!fragmentContextView.l0) {
                            G = fj6.M0(2131742850, null);
                        }
                        uoVar.t(G, true, true);
                        nm.i3(fragmentContextView.p0, 1000L);
                        fragmentContextView.r.invalidate();
                        break;
                    } else {
                        fragmentContextView.k0 = false;
                        fragmentContextView.o0 = false;
                        break;
                    }
                } else {
                    fragmentContextView.o0 = false;
                    break;
                }
                break;
            default:
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.f();
                nm.i3(fragmentContextView.w0, 1000L);
                break;
        }
    }
}
