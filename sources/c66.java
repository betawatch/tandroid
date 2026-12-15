// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c66 extends ve3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public c66(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // ve3
    public final void P(hh9 hh9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        gg9 gg9Var = languageSelectActivity.b;
        int i = gg9Var.D1;
        if (i == -1 || (view = gg9Var.E1) == null) {
            return;
        }
        gg9Var.s1(i, view);
        gg9Var.invalidate();
    }
}
