// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cx3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ ox3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ex3 d;

    public cx3(ex3 ex3Var, int i, ox3 ox3Var, boolean z) {
        this.d = ex3Var;
        this.a = i;
        this.b = ox3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ex3 ex3Var = this.d;
        boolean z = ex3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                ex3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                ox3 ox3Var = this.b;
                ox3Var.setText(subSequence);
                ox3Var.setSelection(ox3Var.length());
                ex3Var.a = false;
            }
            ex3Var.b(editable);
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
        uo uoVar = ex3Var.y;
        if (uoVar == null || i <= 0) {
            return;
        }
        uoVar.a();
        ex3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
