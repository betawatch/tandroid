// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
