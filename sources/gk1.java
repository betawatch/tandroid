// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        gu0 gu0Var = sk1Var.O0;
        if (sk1Var.L0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        sk1Var.N0 = parseLong;
        long j = sk1Var.D0.amount;
        if (parseLong > j) {
            sk1Var.N0 = j;
            sk1Var.L0 = true;
            gu0Var.setText(Long.toString(j));
            gu0Var.setSelection(gu0Var.getText().length());
            sk1Var.L0 = false;
        }
        sk1Var.M0 = sk1Var.N0 == sk1Var.D0.amount;
        am.r(xj1Var);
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
