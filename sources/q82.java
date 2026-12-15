// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        hh9 M = v82Var.L.M(i2);
        if (M != null && v82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            ry3.l(editable, p82Var.getEditField().getPaint().getFontMetricsInt(), false);
            v82Var.O.setDirection(1);
            v82Var.O.setDelegate(p82Var);
            v82Var.O.setTranslationY(M.a.getY());
            v82Var.O.e();
        }
        if (i == 11) {
            v82Var.d0 = editable;
        } else {
            v82Var.c0 = editable;
        }
        if (M != null) {
            v82Var.x0(i2, M.a);
        }
        v82Var.i0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
