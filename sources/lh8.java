// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lh8 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ nh8 b;

    public lh8(nh8 nh8Var, int i) {
        this.b = nh8Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        nh8 nh8Var = this.b;
        if (nh8Var.L || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            nh8Var.L = true;
            for (int i2 = 0; i2 < Math.min(nh8Var.S - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    nh8Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            nh8Var.L = false;
        }
        if (i != nh8Var.S - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = nh8Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            nh8Var.d[i3].requestFocus();
        }
        int i4 = nh8Var.S;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = nh8Var.getCode();
            if (code.length() == nh8Var.S) {
                nh8Var.h(null);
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
