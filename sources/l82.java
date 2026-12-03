// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class l82 implements TextWatcher {
    public final /* synthetic */ k82 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ q30 c;

    public l82(q30 q30Var, k82 k82Var, int i) {
        this.c = q30Var;
        this.a = k82Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        p82 p82Var = (p82) this.c.e;
        k82 k82Var = this.a;
        if (k82Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? p82Var.z0 : p82Var.y0;
        pd9 L = p82Var.L.L(i2);
        if (L != null && p82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            tx3.l(editable, k82Var.getEditField().getPaint().getFontMetricsInt(), false);
            p82Var.O.setDirection(1);
            p82Var.O.setDelegate(k82Var);
            p82Var.O.setTranslationY(L.a.getY());
            p82Var.O.e();
        }
        if (i == 11) {
            p82Var.d0 = editable;
        } else {
            p82Var.c0 = editable;
        }
        if (L != null) {
            p82Var.w0(i2, L.a);
        }
        p82Var.h0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
