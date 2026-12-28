// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ q09(e eVar, byte b) {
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
                eVar.presentFragment(new zc9());
                break;
            case 3:
                eVar.presentFragment(new cof());
                break;
            case 4:
                cof.X0(eVar.getContext(), eVar.getResourceProvider());
                break;
            case 5:
                qk.q0(7, null, eVar);
                break;
            case 6:
                qk.q0(8, null, eVar);
                break;
            case 7:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                eVar.presentFragment(themeActivity);
                break;
            case 8:
                emb.t(1, eVar);
                break;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (u41.a(eVar)) {
                    u41.b0(eVar).I(R.raw.contact_check, ki6.M0(2131742593, null), ki6.M0(2131742592, null)).j();
                    break;
                }
                break;
        }
    }
}
