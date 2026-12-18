// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fl1 implements TextWatcher {
    public final /* synthetic */ rl1 a;

    public fl1(rl1 rl1Var) {
        this.a = rl1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        rl1 rl1Var = this.a;
        wk1 wk1Var = rl1Var.i1;
        uu0 uu0Var = rl1Var.R0;
        if (rl1Var.O0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        rl1Var.Q0 = parseLong;
        long j = rl1Var.G0.amount;
        if (parseLong > j) {
            rl1Var.Q0 = j;
            rl1Var.O0 = true;
            uu0Var.setText(Long.toString(j));
            uu0Var.setSelection(uu0Var.getText().length());
            rl1Var.O0 = false;
        }
        rl1Var.P0 = rl1Var.Q0 == rl1Var.G0.amount;
        cm.r(wk1Var);
        wk1Var.run();
        rl1Var.P0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
