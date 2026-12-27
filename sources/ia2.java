// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ia2 implements TextWatcher {
    public final /* synthetic */ ha2 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ la2 c;

    public ia2(la2 la2Var, ha2 ha2Var, int i) {
        this.c = la2Var;
        this.a = ha2Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        na2 na2Var = (na2) this.c.e;
        ha2 ha2Var = this.a;
        if (ha2Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? na2Var.C0 : na2Var.B0;
        qo9 N = na2Var.O.N(i2);
        if (N != null && na2Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            o24.l(editable, ha2Var.getEditField().getPaint().getFontMetricsInt(), false);
            na2Var.R.setDirection(1);
            na2Var.R.setDelegate(ha2Var);
            na2Var.R.setTranslationY(N.a.getY());
            na2Var.R.e();
        }
        if (i == 11) {
            na2Var.g0 = editable;
        } else {
            na2Var.f0 = editable;
        }
        if (N != null) {
            na2Var.x0(i2, N.a);
        }
        na2Var.i0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
