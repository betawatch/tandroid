// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ju1 extends nka {
    public boolean R0;
    public final /* synthetic */ ku1 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju1(ku1 ku1Var, Activity activity) {
        super(activity);
        this.S0 = ku1Var;
        this.R0 = true;
    }

    @Override // nka
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = pm.M(4.0f) + getTextWidth();
            ku1 ku1Var = this.S0;
            ku1Var.Z2 = M;
            NumberTextView numberTextView = ku1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
