// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e56 extends je3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public e56(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // je3
    public final void P(ig9 ig9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        hf9 hf9Var = languageSelectActivity.b;
        int i = hf9Var.D1;
        if (i == -1 || (view = hf9Var.E1) == null) {
            return;
        }
        hf9Var.s1(i, view);
        hf9Var.invalidate();
    }
}
