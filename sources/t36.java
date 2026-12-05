// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t36 extends yd3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public t36(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // yd3
    public final void P(ue9 ue9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        td9 td9Var = languageSelectActivity.b;
        int i = td9Var.D1;
        if (i == -1 || (view = td9Var.E1) == null) {
            return;
        }
        td9Var.r1(i, view);
        td9Var.invalidate();
    }
}
