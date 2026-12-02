// default package

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ p36(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeakReference weakReference;
        byte b = this.a;
        e eVar = null;
        byte b2 = 0;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                launchActivity.v1 = null;
                break;
            case 1:
                String str2 = LaunchActivity.C1;
                launchActivity.getClass();
                a31 a31Var = new a31(launchActivity, null);
                a31Var.h(R.raw.email_check_inbox, new String[0]);
                a31Var.b.setText(pf6.M0(2131742355, null));
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    t31.g(Q, a31Var, 1500).j();
                    try {
                        Q.fragmentView.performHapticFeedback(3, 2);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 2:
                String str3 = LaunchActivity.C1;
                if (!launchActivity.w1) {
                    try {
                        pd z = qj.z(launchActivity);
                        z.setOnDismissListener(new i46(launchActivity, b2));
                        launchActivity.w1 = true;
                        z.show();
                        break;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                break;
            case 3:
                String str4 = LaunchActivity.C1;
                if (!launchActivity.p0.getFragmentStack().isEmpty()) {
                    launchActivity.p0.getFragmentStack().get(0).showDialog(new nab(launchActivity, launchActivity.k0, launchActivity.i0, launchActivity.j0));
                    break;
                }
                break;
            case 4:
                String str5 = LaunchActivity.C1;
                me5.g0 = false;
                me5.k(launchActivity);
                break;
            case 5:
                String str6 = LaunchActivity.C1;
                if (ol.g != -10 && ol.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = ol.i) != null && weakReference.get() == launchActivity) {
                    int i = ol.h;
                    int i2 = ol.g;
                    ol.g = -10;
                    ol.h = -10;
                    ol.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                break;
            case 6:
                String str7 = LaunchActivity.C1;
                if (launchActivity.W0) {
                    launchActivity.W0 = false;
                    launchActivity.H(false, false, true);
                    break;
                }
                break;
            case 7:
                String str8 = LaunchActivity.C1;
                ArrayList arrayList = launchActivity.e0;
                ArrayList arrayList2 = launchActivity.f0;
                if (ol.P1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) z00.g(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) z00.g(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof z29)) {
                    launchActivity.t0(new ProxyListActivity());
                    break;
                }
                break;
            case 8:
                String str9 = LaunchActivity.C1;
                launchActivity.H(false, true, false);
                if (LaunchActivity.Q() != null && LaunchActivity.Q().getLastStoryViewer() != null) {
                    LaunchActivity.Q().getLastStoryViewer().U();
                    break;
                }
                break;
            case 9:
                String str10 = LaunchActivity.C1;
                launchActivity.t0(new oc6());
                break;
            case 10:
                String str11 = LaunchActivity.C1;
                launchActivity.u1 = null;
                break;
            default:
                String str12 = LaunchActivity.C1;
                if (launchActivity.T0 != null) {
                    File file = new File(a.h(), ny6.p(new StringBuilder("remote"), launchActivity.T0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = launchActivity.T0;
                    wtb u = xtb.u(file, tL_theme.title, tL_theme, true);
                    if (u != null) {
                        launchActivity.t0(new nwb(u, true, 0, false, false));
                    }
                    launchActivity.i0();
                    break;
                }
                break;
        }
    }
}
