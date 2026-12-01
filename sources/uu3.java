// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class uu3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ fv3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wu3 d;

    public uu3(wu3 wu3Var, int i, fv3 fv3Var, boolean z) {
        this.d = wu3Var;
        this.a = i;
        this.b = fv3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        wu3 wu3Var = this.d;
        boolean z = wu3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                wu3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                fv3 fv3Var = this.b;
                fv3Var.setText(subSequence);
                fv3Var.setSelection(fv3Var.length());
                wu3Var.a = false;
            }
            wu3Var.b(editable);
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
        gn gnVar = wu3Var.y;
        if (gnVar == null || i <= 0) {
            return;
        }
        gnVar.a();
        wu3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
