// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pa5 implements TextWatcher {
    public final /* synthetic */ jc5 a;

    public pa5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        jc5 jc5Var = this.a;
        hn hnVar = jc5Var.B1;
        jc5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i = jc5Var.S1;
        String valueOf = codePointCount + 25 > i ? String.valueOf(i - codePointCount) : null;
        hnVar.a();
        hnVar.setText(valueOf);
        hnVar.setTextColor(codePointCount >= i ? -1280137 : -1);
        if (codePointCount > i) {
            jx0.E.a();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
