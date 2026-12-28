// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j82 implements TextWatcher {
    public final /* synthetic */ i82 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ m82 c;

    public j82(m82 m82Var, i82 i82Var, int i) {
        this.c = m82Var;
        this.a = i82Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        o82 o82Var = (o82) this.c.e;
        i82 i82Var = this.a;
        if (i82Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? o82Var.C0 : o82Var.B0;
        kg9 N = o82Var.O.N(i2);
        if (N != null && o82Var.R != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            nz3.l(editable, i82Var.getEditField().getPaint().getFontMetricsInt(), false);
            o82Var.R.setDirection(1);
            o82Var.R.setDelegate(i82Var);
            o82Var.R.setTranslationY(N.a.getY());
            o82Var.R.e();
        }
        if (i == 11) {
            o82Var.g0 = editable;
        } else {
            o82Var.f0 = editable;
        }
        if (N != null) {
            o82Var.x0(i2, N.a);
        }
        o82Var.i0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
