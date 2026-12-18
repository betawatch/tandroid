// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class az3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ lz3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ cz3 d;

    public az3(cz3 cz3Var, int i, lz3 lz3Var, boolean z) {
        this.d = cz3Var;
        this.a = i;
        this.b = lz3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        cz3 cz3Var = this.d;
        boolean z = cz3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                cz3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                lz3 lz3Var = this.b;
                lz3Var.setText(subSequence);
                lz3Var.setSelection(lz3Var.length());
                cz3Var.a = false;
            }
            cz3Var.b(editable);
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
        jo joVar = cz3Var.y;
        if (joVar == null || i <= 0) {
            return;
        }
        joVar.a();
        cz3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
