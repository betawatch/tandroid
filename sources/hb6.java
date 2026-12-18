// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hb6 extends pg3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public hb6(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // pg3
    public final void P(co9 co9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        bn9 bn9Var = languageSelectActivity.b;
        int i = bn9Var.G1;
        if (i == -1 || (view = bn9Var.H1) == null) {
            return;
        }
        bn9Var.s1(i, view);
        bn9Var.invalidate();
    }
}
