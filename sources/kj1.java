// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class kj1 implements TextWatcher {
    public final /* synthetic */ wj1 a;

    public kj1(wj1 wj1Var) {
        this.a = wj1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        wj1 wj1Var = this.a;
        cj1 cj1Var = wj1Var.f1;
        jt0 jt0Var = wj1Var.O0;
        if (wj1Var.L0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        wj1Var.N0 = parseLong;
        long j = wj1Var.D0.amount;
        if (parseLong > j) {
            wj1Var.N0 = j;
            wj1Var.L0 = true;
            jt0Var.setText(Long.toString(j));
            jt0Var.setSelection(jt0Var.getText().length());
            wj1Var.L0 = false;
        }
        wj1Var.M0 = wj1Var.N0 == wj1Var.D0.amount;
        gl.r(cj1Var);
        cj1Var.run();
        wj1Var.M0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
