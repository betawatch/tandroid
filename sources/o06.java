// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o06 extends ic3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public o06(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // ic3
    public final void P(na9 na9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        l99 l99Var = languageSelectActivity.b;
        int i = l99Var.D1;
        if (i == -1 || (view = l99Var.E1) == null) {
            return;
        }
        l99Var.o1(i, view);
        l99Var.invalidate();
    }
}
