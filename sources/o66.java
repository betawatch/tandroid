// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class o66 extends qe3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public o66(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // qe3
    public final void P(cj9 cj9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        bi9 bi9Var = languageSelectActivity.b;
        int i = bi9Var.D1;
        if (i == -1 || (view = bi9Var.E1) == null) {
            return;
        }
        bi9Var.t1(i, view);
        bi9Var.invalidate();
    }
}
