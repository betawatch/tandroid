// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fw9 implements TextWatcher {
    public final /* synthetic */ jw9 a;

    public fw9(jw9 jw9Var) {
        this.a = jw9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        jw9 jw9Var = this.a;
        if (jw9Var.m2 || jw9Var.i2 == null) {
            return;
        }
        if (!jw9Var.u2 || editable.length() <= 0) {
            editable2 = editable;
        } else {
            editable2 = editable;
            s2a.o(editable2, 0, editable.length(), 1, true, jw9Var.B2);
        }
        if (jw9Var.r2 || jw9Var.n2 || jw9Var.o2) {
            jw9Var.i2.y1(editable2);
            return;
        }
        jw9Var.m2 = true;
        boolean z = false;
        for (int length = editable2.length() - 1; length >= 0; length--) {
            if (editable2.charAt(length) == '\n') {
                editable2.delete(length, length + 1);
                z = true;
            }
        }
        jw9Var.m2 = false;
        iw9 iw9Var = jw9Var.i2;
        if (z) {
            iw9Var.H1(jw9Var);
        } else {
            iw9Var.y1(editable2);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        iw9 iw9Var;
        jw9 jw9Var = this.a;
        if (jw9Var.m2 || (iw9Var = jw9Var.i2) == null) {
            return;
        }
        iw9Var.v(i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        jw9 jw9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            jw9Var.C2 = SystemClock.uptimeMillis();
        }
        jw9Var.z2 = true;
        jw9Var.O();
        jw9Var.setLongClickable(jw9Var.length() == 0);
    }
}
