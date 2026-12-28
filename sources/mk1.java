// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mk1 implements TextWatcher {
    public final /* synthetic */ yk1 a;

    public mk1(yk1 yk1Var) {
        this.a = yk1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        yk1 yk1Var = this.a;
        ek1 ek1Var = yk1Var.i1;
        wc wcVar = yk1Var.R0;
        if (yk1Var.O0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        yk1Var.Q0 = parseLong;
        long j = yk1Var.G0.amount;
        if (parseLong > j) {
            yk1Var.Q0 = j;
            yk1Var.O0 = true;
            wcVar.setText(Long.toString(j));
            wcVar.setSelection(wcVar.getText().length());
            yk1Var.O0 = false;
        }
        yk1Var.P0 = yk1Var.Q0 == yk1Var.G0.amount;
        nm.r(ek1Var);
        ek1Var.run();
        yk1Var.P0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
