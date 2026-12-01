// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p26 extends fd3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public p26(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // fd3
    public final void P(yc9 yc9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        tb9 tb9Var = languageSelectActivity.b;
        int i = tb9Var.D1;
        if (i == -1 || (view = tb9Var.E1) == null) {
            return;
        }
        tb9Var.r1(i, view);
        tb9Var.invalidate();
    }
}
