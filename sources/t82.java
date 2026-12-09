// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t82 implements TextWatcher {
    public final /* synthetic */ s82 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ a40 c;

    public t82(a40 a40Var, s82 s82Var, int i) {
        this.c = a40Var;
        this.a = s82Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        x82 x82Var = (x82) this.c.e;
        s82 s82Var = this.a;
        if (s82Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? x82Var.z0 : x82Var.y0;
        ig9 L = x82Var.L.L(i2);
        if (L != null && x82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            dy3.l(editable, s82Var.getEditField().getPaint().getFontMetricsInt(), false);
            x82Var.O.setDirection(1);
            x82Var.O.setDelegate(s82Var);
            x82Var.O.setTranslationY(L.a.getY());
            x82Var.O.e();
        }
        if (i == 11) {
            x82Var.d0 = editable;
        } else {
            x82Var.c0 = editable;
        }
        if (L != null) {
            x82Var.w0(i2, L.a);
        }
        x82Var.h0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
