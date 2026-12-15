// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mw3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ xw3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ow3 d;

    public mw3(ow3 ow3Var, int i, xw3 xw3Var, boolean z) {
        this.d = ow3Var;
        this.a = i;
        this.b = xw3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ow3 ow3Var = this.d;
        boolean z = ow3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                ow3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                xw3 xw3Var = this.b;
                xw3Var.setText(subSequence);
                xw3Var.setSelection(xw3Var.length());
                ow3Var.a = false;
            }
            ow3Var.b(editable);
        }
        if (this.c) {
            while (true) {
                int indexOf = editable.toString().indexOf("\n");
                if (indexOf < 0) {
                    break;
                } else {
                    editable.delete(indexOf, indexOf + 1);
                }
            }
        }
        io ioVar = ow3Var.y;
        if (ioVar == null || i <= 0) {
            return;
        }
        ioVar.a();
        ow3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
