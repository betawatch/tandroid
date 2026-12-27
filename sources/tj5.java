// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tj5 implements TextWatcher {
    public final /* synthetic */ nl5 a;

    public tj5(nl5 nl5Var) {
        this.a = nl5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        nl5 nl5Var = this.a;
        ip ipVar = nl5Var.E1;
        nl5Var.o5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i = nl5Var.V1;
        String valueOf = codePointCount + 25 > i ? String.valueOf(i - codePointCount) : null;
        ipVar.a();
        ipVar.setText(valueOf);
        ipVar.setTextColor(codePointCount >= i ? -1280137 : -1);
        if (codePointCount > i) {
            oz0.H.a();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
