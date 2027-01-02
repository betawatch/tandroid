// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p62 implements TextWatcher {
    public final /* synthetic */ o62 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ st c;

    public p62(st stVar, o62 o62Var, int i) {
        this.c = stVar;
        this.a = o62Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        s62 s62Var = (s62) this.c.e;
        o62 o62Var = this.a;
        if (o62Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? s62Var.C0 : s62Var.B0;
        z89 N = s62Var.O.N(i2);
        if (N != null && s62Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            lw3.l(editable, o62Var.getEditField().getPaint().getFontMetricsInt(), false);
            s62Var.R.setDirection(1);
            s62Var.R.setDelegate(o62Var);
            s62Var.R.setTranslationY(N.a.getY());
            s62Var.R.e();
        }
        if (i == 11) {
            s62Var.g0 = editable;
        } else {
            s62Var.f0 = editable;
        }
        if (N != null) {
            s62Var.x0(i2, N.a);
        }
        s62Var.i0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
