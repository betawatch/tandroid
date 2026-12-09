// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q88 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ s88 b;

    public q88(s88 s88Var, int i) {
        this.b = s88Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        s88 s88Var = this.b;
        if (s88Var.I || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            s88Var.I = true;
            for (int i2 = 0; i2 < Math.min(s88Var.P - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    s88Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            s88Var.I = false;
        }
        if (i != s88Var.P - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = s88Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            s88Var.d[i3].requestFocus();
        }
        int i4 = s88Var.P;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = s88Var.getCode();
            if (code.length() == s88Var.P) {
                s88Var.h(null);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
