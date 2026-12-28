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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ q66(LaunchActivity launchActivity, byte b) {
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
                String str = LaunchActivity.I1;
                launchActivity.B1 = null;
                break;
            case 1:
                String str2 = LaunchActivity.I1;
                launchActivity.A1 = null;
                break;
            case 2:
                String str3 = LaunchActivity.I1;
                if (launchActivity.W0 != null) {
                    File file = new File(a.h(), ss6.r(new StringBuilder("remote"), launchActivity.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = launchActivity.W0;
                    zie r = aje.r(file, tL_theme.title, tL_theme, true);
                    if (r != null) {
                        launchActivity.u0(new ple(r, true, 0, false, false));
                    }
                    launchActivity.j0();
                    break;
                }
                break;
            case 3:
                String str4 = LaunchActivity.I1;
                launchActivity.getClass();
                u31 u31Var = new u31(launchActivity, null);
                u31Var.h(R.raw.email_check_inbox, new String[0]);
                u31Var.b.setText(ki6.M0(2131742157, null));
                e R = LaunchActivity.R();
                if (R != null) {
                    n41.g(R, u31Var, 1500).j();
                    try {
                        R.fragmentView.performHapticFeedback(3, 2);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 4:
                String str5 = LaunchActivity.I1;
                if (!launchActivity.s0.getFragmentStack().isEmpty()) {
                    launchActivity.s0.getFragmentStack().get(0).showDialog(new tcb(launchActivity, launchActivity.n0, launchActivity.l0, launchActivity.m0));
                    break;
                }
                break;
            case 5:
                String str6 = LaunchActivity.I1;
                rh5.j0 = false;
                rh5.k(launchActivity);
                break;
            case 6:
                String str7 = LaunchActivity.I1;
                if (nm.g != -10 && nm.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = nm.i) != null && weakReference.get() == launchActivity) {
                    int i = nm.h;
                    int i2 = nm.g;
                    nm.g = -10;
                    nm.h = -10;
                    nm.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                break;
            case 7:
                String str8 = LaunchActivity.I1;
                if (launchActivity.Z0) {
                    launchActivity.Z0 = false;
                    launchActivity.H(false, false, true);
                    break;
                }
                break;
            case 8:
                String str9 = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.h0;
                ArrayList arrayList2 = launchActivity.i0;
                if (nm.S1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) h50.g(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) h50.g(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof d69)) {
                    launchActivity.u0(new ProxyListActivity());
                    break;
                }
                break;
            case 9:
                String str10 = LaunchActivity.I1;
                launchActivity.H(false, true, false);
                if (LaunchActivity.R() != null && LaunchActivity.R().getLastStoryViewer() != null) {
                    LaunchActivity.R().getLastStoryViewer().U();
                    break;
                }
                break;
            case 10:
                String str11 = LaunchActivity.I1;
                launchActivity.u0(new kf6());
                break;
            default:
                String str12 = LaunchActivity.I1;
                if (!launchActivity.C1) {
                    try {
                        ze z = qk.z(launchActivity);
                        z.setOnDismissListener(new a76(launchActivity, b2));
                        launchActivity.C1 = true;
                        z.show();
                        break;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                break;
        }
    }
}
