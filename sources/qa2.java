// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qa2 implements TextWatcher {
    public final /* synthetic */ pa2 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ta2 c;

    public qa2(ta2 ta2Var, pa2 pa2Var, int i) {
        this.c = ta2Var;
        this.a = pa2Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        va2 va2Var = (va2) this.c.e;
        pa2 pa2Var = this.a;
        if (pa2Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? va2Var.C0 : va2Var.B0;
        vp9 N = va2Var.O.N(i2);
        if (N != null && va2Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            u24.l(editable, pa2Var.getEditField().getPaint().getFontMetricsInt(), false);
            va2Var.R.setDirection(1);
            va2Var.R.setDelegate(pa2Var);
            va2Var.R.setTranslationY(N.a.getY());
            va2Var.R.e();
        }
        if (i == 11) {
            va2Var.g0 = editable;
        } else {
            va2Var.f0 = editable;
        }
        if (N != null) {
            va2Var.x0(i2, N.a);
        }
        va2Var.h0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
