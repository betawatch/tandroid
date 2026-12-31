// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r68 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ t68 b;

    public r68(t68 t68Var, int i) {
        this.b = t68Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        t68 t68Var = this.b;
        if (t68Var.L || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            t68Var.L = true;
            for (int i2 = 0; i2 < Math.min(t68Var.S - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    t68Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            t68Var.L = false;
        }
        if (i != t68Var.S - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = t68Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            t68Var.d[i3].requestFocus();
        }
        int i4 = t68Var.S;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = t68Var.getCode();
            if (code.length() == t68Var.S) {
                t68Var.h(null);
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
