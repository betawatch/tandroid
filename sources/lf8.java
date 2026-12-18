// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lf8 implements TextWatcher {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ r18 e;

    /* JADX WARN: Multi-variable type inference failed */
    public lf8(lmb lmbVar, int[] iArr, TextView textView, EditTextBoldCursor editTextBoldCursor) {
        this.e = lmbVar;
        this.c = iArr;
        this.d = textView;
        this.b = editTextBoldCursor;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                lg8 lg8Var = (lg8) this.e;
                String str = (String) this.c;
                boolean z = ((HashMap) this.d) == lg8Var.x1;
                EditTextBoldCursor editTextBoldCursor = this.b;
                lg8Var.X0(editTextBoldCursor, str, editable, z);
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                EditTextBoldCursor editTextBoldCursor2 = lg8Var.c0[intValue];
                if (intValue == 6) {
                    lg8Var.Z0(true);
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
                    ((lmb) this.e).y0((TextView) this.d, this.b.getText().toString(), false);
                    break;
                }
                break;
        }
    }

    public lf8(lg8 lg8Var, EditTextBoldCursor editTextBoldCursor, String str, HashMap hashMap) {
        this.e = lg8Var;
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
