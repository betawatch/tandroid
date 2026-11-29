// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ su8(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new z71());
                break;
            case 1:
                eVar.presentFragment(new z71());
                break;
            case 2:
                eVar.presentFragment(new ia3());
                break;
            case 3:
                eVar.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                break;
            case 4:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 5:
                eVar.presentFragment(new DataAutoDownloadActivity(0));
                break;
            case 6:
                eVar.presentFragment(new DataAutoDownloadActivity(1));
                break;
            case 7:
                eVar.presentFragment(new DataAutoDownloadActivity(2));
                break;
            case 8:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 9:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 10:
                jn8 jn8Var = new jn8(eVar, 3, false);
                jn8Var.G0();
                eVar.showDialog(jn8Var);
                break;
            case 11:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 12:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 13:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 14:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 15:
                eVar.presentFragment(new NotificationsCustomSettingsActivity(0, new ArrayList(), null, true));
                break;
            case 16:
                eVar.presentFragment(new ProxyListActivity());
                break;
            case 17:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 18:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 19:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 20:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 21:
                jn8 jn8Var2 = new jn8(eVar, 4, false);
                jn8Var2.G0();
                eVar.showDialog(jn8Var2);
                break;
            case 22:
                eVar.presentFragment(new ytc());
                break;
            case 23:
                ytc.K0(eVar.getContext(), eVar.getResourceProvider());
                break;
            case 24:
                jk.q0(7, null, eVar);
                break;
            case 25:
                jk.q0(8, null, eVar);
                break;
            case 26:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 27:
                mk9.o(1, eVar);
                break;
            case 28:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (d41.a(eVar)) {
                    d41.b0(eVar).I(R.raw.contact_check, nd6.M0(2131742769, null), nd6.M0(2131742768, null)).j();
                    break;
                }
                break;
        }
    }
}
