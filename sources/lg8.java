// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lg8 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ ng8 b;

    public lg8(ng8 ng8Var, int i) {
        this.b = ng8Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        ng8 ng8Var = this.b;
        if (ng8Var.L || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            ng8Var.L = true;
            for (int i2 = 0; i2 < Math.min(ng8Var.S - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    ng8Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            ng8Var.L = false;
        }
        if (i != ng8Var.S - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = ng8Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            ng8Var.d[i3].requestFocus();
        }
        int i4 = ng8Var.S;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = ng8Var.getCode();
            if (code.length() == ng8Var.S) {
                ng8Var.h(null);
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
