// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c48 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ e48 b;

    public c48(e48 e48Var, int i) {
        this.b = e48Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        e48 e48Var = this.b;
        if (e48Var.L || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            e48Var.L = true;
            for (int i2 = 0; i2 < Math.min(e48Var.S - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    e48Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            e48Var.L = false;
        }
        if (i != e48Var.S - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = e48Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            e48Var.d[i3].requestFocus();
        }
        int i4 = e48Var.S;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = e48Var.getCode();
            if (code.length() == e48Var.S) {
                e48Var.h(null);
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
