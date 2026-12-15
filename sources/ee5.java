// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ee5 implements TextWatcher {
    public final /* synthetic */ xf5 a;

    public ee5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        xf5 xf5Var = this.a;
        jo joVar = xf5Var.B1;
        xf5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i = xf5Var.S1;
        String valueOf = codePointCount + 25 > i ? String.valueOf(i - codePointCount) : null;
        joVar.a();
        joVar.setText(valueOf);
        joVar.setTextColor(codePointCount >= i ? -1280137 : -1);
        if (codePointCount > i) {
            gy0.E.a();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
