// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class et9 implements on9 {
    public final /* synthetic */ nt9 a;
    public final /* synthetic */ kt9 b;

    public et9(kt9 kt9Var, nt9 nt9Var) {
        this.b = kt9Var;
        this.a = nt9Var;
    }

    @Override // on9
    public final void G(CharSequence charSequence) {
        jp9 jp9Var = this.b.F;
        if (jp9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        jp9Var.a.B4(charSequence.toString());
    }

    @Override // on9
    public final void I(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            krb.d(pagetablecell, editable);
        }
        kt9 kt9Var = this.b;
        kt9Var.w.requestLayout();
        jp9 jp9Var = kt9Var.F;
        if (jp9Var == null || kt9Var.a == null) {
            return;
        }
        jp9Var.a();
    }

    @Override // on9
    public final boolean O(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override // on9
    public final void d(pn9 pn9Var) {
        jp9 jp9Var = this.b.F;
        if (jp9Var != null) {
            cq9 cq9Var = jp9Var.a;
            cq9Var.p4(pn9Var);
            cq9Var.q3.j(pn9Var, true);
        }
    }

    @Override // on9
    public final boolean h() {
        kt9 kt9Var = this.b;
        jp9 jp9Var = kt9Var.F;
        if (jp9Var == null || kt9Var.a == null) {
            return false;
        }
        return jp9Var.a.c5();
    }

    @Override // on9
    public final void k(int i, int i2) {
        oo9 oo9Var;
        kt9 kt9Var = this.b;
        jp9 jp9Var = kt9Var.F;
        if (jp9Var == null || kt9Var.a == null || (oo9Var = jp9Var.a.S3) == null) {
            return;
        }
        oo9Var.f(i, i2);
    }

    @Override // on9
    public final void n(final pn9 pn9Var, final int i, final int i2) {
        jp9 jp9Var;
        final lub textSelectionHelper;
        final int l;
        kt9 kt9Var = this.b;
        if (kt9Var.H || i == i2 || (jp9Var = kt9Var.F) == null || (textSelectionHelper = jp9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (!(textSelectionHelper.w() && textSelectionHelper.W == kt9Var) && (l = kt9Var.l(this.a.b)) >= 0) {
            kt9Var.post(new Runnable() { // from class: dt9
                @Override // java.lang.Runnable
                public final void run() {
                    kt9 kt9Var2 = et9.this.b;
                    pn9 pn9Var2 = pn9Var;
                    int length = pn9Var2.length();
                    int i3 = i2;
                    if (length < i3 || pn9Var2.getSelectionStart() == pn9Var2.getSelectionEnd() || !textSelectionHelper.i0(kt9Var2, l, i, i3)) {
                        return;
                    }
                    kt9Var2.H = true;
                    pn9Var2.setSelection(i3);
                    kt9Var2.H = false;
                }
            });
        }
    }

    @Override // on9
    public final boolean x(pn9 pn9Var) {
        return false;
    }

    @Override // on9
    public final boolean z(pn9 pn9Var) {
        return false;
    }

    @Override // on9
    public final void A() {
    }

    @Override // on9
    public final void M(pn9 pn9Var) {
    }
}
