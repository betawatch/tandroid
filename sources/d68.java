// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d68 implements TextWatcher {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ ss7 e;

    /* JADX WARN: Multi-variable type inference failed */
    public d68(l7b l7bVar, int[] iArr, TextView textView, EditTextBoldCursor editTextBoldCursor) {
        this.e = l7bVar;
        this.c = iArr;
        this.d = textView;
        this.b = editTextBoldCursor;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                x68 x68Var = (x68) this.e;
                String str = (String) this.c;
                boolean z = ((HashMap) this.d) == x68Var.x1;
                EditTextBoldCursor editTextBoldCursor = this.b;
                x68Var.X0(editTextBoldCursor, str, editable, z);
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                EditTextBoldCursor editTextBoldCursor2 = x68Var.c0[intValue];
                if (intValue == 6) {
                    x68Var.Z0(true);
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
                    ((l7b) this.e).z0((TextView) this.d, this.b.getText().toString(), false);
                    break;
                }
                break;
        }
    }

    public d68(x68 x68Var, EditTextBoldCursor editTextBoldCursor, String str, HashMap hashMap) {
        this.e = x68Var;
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
