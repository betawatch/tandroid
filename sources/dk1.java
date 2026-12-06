// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dk1 implements TextWatcher {
    public final /* synthetic */ pk1 a;

    public dk1(pk1 pk1Var) {
        this.a = pk1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        pk1 pk1Var = this.a;
        vj1 vj1Var = pk1Var.f1;
        bu0 bu0Var = pk1Var.O0;
        if (pk1Var.L0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        pk1Var.N0 = parseLong;
        long j = pk1Var.D0.amount;
        if (parseLong > j) {
            pk1Var.N0 = j;
            pk1Var.L0 = true;
            bu0Var.setText(Long.toString(j));
            bu0Var.setSelection(bu0Var.getText().length());
            pk1Var.L0 = false;
        }
        pk1Var.M0 = pk1Var.N0 == pk1Var.D0.amount;
        ul.r(vj1Var);
        vj1Var.run();
        pk1Var.M0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
