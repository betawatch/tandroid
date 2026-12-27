// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tf8 implements TextWatcher {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ m28 e;

    /* JADX WARN: Multi-variable type inference failed */
    public tf8(cnb cnbVar, int[] iArr, TextView textView, EditTextBoldCursor editTextBoldCursor) {
        this.e = cnbVar;
        this.c = iArr;
        this.d = textView;
        this.b = editTextBoldCursor;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                rg8 rg8Var = (rg8) this.e;
                String str = (String) this.c;
                boolean z = ((HashMap) this.d) == rg8Var.x1;
                EditTextBoldCursor editTextBoldCursor = this.b;
                rg8Var.X0(editTextBoldCursor, str, editable, z);
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                EditTextBoldCursor editTextBoldCursor2 = rg8Var.c0[intValue];
                if (intValue == 6) {
                    rg8Var.Z0(true);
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
                    ((cnb) this.e).A0((TextView) this.d, this.b.getText().toString(), false);
                    break;
                }
                break;
        }
    }

    public tf8(rg8 rg8Var, EditTextBoldCursor editTextBoldCursor, String str, HashMap hashMap) {
        this.e = rg8Var;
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
