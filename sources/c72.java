// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c72 implements TextWatcher {
    public final /* synthetic */ b72 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ s20 c;

    public c72(s20 s20Var, b72 b72Var, int i) {
        this.c = s20Var;
        this.a = b72Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        g72 g72Var = (g72) this.c.e;
        b72 b72Var = this.a;
        if (b72Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? g72Var.o0 : g72Var.n0;
        na9 L = g72Var.s.L(i2);
        if (L != null && g72Var.y != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            yv3.l(editable, b72Var.getEditField().getPaint().getFontMetricsInt(), false);
            g72Var.y.setDirection(1);
            g72Var.y.setDelegate(b72Var);
            g72Var.y.setTranslationY(L.a.getY());
            g72Var.y.e();
        }
        if (i == 11) {
            g72Var.P = editable;
        } else {
            g72Var.O = editable;
        }
        if (L != null) {
            g72Var.h0(i2, L.a);
        }
        g72Var.S();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
