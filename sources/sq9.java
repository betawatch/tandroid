// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class sq9 implements TextWatcher {
    public final /* synthetic */ wq9 a;

    public sq9(wq9 wq9Var) {
        this.a = wq9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        wq9 wq9Var = this.a;
        if (wq9Var.j2 || wq9Var.f2 == null) {
            return;
        }
        if (!wq9Var.r2 || editable.length() <= 0) {
            editable2 = editable;
        } else {
            editable2 = editable;
            fx9.o(editable2, 0, editable.length(), 1, true, wq9Var.y2);
        }
        if (wq9Var.o2 || wq9Var.k2 || wq9Var.l2) {
            wq9Var.f2.H1(editable2);
            return;
        }
        wq9Var.j2 = true;
        boolean z = false;
        for (int length = editable2.length() - 1; length >= 0; length--) {
            if (editable2.charAt(length) == '\n') {
                editable2.delete(length, length + 1);
                z = true;
            }
        }
        wq9Var.j2 = false;
        vq9 vq9Var = wq9Var.f2;
        if (z) {
            vq9Var.T1(wq9Var);
        } else {
            vq9Var.H1(editable2);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        vq9 vq9Var;
        wq9 wq9Var = this.a;
        if (wq9Var.j2 || (vq9Var = wq9Var.f2) == null) {
            return;
        }
        vq9Var.y(i2, i3);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        wq9 wq9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            wq9Var.z2 = SystemClock.uptimeMillis();
        }
        wq9Var.w2 = true;
        wq9Var.O();
        wq9Var.setLongClickable(wq9Var.length() == 0);
    }
}
