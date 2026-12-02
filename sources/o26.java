// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
