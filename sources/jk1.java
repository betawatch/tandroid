// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jk1 implements TextWatcher {
    public final /* synthetic */ vk1 a;

    public jk1(vk1 vk1Var) {
        this.a = vk1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        vk1 vk1Var = this.a;
        ak1 ak1Var = vk1Var.f1;
        gu0 gu0Var = vk1Var.O0;
        if (vk1Var.L0) {
            return;
        }
        long parseLong = TextUtils.isEmpty(editable) ? 0L : Long.parseLong(editable.toString());
        vk1Var.N0 = parseLong;
        long j = vk1Var.D0.amount;
        if (parseLong > j) {
            vk1Var.N0 = j;
            vk1Var.L0 = true;
            gu0Var.setText(Long.toString(j));
            gu0Var.setSelection(gu0Var.getText().length());
            vk1Var.L0 = false;
        }
        vk1Var.M0 = vk1Var.N0 == vk1Var.D0.amount;
        bm.r(ak1Var);
        ak1Var.run();
        vk1Var.M0 = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
