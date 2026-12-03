// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class il9 implements TextWatcher {
    public final /* synthetic */ ml9 a;

    public il9(ml9 ml9Var) {
        this.a = ml9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        ml9 ml9Var = this.a;
        if (ml9Var.j2 || ml9Var.f2 == null) {
            return;
        }
        if (!ml9Var.r2 || editable.length() <= 0) {
            editable2 = editable;
        } else {
            editable2 = editable;
            vr9.o(editable2, 0, editable.length(), 1, true, ml9Var.y2);
        }
        if (ml9Var.o2 || ml9Var.k2 || ml9Var.l2) {
            ml9Var.f2.O(editable2);
            return;
        }
        ml9Var.j2 = true;
        boolean z = false;
        for (int length = editable2.length() - 1; length >= 0; length--) {
            if (editable2.charAt(length) == '\n') {
                editable2.delete(length, length + 1);
                z = true;
            }
        }
        ml9Var.j2 = false;
        ll9 ll9Var = ml9Var.f2;
        if (z) {
            ll9Var.P(ml9Var);
        } else {
            ll9Var.O(editable2);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ll9 ll9Var;
        ml9 ml9Var = this.a;
        if (ml9Var.j2 || (ll9Var = ml9Var.f2) == null) {
            return;
        }
        ll9Var.p(i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ml9 ml9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            ml9Var.z2 = SystemClock.uptimeMillis();
        }
        ml9Var.w2 = true;
        ml9Var.O();
        ml9Var.setLongClickable(ml9Var.length() == 0);
    }
}
