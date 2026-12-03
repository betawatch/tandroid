// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class k36 extends zd3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public k36(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // zd3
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
