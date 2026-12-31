// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e72 implements TextWatcher {
    public final /* synthetic */ d72 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ st c;

    public e72(st stVar, d72 d72Var, int i) {
        this.c = stVar;
        this.a = d72Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        i72 i72Var = (i72) this.c.e;
        d72 d72Var = this.a;
        if (d72Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? i72Var.C0 : i72Var.B0;
        rc9 N = i72Var.O.N(i2);
        if (N != null && i72Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            wx3.l(editable, d72Var.getEditField().getPaint().getFontMetricsInt(), false);
            i72Var.R.setDirection(1);
            i72Var.R.setDelegate(d72Var);
            i72Var.R.setTranslationY(N.a.getY());
            i72Var.R.e();
        }
        if (i == 11) {
            i72Var.g0 = editable;
        } else {
            i72Var.f0 = editable;
        }
        if (N != null) {
            i72Var.w0(i2, N.a);
        }
        i72Var.h0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
