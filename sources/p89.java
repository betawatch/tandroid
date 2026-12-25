// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class p89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ p89(e eVar, byte b) {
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
                eVar.presentFragment(new gl9());
                break;
            case 3:
                eVar.presentFragment(new ycd());
                break;
            case 4:
                ycd.X0(eVar.getContext(), eVar.getResourceProvider());
                break;
            case 5:
                el.q0(7, null, eVar);
                break;
            case 6:
                el.q0(8, null, eVar);
                break;
            case 7:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 8:
                bxb.s(1, eVar);
                break;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (b61.a(eVar)) {
                    b61.b0(eVar).I(R.raw.contact_check, uo6.M0(2131742593, null), uo6.M0(2131742592, null)).j();
                    break;
                }
                break;
        }
    }
}
