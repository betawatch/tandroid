// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class o26 extends fd3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public o26(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // fd3
    public final void P(zc9 zc9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        ub9 ub9Var = languageSelectActivity.b;
        int i = ub9Var.D1;
        if (i == -1 || (view = ub9Var.E1) == null) {
            return;
        }
        ub9Var.r1(i, view);
        ub9Var.invalidate();
    }
}
