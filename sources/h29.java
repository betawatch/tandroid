// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class h29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;

    public /* synthetic */ h29(e eVar, byte b) {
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
                eVar.presentFragment(new re9());
                break;
            case 3:
                eVar.presentFragment(new wrf());
                break;
            case 4:
                wrf.X0(eVar.getContext(), eVar.getResourceProvider());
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
                mob.t(1, eVar);
                break;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                break;
            default:
                if (v41.a(eVar)) {
                    v41.b0(eVar).I(R.raw.contact_check, fj6.M0(2131742558, null), fj6.M0(2131742557, null)).j();
                    break;
                }
                break;
        }
    }
}
