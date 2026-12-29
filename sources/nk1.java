// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nk1 implements TextWatcher {
    public final /* synthetic */ zk1 a;

    public nk1(zk1 zk1Var) {
        this.a = zk1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        zk1 zk1Var = this.a;
        fk1 fk1Var = zk1Var.i1;
        wc wcVar = zk1Var.R0;
        if (zk1Var.O0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        zk1Var.Q0 = parseLong;
        long j = zk1Var.G0.amount;
        if (parseLong > j) {
            zk1Var.Q0 = j;
            zk1Var.O0 = true;
            wcVar.setText(Long.toString(j));
            wcVar.setSelection(wcVar.getText().length());
            zk1Var.O0 = false;
        }
        zk1Var.P0 = zk1Var.Q0 == zk1Var.G0.amount;
        nm.r(fk1Var);
        fk1Var.run();
        zk1Var.P0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
