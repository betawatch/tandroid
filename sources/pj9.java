// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class pj9 implements TextWatcher {
    public final /* synthetic */ tj9 a;

    public pj9(tj9 tj9Var) {
        this.a = tj9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        tj9 tj9Var = this.a;
        if (tj9Var.j2 || tj9Var.f2 == null) {
            return;
        }
        if (!tj9Var.r2 || editable.length() <= 0) {
            editable2 = editable;
        } else {
            editable2 = editable;
            cq9.o(editable2, 0, editable.length(), 1, true, tj9Var.y2);
        }
        if (tj9Var.o2 || tj9Var.k2 || tj9Var.l2) {
            tj9Var.f2.M(editable2);
            return;
        }
        tj9Var.j2 = true;
        boolean z = false;
        for (int length = editable2.length() - 1; length >= 0; length--) {
            if (editable2.charAt(length) == '\n') {
                editable2.delete(length, length + 1);
                z = true;
            }
        }
        tj9Var.j2 = false;
        sj9 sj9Var = tj9Var.f2;
        if (z) {
            sj9Var.Q(tj9Var);
        } else {
            sj9Var.M(editable2);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        sj9 sj9Var;
        tj9 tj9Var = this.a;
        if (tj9Var.j2 || (sj9Var = tj9Var.f2) == null) {
            return;
        }
        sj9Var.m(i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        tj9 tj9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            tj9Var.z2 = SystemClock.uptimeMillis();
        }
        tj9Var.w2 = true;
        tj9Var.N();
        tj9Var.setLongClickable(tj9Var.length() == 0);
    }
}
