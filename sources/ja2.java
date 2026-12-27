// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ja2 implements TextWatcher {
    public final /* synthetic */ ia2 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ma2 c;

    public ja2(ma2 ma2Var, ia2 ia2Var, int i) {
        this.c = ma2Var;
        this.a = ia2Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        oa2 oa2Var = (oa2) this.c.e;
        ia2 ia2Var = this.a;
        if (ia2Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? oa2Var.C0 : oa2Var.B0;
        pp9 N = oa2Var.O.N(i2);
        if (N != null && oa2Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            p24.l(editable, ia2Var.getEditField().getPaint().getFontMetricsInt(), false);
            oa2Var.R.setDirection(1);
            oa2Var.R.setDelegate(ia2Var);
            oa2Var.R.setTranslationY(N.a.getY());
            oa2Var.R.e();
        }
        if (i == 11) {
            oa2Var.g0 = editable;
        } else {
            oa2Var.f0 = editable;
        }
        if (N != null) {
            oa2Var.x0(i2, N.a);
        }
        oa2Var.i0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
