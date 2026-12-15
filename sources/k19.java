// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ k19(e eVar, byte b) {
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
                eVar.presentFragment(new rd9());
                break;
            case 3:
                eVar.presentFragment(new m1d());
                break;
            case 4:
                m1d.O0(eVar.getContext(), eVar.getResourceProvider());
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
                ss9.n(1, eVar);
                break;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (m41.a(eVar)) {
                    m41.b0(eVar).I(R.raw.contact_check, ki6.M0(2131742703, null), ki6.M0(2131742702, null)).j();
                    break;
                }
                break;
        }
    }
}
