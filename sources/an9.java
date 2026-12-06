// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class an9 implements TextWatcher {
    public final /* synthetic */ en9 a;

    public an9(en9 en9Var) {
        this.a = en9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        en9 en9Var = this.a;
        if (en9Var.j2 || en9Var.f2 == null) {
            return;
        }
        if (!en9Var.r2 || editable.length() <= 0) {
            editable2 = editable;
        } else {
            editable2 = editable;
            mt9.o(editable2, 0, editable.length(), 1, true, en9Var.y2);
        }
        if (en9Var.o2 || en9Var.k2 || en9Var.l2) {
            en9Var.f2.M(editable2);
            return;
        }
        en9Var.j2 = true;
        boolean z = false;
        for (int length = editable2.length() - 1; length >= 0; length--) {
            if (editable2.charAt(length) == '\n') {
                editable2.delete(length, length + 1);
                z = true;
            }
        }
        en9Var.j2 = false;
        dn9 dn9Var = en9Var.f2;
        if (z) {
            dn9Var.P(en9Var);
        } else {
            dn9Var.M(editable2);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        dn9 dn9Var;
        en9 en9Var = this.a;
        if (en9Var.j2 || (dn9Var = en9Var.f2) == null) {
            return;
        }
        dn9Var.m(i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        en9 en9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            en9Var.z2 = SystemClock.uptimeMillis();
        }
        en9Var.w2 = true;
        en9Var.O();
        en9Var.setLongClickable(en9Var.length() == 0);
    }
}
