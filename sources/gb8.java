// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gb8 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ ib8 b;

    public gb8(ib8 ib8Var, int i) {
        this.b = ib8Var;
        this.a = i;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length;
        String code;
        ib8 ib8Var = this.b;
        if (ib8Var.L || (length = editable.length()) < 1) {
            return;
        }
        int i = this.a;
        if (length > 1) {
            String obj = editable.toString();
            ib8Var.L = true;
            for (int i2 = 0; i2 < Math.min(ib8Var.S - i, length); i2++) {
                if (i2 == 0) {
                    editable.replace(0, length, obj.substring(i2, i2 + 1));
                } else {
                    ib8Var.d[i + i2].setText(obj.substring(i2, i2 + 1));
                }
            }
            ib8Var.L = false;
        }
        if (i != ib8Var.S - 1) {
            int i3 = i + 1;
            EditTextBoldCursor editTextBoldCursor = ib8Var.d[i3];
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
            ib8Var.d[i3].requestFocus();
        }
        int i4 = ib8Var.S;
        if (i == i4 - 1 || (i == i4 - 2 && length >= 2)) {
            code = ib8Var.getCode();
            if (code.length() == ib8Var.S) {
                ib8Var.h(null);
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
