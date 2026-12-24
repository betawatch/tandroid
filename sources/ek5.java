// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ek5 implements TextWatcher {
    public final /* synthetic */ yl5 a;

    public ek5(yl5 yl5Var) {
        this.a = yl5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        yl5 yl5Var = this.a;
        kp kpVar = yl5Var.E1;
        yl5Var.o5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i = yl5Var.V1;
        String valueOf = codePointCount + 25 > i ? String.valueOf(i - codePointCount) : null;
        kpVar.a();
        kpVar.setText(valueOf);
        kpVar.setTextColor(codePointCount >= i ? -1280137 : -1);
        if (codePointCount > i) {
            tz0.H.a();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
