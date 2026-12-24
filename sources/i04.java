// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i04 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ t04 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ k04 d;

    public i04(k04 k04Var, int i, t04 t04Var, boolean z) {
        this.d = k04Var;
        this.a = i;
        this.b = t04Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        k04 k04Var = this.d;
        boolean z = k04Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                k04Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                t04 t04Var = this.b;
                t04Var.setText(subSequence);
                t04Var.setSelection(t04Var.length());
                k04Var.a = false;
            }
            k04Var.b(editable);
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
        jp jpVar = k04Var.y;
        if (jpVar == null || i <= 0) {
            return;
        }
        jpVar.a();
        k04Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
