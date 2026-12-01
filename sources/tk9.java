// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class tk9 implements TextWatcher {
    public final /* synthetic */ xk9 a;

    public tk9(xk9 xk9Var) {
        this.a = xk9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        xk9 xk9Var = this.a;
        if (xk9Var.j2 || xk9Var.f2 == null) {
            return;
        }
        if (!xk9Var.r2 || editable.length() <= 0) {
            editable2 = editable;
        } else {
            editable2 = editable;
            gr9.o(editable2, 0, editable.length(), 1, true, xk9Var.y2);
        }
        if (xk9Var.o2 || xk9Var.k2 || xk9Var.l2) {
            xk9Var.f2.T(editable2);
            return;
        }
        xk9Var.j2 = true;
        boolean z = false;
        for (int length = editable2.length() - 1; length >= 0; length--) {
            if (editable2.charAt(length) == '\n') {
                editable2.delete(length, length + 1);
                z = true;
            }
        }
        xk9Var.j2 = false;
        wk9 wk9Var = xk9Var.f2;
        if (z) {
            wk9Var.W(xk9Var);
        } else {
            wk9Var.T(editable2);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        wk9 wk9Var;
        xk9 xk9Var = this.a;
        if (xk9Var.j2 || (wk9Var = xk9Var.f2) == null) {
            return;
        }
        wk9Var.m(i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        xk9 xk9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            xk9Var.z2 = SystemClock.uptimeMillis();
        }
        xk9Var.w2 = true;
        xk9Var.N();
        xk9Var.setLongClickable(xk9Var.length() == 0);
    }
}
