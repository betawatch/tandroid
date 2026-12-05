// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k82 implements TextWatcher {
    public final /* synthetic */ j82 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ q30 c;

    public k82(q30 q30Var, j82 j82Var, int i) {
        this.c = q30Var;
        this.a = j82Var;
        this.b = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        o82 o82Var = (o82) this.c.e;
        j82 j82Var = this.a;
        if (j82Var.getTag() != null) {
            return;
        }
        int i = this.b;
        int i2 = i == 11 ? o82Var.z0 : o82Var.y0;
        ue9 L = o82Var.L.L(i2);
        if (L != null && o82Var.O != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            ux3.l(editable, j82Var.getEditField().getPaint().getFontMetricsInt(), false);
            o82Var.O.setDirection(1);
            o82Var.O.setDelegate(j82Var);
            o82Var.O.setTranslationY(L.a.getY());
            o82Var.O.e();
        }
        if (i == 11) {
            o82Var.d0 = editable;
        } else {
            o82Var.c0 = editable;
        }
        if (L != null) {
            o82Var.w0(i2, L.a);
        }
        o82Var.h0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
