// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m48 implements TextWatcher {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ jr7 e;

    /* JADX WARN: Multi-variable type inference failed */
    public m48(t9b t9bVar, int[] iArr, TextView textView, EditTextBoldCursor editTextBoldCursor) {
        this.e = t9bVar;
        this.c = iArr;
        this.d = textView;
        this.b = editTextBoldCursor;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                j58 j58Var = (j58) this.e;
                String str = (String) this.c;
                boolean z = ((HashMap) this.d) == j58Var.u1;
                EditTextBoldCursor editTextBoldCursor = this.b;
                j58Var.O0(editTextBoldCursor, str, editable, z);
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                EditTextBoldCursor editTextBoldCursor2 = j58Var.Z[intValue];
                if (intValue == 6) {
                    j58Var.Q0(true);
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
                    ((t9b) this.e).z0((TextView) this.d, this.b.getText().toString(), false);
                    break;
                }
                break;
        }
    }

    public m48(j58 j58Var, EditTextBoldCursor editTextBoldCursor, String str, HashMap hashMap) {
        this.e = j58Var;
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
