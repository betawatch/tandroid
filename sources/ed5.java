// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ed5 implements TextWatcher {
    public final /* synthetic */ xe5 a;

    public ed5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        xe5 xe5Var = this.a;
        io ioVar = xe5Var.B1;
        xe5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i = xe5Var.S1;
        String valueOf = codePointCount + 25 > i ? String.valueOf(i - codePointCount) : null;
        ioVar.a();
        ioVar.setText(valueOf);
        ioVar.setTextColor(codePointCount >= i ? -1280137 : -1);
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
