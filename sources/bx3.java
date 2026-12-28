// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bx3 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ nx3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ dx3 d;

    public bx3(dx3 dx3Var, int i, nx3 nx3Var, boolean z) {
        this.d = dx3Var;
        this.a = i;
        this.b = nx3Var;
        this.c = z;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        dx3 dx3Var = this.d;
        boolean z = dx3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                dx3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                nx3 nx3Var = this.b;
                nx3Var.setText(subSequence);
                nx3Var.setSelection(nx3Var.length());
                dx3Var.a = false;
            }
            dx3Var.b(editable);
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
        uo uoVar = dx3Var.y;
        if (uoVar == null || i <= 0) {
            return;
        }
        uoVar.a();
        dx3Var.c();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
