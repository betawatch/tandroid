// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
