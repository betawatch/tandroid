// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ sh0(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.closeOpenMenuOverlay(true);
                break;
            case 1:
                float f = ChatActivityEnterView.j9;
                if (eVar == null) {
                    if (eVar.getContext() instanceof LaunchActivity) {
                        ((LaunchActivity) eVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                        break;
                    }
                } else {
                    new m09(eVar, 11, false).show();
                    break;
                }
                break;
            case 2:
                eVar.presentFragment(new StickersActivity(0, null));
                break;
            case 3:
                eVar.presentFragment(new vbd());
                break;
            case 4:
                vh0 vh0Var = new vh0();
                vh0Var.a = true;
                eVar.showAsSheet(new PremiumPreviewFragment(0, "effect"), vh0Var);
                break;
            case 5:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 6:
                if (eVar instanceof PremiumPreviewFragment) {
                    PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) eVar;
                    premiumPreviewFragment.t0 = true;
                    premiumPreviewFragment.getMediaDataController().U0(false);
                    premiumPreviewFragment.a.E0(0);
                } else {
                    PremiumPreviewFragment premiumPreviewFragment2 = new PremiumPreviewFragment(0, null);
                    premiumPreviewFragment2.t0 = true;
                    if (eVar != null) {
                        eVar.presentFragment(premiumPreviewFragment2);
                    } else {
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.presentFragment(premiumPreviewFragment2);
                        }
                    }
                }
                if (eVar != null && (eVar.getParentActivity() instanceof LaunchActivity)) {
                    try {
                        eVar.getFragmentView().performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ((LaunchActivity) eVar.getParentActivity()).z0.c(false);
                    break;
                }
                break;
            case 7:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 8:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 9:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 10:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 11:
                eVar.presentFragment(new NotificationsCustomSettingsActivity(0, new ArrayList(), null, true));
                break;
            case 12:
                eVar.presentFragment(new ProxyListActivity());
                break;
            case 13:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 14:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 15:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 16:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 17:
                eVar.presentFragment(new FiltersSetupActivity());
                break;
            case 18:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 19:
            case 20:
            case 25:
            default:
                cyb.s(0, eVar);
                break;
            case 21:
                eVar.presentFragment(new WallpapersListActivity(0));
                break;
            case 22:
                eVar.presentFragment(new WallpapersListActivity(1));
                break;
            case 23:
                eVar.presentFragment(new NotificationsCustomSettingsActivity(2, new ArrayList(), null, true));
                break;
            case 24:
                eVar.presentFragment(new WallpapersListActivity(0));
                break;
            case 26:
            case 27:
                cyb.s(3, eVar);
                break;
            case 28:
                eVar.presentFragment(new NotificationsSettingsActivity());
                break;
        }
    }
}
