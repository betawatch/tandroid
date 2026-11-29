// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j16 extends hd3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public j16(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // hd3
    public final void P(xa9 xa9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        u99 u99Var = languageSelectActivity.b;
        int i = u99Var.D1;
        if (i == -1 || (view = u99Var.E1) == null) {
            return;
        }
        u99Var.n1(i, view);
        u99Var.invalidate();
    }
}
