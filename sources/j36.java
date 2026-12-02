// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
