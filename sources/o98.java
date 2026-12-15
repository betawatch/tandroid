// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o98 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ q98 b;

    public o98(q98 q98Var, int i) {
        this.b = q98Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        q98 q98Var = this.b;
        if (q98Var.I || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            q98Var.I = true;
            for (int i2 = 0; i2 < Math.min(q98Var.P - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    q98Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            q98Var.I = false;
        }
        if (i != q98Var.P - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = q98Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            q98Var.d[i3].requestFocus();
        }
        int i4 = q98Var.P;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = q98Var.getCode();
            if (code.length() == q98Var.P) {
                q98Var.h(null);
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
