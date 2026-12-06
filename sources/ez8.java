// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ ez8(e eVar, byte b) {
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
                eVar.presentFragment(new nb9());
                break;
            case 2:
                eVar.presentFragment(new wyc());
                break;
            case 3:
                wyc.N0(eVar.getContext(), eVar.getResourceProvider());
                break;
            case 4:
                xj.q0(7, null, eVar);
                break;
            case 5:
                xj.q0(8, null, eVar);
                break;
            case 6:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.U0 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 7:
                to9.o(1, eVar);
                break;
            case 8:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (h41.a(eVar)) {
                    h41.b0(eVar).I(R.raw.contact_check, fg6.M0(2131742743, null), fg6.M0(2131742742, null)).j();
                    break;
                }
                break;
        }
    }
}
