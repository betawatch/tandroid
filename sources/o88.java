// default package

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class o88 implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ String c;
    public final /* synthetic */ o98 d;

    public /* synthetic */ o88(o98 o98Var, EditTextBoldCursor editTextBoldCursor, String str, byte b) {
        this.a = b;
        this.d = o98Var;
        this.b = editTextBoldCursor;
        this.c = str;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        byte b = this.a;
        String str = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        o98 o98Var = this.d;
        switch (b) {
            case 0:
                o98Var.Q0(editTextBoldCursor, str, editable, false);
                break;
            case 1:
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                int i = 0;
                while (true) {
                    if (i < editable.length()) {
                        char charAt = editable.charAt(i);
                        if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && !((charAt >= 'A' && charAt <= 'Z') || charAt == ' ' || charAt == '\'' || charAt == ',' || charAt == '.' || charAt == '&' || charAt == '-' || charAt == '/'))) {
                            z = true;
                        } else {
                            i++;
                        }
                    } else {
                        z = false;
                    }
                }
                if (z && !o98Var.v0) {
                    editTextBoldCursor.setErrorText(fi6.M0(2131747091, null));
                    break;
                } else {
                    o98Var.u0[intValue] = z;
                    o98Var.Q0(editTextBoldCursor, str, editable, false);
                    break;
                }
                break;
            default:
                o98Var.Q0(editTextBoldCursor, str, editable, false);
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }
}
