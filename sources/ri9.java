// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ri9 implements TextWatcher {
    public final /* synthetic */ vi9 a;

    public ri9(vi9 vi9Var) {
        this.a = vi9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        vi9 vi9Var = this.a;
        if (vi9Var.j2 || vi9Var.f2 == null) {
            return;
        }
        if (!vi9Var.r2 || editable.length() <= 0) {
            editable2 = editable;
        } else {
            editable2 = editable;
            ep9.o(editable2, 0, editable.length(), 1, true, vi9Var.y2);
        }
        if (vi9Var.o2 || vi9Var.k2 || vi9Var.l2) {
            vi9Var.f2.M(editable2);
            return;
        }
        vi9Var.j2 = true;
        boolean z = false;
        for (int length = editable2.length() - 1; length >= 0; length--) {
            if (editable2.charAt(length) == '\n') {
                editable2.delete(length, length + 1);
                z = true;
            }
        }
        vi9Var.j2 = false;
        ui9 ui9Var = vi9Var.f2;
        if (z) {
            ui9Var.P(vi9Var);
        } else {
            ui9Var.M(editable2);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ui9 ui9Var;
        vi9 vi9Var = this.a;
        if (vi9Var.j2 || (ui9Var = vi9Var.f2) == null) {
            return;
        }
        ui9Var.m(i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        vi9 vi9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            vi9Var.z2 = SystemClock.uptimeMillis();
        }
        vi9Var.w2 = true;
        vi9Var.N();
        vi9Var.setLongClickable(vi9Var.length() == 0);
    }
}
