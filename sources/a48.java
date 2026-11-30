// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a48 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ c48 b;

    public a48(c48 c48Var, int i) {
        this.b = c48Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        c48 c48Var = this.b;
        if (c48Var.I || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            c48Var.I = true;
            for (int i2 = 0; i2 < Math.min(c48Var.P - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    c48Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            c48Var.I = false;
        }
        if (i != c48Var.P - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = c48Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            c48Var.d[i3].requestFocus();
        }
        int i4 = c48Var.P;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = c48Var.getCode();
            if (code.length() == c48Var.P) {
                c48Var.h(null);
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
