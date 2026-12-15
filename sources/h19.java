// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ h19(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 1:
                eVar.presentFragment(new DataSettingsActivity());
                break;
            case 2:
                eVar.presentFragment(new od9());
                break;
            case 3:
                eVar.presentFragment(new i1d());
                break;
            case 4:
                i1d.O0(eVar.getContext(), eVar.getResourceProvider());
                break;
            case 5:
                dk.q0(7, null, eVar);
                break;
            case 6:
                dk.q0(8, null, eVar);
                break;
            case 7:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.Y0 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 8:
                ps9.n(1, eVar);
                break;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (m41.a(eVar)) {
                    m41.b0(eVar).I(R.raw.contact_check, hi6.M0(2131742703, null), hi6.M0(2131742702, null)).j();
                    break;
                }
                break;
        }
    }
}
