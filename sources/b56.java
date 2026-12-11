// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b56 extends he3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public b56(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // he3
    public final void P(zf9 zf9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        ye9 ye9Var = languageSelectActivity.b;
        int i = ye9Var.D1;
        if (i == -1 || (view = ye9Var.E1) == null) {
            return;
        }
        ye9Var.s1(i, view);
        ye9Var.invalidate();
    }
}
