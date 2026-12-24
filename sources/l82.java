// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class l82 implements TextWatcher {
    public final /* synthetic */ k82 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ o82 c;

    public l82(o82 o82Var, k82 k82Var, int i) {
        this.c = o82Var;
        this.a = k82Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        q82 q82Var = (q82) this.c.e;
        k82 k82Var = this.a;
        if (k82Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? q82Var.z0 : q82Var.y0;
        cj9 N = q82Var.L.N(i2);
        if (N != null && q82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            sy3.l(editable, k82Var.getEditField().getPaint().getFontMetricsInt(), false);
            q82Var.O.setDirection(1);
            q82Var.O.setDelegate(k82Var);
            q82Var.O.setTranslationY(N.a.getY());
            q82Var.O.e();
        }
        if (i == 11) {
            q82Var.d0 = editable;
        } else {
            q82Var.c0 = editable;
        }
        if (N != null) {
            q82Var.x0(i2, N.a);
        }
        q82Var.h0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
