// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qh8 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ sh8 b;

    public qh8(sh8 sh8Var, int i) {
        this.b = sh8Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        sh8 sh8Var = this.b;
        if (sh8Var.L || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            sh8Var.L = true;
            for (int i2 = 0; i2 < Math.min(sh8Var.S - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    sh8Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            sh8Var.L = false;
        }
        if (i != sh8Var.S - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = sh8Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            sh8Var.d[i3].requestFocus();
        }
        int i4 = sh8Var.S;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = sh8Var.getCode();
            if (code.length() == sh8Var.S) {
                sh8Var.h(null);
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
