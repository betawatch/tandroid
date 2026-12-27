// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c04 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ o04 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ e04 d;

    public c04(e04 e04Var, int i, o04 o04Var, boolean z) {
        this.d = e04Var;
        this.a = i;
        this.b = o04Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        e04 e04Var = this.d;
        boolean z = e04Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                e04Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                o04 o04Var = this.b;
                o04Var.setText(subSequence);
                o04Var.setSelection(o04Var.length());
                e04Var.a = false;
            }
            e04Var.b(editable);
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
        hp hpVar = e04Var.y;
        if (hpVar == null || i <= 0) {
            return;
        }
        hpVar.a();
        e04Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
