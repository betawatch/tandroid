// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ ox8(e eVar, byte b) {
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
                eVar.presentFragment(new x99());
                break;
            case 2:
                eVar.presentFragment(new ywc());
                break;
            case 3:
                ywc.N0(eVar.getContext(), eVar.getResourceProvider());
                break;
            case 4:
                rj.q0(7, null, eVar);
                break;
            case 5:
                rj.q0(8, null, eVar);
                break;
            case 6:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 7:
                ep9.n(1, eVar);
                break;
            case 8:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (c41.a(eVar)) {
                    c41.b0(eVar).I(R.raw.contact_check, qf6.M0(2131742784, null), qf6.M0(2131742783, null)).j();
                    break;
                }
                break;
        }
    }
}
