// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class au3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ lu3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ cu3 d;

    public au3(cu3 cu3Var, int i, lu3 lu3Var, boolean z) {
        this.d = cu3Var;
        this.a = i;
        this.b = lu3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        cu3 cu3Var = this.d;
        boolean z = cu3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                cu3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                lu3 lu3Var = this.b;
                lu3Var.setText(subSequence);
                lu3Var.setSelection(lu3Var.length());
                cu3Var.a = false;
            }
            cu3Var.b(editable);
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
        hn hnVar = cu3Var.y;
        if (hnVar == null || i <= 0) {
            return;
        }
        hnVar.a();
        cu3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
