// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gk1 implements TextWatcher {
    public final /* synthetic */ sk1 a;

    public gk1(sk1 sk1Var) {
        this.a = sk1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        sk1 sk1Var = this.a;
        xj1 xj1Var = sk1Var.f1;
        cu0 cu0Var = sk1Var.O0;
        if (sk1Var.L0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        sk1Var.N0 = parseLong;
        long j = sk1Var.D0.amount;
        if (parseLong > j) {
            sk1Var.N0 = j;
            sk1Var.L0 = true;
            cu0Var.setText(Long.toString(j));
            cu0Var.setSelection(cu0Var.getText().length());
            sk1Var.L0 = false;
        }
        sk1Var.M0 = sk1Var.N0 == sk1Var.D0.amount;
        bm.r(xj1Var);
        xj1Var.run();
        sk1Var.M0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
