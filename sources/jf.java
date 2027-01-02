// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf implements te, o28 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ jf(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override // o28
    public final void c(q28 q28Var) {
        String str = LaunchActivity.I1;
        yda.A = false;
        LaunchActivity launchActivity = this.b;
        Intent intent = launchActivity.N0;
        if (intent != null) {
            launchActivity.W(intent, launchActivity.O0, launchActivity.P0, true, null, false, true);
            launchActivity.N0 = null;
        }
        launchActivity.s0.getView().setVisibility(0);
        launchActivity.s0.W(true, true);
        ActionBarLayout actionBarLayout = launchActivity.s0;
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment != null) {
            lastFragment.setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, actionBarLayout.S0);
        }
        if (pm.S1()) {
            ActionBarLayout actionBarLayout2 = launchActivity.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.W(true, true);
                if (launchActivity.t0.getView().getVisibility() == 4) {
                    launchActivity.t0.getView().setVisibility(0);
                }
            }
            ActionBarLayout actionBarLayout3 = launchActivity.u0;
            if (actionBarLayout3 != null) {
                actionBarLayout3.W(true, true);
                launchActivity.u0.getView().setVisibility(0);
            }
        }
        jq7.e().k(jq7.q0, q28Var);
        try {
            is7.o(yhf.w0).d0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    launchActivity.startActivity(intent);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 1:
                launchActivity.u0(new b81());
                break;
            case 2:
                launchActivity.u0(new LanguageSelectActivity());
                break;
            default:
                String str = LaunchActivity.I1;
                rd7.w1(launchActivity.S).O3(2);
                break;
        }
    }
}
