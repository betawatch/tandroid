// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class m98 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ o98 b;

    public m98(o98 o98Var, int i) {
        this.b = o98Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        o98 o98Var = this.b;
        if (o98Var.I || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            o98Var.I = true;
            for (int i2 = 0; i2 < Math.min(o98Var.P - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    o98Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            o98Var.I = false;
        }
        if (i != o98Var.P - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = o98Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            o98Var.d[i3].requestFocus();
        }
        int i4 = o98Var.P;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = o98Var.getCode();
            if (code.length() == o98Var.P) {
                o98Var.h(null);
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
