// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class jl9 implements TextWatcher {
    public final /* synthetic */ nl9 a;

    public jl9(nl9 nl9Var) {
        this.a = nl9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        nl9 nl9Var = this.a;
        if (nl9Var.j2 || nl9Var.f2 == null) {
            return;
        }
        if (!nl9Var.r2 || editable.length() <= 0) {
            editable2 = editable;
        } else {
            editable2 = editable;
            wr9.o(editable2, 0, editable.length(), 1, true, nl9Var.y2);
        }
        if (nl9Var.o2 || nl9Var.k2 || nl9Var.l2) {
            nl9Var.f2.O(editable2);
            return;
        }
        nl9Var.j2 = true;
        boolean z = false;
        for (int length = editable2.length() - 1; length >= 0; length--) {
            if (editable2.charAt(length) == '\n') {
                editable2.delete(length, length + 1);
                z = true;
            }
        }
        nl9Var.j2 = false;
        ml9 ml9Var = nl9Var.f2;
        if (z) {
            ml9Var.P(nl9Var);
        } else {
            ml9Var.O(editable2);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ml9 ml9Var;
        nl9 nl9Var = this.a;
        if (nl9Var.j2 || (ml9Var = nl9Var.f2) == null) {
            return;
        }
        ml9Var.p(i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        nl9 nl9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            nl9Var.z2 = SystemClock.uptimeMillis();
        }
        nl9Var.w2 = true;
        nl9Var.O();
        nl9Var.setLongClickable(nl9Var.length() == 0);
    }
}
