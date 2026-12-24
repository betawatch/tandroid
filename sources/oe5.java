// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class oe5 implements TextWatcher {
    public final /* synthetic */ jg5 a;

    public oe5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        jg5 jg5Var = this.a;
        jo joVar = jg5Var.B1;
        jg5Var.l5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i = jg5Var.S1;
        String valueOf = codePointCount + 25 > i ? String.valueOf(i - codePointCount) : null;
        joVar.a();
        joVar.setText(valueOf);
        joVar.setTextColor(codePointCount >= i ? -1280137 : -1);
        if (codePointCount > i) {
            cy0.E.a();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
