// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class un9 implements TextWatcher {
    public final /* synthetic */ yn9 a;

    public un9(yn9 yn9Var) {
        this.a = yn9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        yn9 yn9Var = this.a;
        if (yn9Var.j2 || yn9Var.f2 == null) {
            return;
        }
        if (!yn9Var.r2 || editable.length() <= 0) {
            editable2 = editable;
        } else {
            editable2 = editable;
            hu9.o(editable2, 0, editable.length(), 1, true, yn9Var.y2);
        }
        if (yn9Var.o2 || yn9Var.k2 || yn9Var.l2) {
            yn9Var.f2.Q(editable2);
            return;
        }
        yn9Var.j2 = true;
        boolean z = false;
        for (int length = editable2.length() - 1; length >= 0; length--) {
            if (editable2.charAt(length) == '\n') {
                editable2.delete(length, length + 1);
                z = true;
            }
        }
        yn9Var.j2 = false;
        xn9 xn9Var = yn9Var.f2;
        if (z) {
            xn9Var.T(yn9Var);
        } else {
            xn9Var.Q(editable2);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        xn9 xn9Var;
        yn9 yn9Var = this.a;
        if (yn9Var.j2 || (xn9Var = yn9Var.f2) == null) {
            return;
        }
        xn9Var.k(i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        yn9 yn9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            yn9Var.z2 = SystemClock.uptimeMillis();
        }
        yn9Var.w2 = true;
        yn9Var.O();
        yn9Var.setLongClickable(yn9Var.length() == 0);
    }
}
