// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r16 extends lc3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public r16(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // lc3
    public final void P(ub9 ub9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        ra9 ra9Var = languageSelectActivity.b;
        int i = ra9Var.D1;
        if (i == -1 || (view = ra9Var.E1) == null) {
            return;
        }
        ra9Var.o1(i, view);
        ra9Var.invalidate();
    }
}
