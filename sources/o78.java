// default package

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import java.io.Serializable;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o78 implements TextWatcher {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ EditTextBoldCursor b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ nu7 e;

    /* JADX WARN: Multi-variable type inference failed */
    public o78(adb adbVar, int[] iArr, TextView textView, EditTextBoldCursor editTextBoldCursor) {
        this.e = adbVar;
        this.c = iArr;
        this.d = textView;
        this.b = editTextBoldCursor;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                m88 m88Var = (m88) this.e;
                String str = (String) this.c;
                boolean z = ((HashMap) this.d) == m88Var.u1;
                EditTextBoldCursor editTextBoldCursor = this.b;
                m88Var.Q0(editTextBoldCursor, str, editable, z);
                int intValue = ((Integer) editTextBoldCursor.getTag()).intValue();
                EditTextBoldCursor editTextBoldCursor2 = m88Var.Z[intValue];
                if (intValue == 6) {
                    m88Var.S0(true);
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
                    ((adb) this.e).z0((TextView) this.d, this.b.getText().toString(), false);
                    break;
                }
                break;
        }
    }

    public o78(m88 m88Var, EditTextBoldCursor editTextBoldCursor, String str, HashMap hashMap) {
        this.e = m88Var;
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
