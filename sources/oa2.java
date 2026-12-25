// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oa2 implements TextWatcher {
    public final /* synthetic */ na2 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ra2 c;

    public oa2(ra2 ra2Var, na2 na2Var, int i) {
        this.c = ra2Var;
        this.a = na2Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ta2 ta2Var = (ta2) this.c.e;
        na2 na2Var = this.a;
        if (na2Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? ta2Var.C0 : ta2Var.B0;
        vo9 N = ta2Var.O.N(i2);
        if (N != null && ta2Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            s24.l(editable, na2Var.getEditField().getPaint().getFontMetricsInt(), false);
            ta2Var.R.setDirection(1);
            ta2Var.R.setDelegate(na2Var);
            ta2Var.R.setTranslationY(N.a.getY());
            ta2Var.R.e();
        }
        if (i == 11) {
            ta2Var.g0 = editable;
        } else {
            ta2Var.f0 = editable;
        }
        if (N != null) {
            ta2Var.x0(i2, N.a);
        }
        ta2Var.h0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
