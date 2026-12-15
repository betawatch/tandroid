// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nw3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ yw3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ pw3 d;

    public nw3(pw3 pw3Var, int i, yw3 yw3Var, boolean z) {
        this.d = pw3Var;
        this.a = i;
        this.b = yw3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        pw3 pw3Var = this.d;
        boolean z = pw3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                pw3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                yw3 yw3Var = this.b;
                yw3Var.setText(subSequence);
                yw3Var.setSelection(yw3Var.length());
                pw3Var.a = false;
            }
            pw3Var.b(editable);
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
        io ioVar = pw3Var.y;
        if (ioVar == null || i <= 0) {
            return;
        }
        ioVar.a();
        pw3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
