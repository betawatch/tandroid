// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bm1 implements TextWatcher {
    public final /* synthetic */ nm1 a;

    public bm1(nm1 nm1Var) {
        this.a = nm1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        nm1 nm1Var = this.a;
        tl1 tl1Var = nm1Var.i1;
        ad adVar = nm1Var.R0;
        if (nm1Var.O0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        nm1Var.Q0 = parseLong;
        long j = nm1Var.G0.amount;
        if (parseLong > j) {
            nm1Var.Q0 = j;
            nm1Var.O0 = true;
            adVar.setText(Long.toString(j));
            adVar.setSelection(adVar.getText().length());
            nm1Var.O0 = false;
        }
        nm1Var.P0 = nm1Var.Q0 == nm1Var.G0.amount;
        cn.r(tl1Var);
        tl1Var.run();
        nm1Var.P0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
