// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ m09(e eVar, byte b) {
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
                eVar.presentFragment(new sc9());
                break;
            case 2:
                eVar.presentFragment(new ozc());
                break;
            case 3:
                ozc.N0(eVar.getContext(), eVar.getResourceProvider());
                break;
            case 4:
                dk.q0(7, null, eVar);
                break;
            case 5:
                dk.q0(8, null, eVar);
                break;
            case 6:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.U0 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 7:
                op9.o(1, eVar);
                break;
            case 8:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (m41.a(eVar)) {
                    m41.b0(eVar).I(R.raw.contact_check, kh6.M0(2131742734, null), kh6.M0(2131742733, null)).j();
                    break;
                }
                break;
        }
    }
}
