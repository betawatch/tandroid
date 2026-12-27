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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ tc6(LaunchActivity launchActivity, byte b) {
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
                    File file = new File(a.h(), cz6.q(new StringBuilder("remote"), launchActivity.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = launchActivity.W0;
                    eqd r = fqd.r(file, tL_theme.title, tL_theme, true);
                    if (r != null) {
                        launchActivity.u0(new atd(r, true, 0, false, false));
                    }
                    launchActivity.j0();
                    break;
                }
                break;
            case 3:
                String str4 = LaunchActivity.I1;
                launchActivity.getClass();
                w41 w41Var = new w41(launchActivity, null);
                w41Var.h(R.raw.email_check_inbox, new String[0]);
                w41Var.b.setText(oo6.M0(2131742157, null));
                e R = LaunchActivity.R();
                if (R != null) {
                    p51.g(R, w41Var, 1500).j();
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
                    launchActivity.s0.getFragmentStack().get(0).showDialog(new cnb(launchActivity, launchActivity.n0, launchActivity.l0, launchActivity.m0));
                    break;
                }
                break;
            case 5:
                String str6 = LaunchActivity.I1;
                um5.j0 = false;
                um5.k(launchActivity);
                break;
            case 6:
                String str7 = LaunchActivity.I1;
                if (an.g != -10 && an.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = an.i) != null && weakReference.get() == launchActivity) {
                    int i = an.h;
                    int i2 = an.g;
                    an.g = -10;
                    an.h = -10;
                    an.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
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
                if (an.S1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) w50.g(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) w50.g(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof de9)) {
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
                launchActivity.u0(new ol6());
                break;
            default:
                String str12 = LaunchActivity.I1;
                if (!launchActivity.C1) {
                    try {
                        df z = dl.z(launchActivity);
                        z.setOnDismissListener(new xc6(launchActivity, b2));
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
