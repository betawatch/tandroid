// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b04 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ n04 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ d04 d;

    public b04(d04 d04Var, int i, n04 n04Var, boolean z) {
        this.d = d04Var;
        this.a = i;
        this.b = n04Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        d04 d04Var = this.d;
        boolean z = d04Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                d04Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                n04 n04Var = this.b;
                n04Var.setText(subSequence);
                n04Var.setSelection(n04Var.length());
                d04Var.a = false;
            }
            d04Var.b(editable);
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
        hp hpVar = d04Var.y;
        if (hpVar == null || i <= 0) {
            return;
        }
        hpVar.a();
        d04Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
