// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p82 implements TextWatcher {
    public final /* synthetic */ o82 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ v30 c;

    public p82(v30 v30Var, o82 o82Var, int i) {
        this.c = v30Var;
        this.a = o82Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        t82 t82Var = (t82) this.c.e;
        o82 o82Var = this.a;
        if (o82Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? t82Var.z0 : t82Var.y0;
        ef9 L = t82Var.L.L(i2);
        if (L != null && t82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            yx3.l(editable, o82Var.getEditField().getPaint().getFontMetricsInt(), false);
            t82Var.O.setDirection(1);
            t82Var.O.setDelegate(o82Var);
            t82Var.O.setTranslationY(L.a.getY());
            t82Var.O.e();
        }
        if (i == 11) {
            t82Var.d0 = editable;
        } else {
            t82Var.c0 = editable;
        }
        if (L != null) {
            t82Var.w0(i2, L.a);
        }
        t82Var.h0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
