// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c58 implements TextWatcher {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ zr7 e;

    /* JADX WARN: Multi-variable type inference failed */
    public c58(mab mabVar, int[] iArr, TextView textView, EditTextBoldCursor editTextBoldCursor) {
        this.e = mabVar;
        this.c = iArr;
        this.d = textView;
        this.b = editTextBoldCursor;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                a68 a68Var = (a68) this.e;
                String str = (String) this.c;
                boolean z = ((HashMap) this.d) == a68Var.u1;
                EditTextBoldCursor editTextBoldCursor = this.b;
                a68Var.P0(editTextBoldCursor, str, editable, z);
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                EditTextBoldCursor editTextBoldCursor2 = a68Var.Z[intValue];
                if (intValue == 6) {
                    a68Var.R0(true);
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                break;
            default:
                if (((int[]) this.c)[0] == 2) {
                    ((mab) this.e).z0((TextView) this.d, this.b.getText().toString(), false);
                    break;
                }
                break;
        }
    }

    public c58(a68 a68Var, EditTextBoldCursor editTextBoldCursor, String str, HashMap hashMap) {
        this.e = a68Var;
        this.b = editTextBoldCursor;
        this.c = str;
        this.d = hashMap;
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
