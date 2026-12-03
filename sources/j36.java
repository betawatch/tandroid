// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class j36 extends yd3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public j36(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // yd3
    public final void P(pd9 pd9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        mc9 mc9Var = languageSelectActivity.b;
        int i = mc9Var.D1;
        if (i == -1 || (view = mc9Var.E1) == null) {
            return;
        }
        mc9Var.s1(i, view);
        mc9Var.invalidate();
    }
}
