// default package

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qc6 extends th3 {
    public final /* synthetic */ LanguageSelectActivity F;

    public qc6(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override // th3
    public final void P(vp9 vp9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        uo9 uo9Var = languageSelectActivity.b;
        int i = uo9Var.G1;
        if (i == -1 || (view = uo9Var.H1) == null) {
            return;
        }
        uo9Var.t1(i, view);
        uo9Var.invalidate();
    }
}
