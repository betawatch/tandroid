// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d58 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ f58 b;

    public d58(f58 f58Var, int i) {
        this.b = f58Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        f58 f58Var = this.b;
        if (f58Var.I || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            f58Var.I = true;
            for (int i2 = 0; i2 < Math.min(f58Var.P - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    f58Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            f58Var.I = false;
        }
        if (i != f58Var.P - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = f58Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            f58Var.d[i3].requestFocus();
        }
        int i4 = f58Var.P;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = f58Var.getCode();
            if (code.length() == f58Var.P) {
                f58Var.h(null);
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
