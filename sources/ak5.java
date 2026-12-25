// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ak5 implements TextWatcher {
    public final /* synthetic */ ul5 a;

    public ak5(ul5 ul5Var) {
        this.a = ul5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ul5 ul5Var = this.a;
        kp kpVar = ul5Var.E1;
        ul5Var.o5.a(TextUtils.isEmpty(editable), true);
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        int i = ul5Var.V1;
        String valueOf = codePointCount + 25 > i ? String.valueOf(i - codePointCount) : null;
        kpVar.a();
        kpVar.setText(valueOf);
        kpVar.setTextColor(codePointCount >= i ? -1280137 : -1);
        if (codePointCount > i) {
            sz0.H.a();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
