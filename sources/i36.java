// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i36 extends yd3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public i36(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // yd3
    public final void P(od9 od9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        lc9 lc9Var = languageSelectActivity.b;
        int i = lc9Var.D1;
        if (i == -1 || (view = lc9Var.E1) == null) {
            return;
        }
        lc9Var.s1(i, view);
        lc9Var.invalidate();
    }
}
