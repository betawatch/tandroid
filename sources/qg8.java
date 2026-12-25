// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qg8 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ sg8 b;

    public qg8(sg8 sg8Var, int i) {
        this.b = sg8Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        sg8 sg8Var = this.b;
        if (sg8Var.L || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            sg8Var.L = true;
            for (int i2 = 0; i2 < Math.min(sg8Var.S - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    sg8Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            sg8Var.L = false;
        }
        if (i != sg8Var.S - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = sg8Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            sg8Var.d[i3].requestFocus();
        }
        int i4 = sg8Var.S;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = sg8Var.getCode();
            if (code.length() == sg8Var.S) {
                sg8Var.h(null);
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
