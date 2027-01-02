// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FragmentContextView b;

    public /* synthetic */ cq4(FragmentContextView fragmentContextView, byte b) {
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
                if (fragmentContextView.j0 != null && (eVar instanceof ku1)) {
                    jc2 groupCall = fragmentContextView.n.getGroupCall();
                    if (groupCall != null && groupCall.k()) {
                        int currentTime = groupCall.b.schedule_date - eVar.getConnectionsManager().getCurrentTime();
                        String G = currentTime >= 86400 ? md6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]) : pm.k0(currentTime);
                        wo woVar = fragmentContextView.m0;
                        if (!fragmentContextView.l0) {
                            G = md6.M0(2131742786, null);
                        }
                        woVar.t(G, true, true);
                        pm.i3(fragmentContextView.p0, 1000L);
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
                pm.i3(fragmentContextView.w0, 1000L);
                break;
        }
    }
}
