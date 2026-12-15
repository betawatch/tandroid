// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a66 extends ve3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public a66(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // ve3
    public final void P(fh9 fh9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        eg9 eg9Var = languageSelectActivity.b;
        int i = eg9Var.D1;
        if (i == -1 || (view = eg9Var.E1) == null) {
            return;
        }
        eg9Var.s1(i, view);
        eg9Var.invalidate();
    }
}
