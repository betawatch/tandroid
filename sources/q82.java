// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q82 implements TextWatcher {
    public final /* synthetic */ p82 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ t82 c;

    public q82(t82 t82Var, p82 p82Var, int i) {
        this.c = t82Var;
        this.a = p82Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        v82 v82Var = (v82) this.c.e;
        p82 p82Var = this.a;
        if (p82Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? v82Var.z0 : v82Var.y0;
        zf9 L = v82Var.L.L(i2);
        if (L != null && v82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            ay3.l(editable, p82Var.getEditField().getPaint().getFontMetricsInt(), false);
            v82Var.O.setDirection(1);
            v82Var.O.setDelegate(p82Var);
            v82Var.O.setTranslationY(L.a.getY());
            v82Var.O.e();
        }
        if (i == 11) {
            v82Var.d0 = editable;
        } else {
            v82Var.c0 = editable;
        }
        if (L != null) {
            v82Var.w0(i2, L.a);
        }
        v82Var.h0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
