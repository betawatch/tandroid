// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ c89(e eVar, byte b) {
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
                eVar.presentFragment(new mk9());
                break;
            case 3:
                eVar.presentFragment(new vbd());
                break;
            case 4:
                vbd.V0(eVar.getContext(), eVar.getResourceProvider());
                break;
            case 5:
                ek.q0(7, null, eVar);
                break;
            case 6:
                ek.q0(8, null, eVar);
                break;
            case 7:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 8:
                cyb.s(1, eVar);
                break;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (d51.a(eVar)) {
                    d51.b0(eVar).I(R.raw.contact_check, on6.M0(2131742666, null), on6.M0(2131742665, null)).j();
                    break;
                }
                break;
        }
    }
}
