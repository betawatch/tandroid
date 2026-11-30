// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d72 implements TextWatcher {
    public final /* synthetic */ c72 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ s20 c;

    public d72(s20 s20Var, c72 c72Var, int i) {
        this.c = s20Var;
        this.a = c72Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        h72 h72Var = (h72) this.c.e;
        c72 c72Var = this.a;
        if (c72Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? h72Var.o0 : h72Var.n0;
        ub9 L = h72Var.s.L(i2);
        if (L != null && h72Var.y != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            bw3.l(editable, c72Var.getEditField().getPaint().getFontMetricsInt(), false);
            h72Var.y.setDirection(1);
            h72Var.y.setDelegate(c72Var);
            h72Var.y.setTranslationY(L.a.getY());
            h72Var.y.e();
        }
        if (i == 11) {
            h72Var.P = editable;
        } else {
            h72Var.O = editable;
        }
        if (L != null) {
            h72Var.i0(i2, L.a);
        }
        h72Var.S();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
