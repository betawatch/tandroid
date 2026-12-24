// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dm1 implements TextWatcher {
    public final /* synthetic */ pm1 a;

    public dm1(pm1 pm1Var) {
        this.a = pm1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        pm1 pm1Var = this.a;
        vl1 vl1Var = pm1Var.i1;
        ad adVar = pm1Var.R0;
        if (pm1Var.O0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        pm1Var.Q0 = parseLong;
        long j = pm1Var.G0.amount;
        if (parseLong > j) {
            pm1Var.Q0 = j;
            pm1Var.O0 = true;
            adVar.setText(Long.toString(j));
            adVar.setSelection(adVar.getText().length());
            pm1Var.O0 = false;
        }
        pm1Var.P0 = pm1Var.Q0 == pm1Var.G0.amount;
        cn.r(vl1Var);
        vl1Var.run();
        pm1Var.P0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
