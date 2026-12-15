// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class qu9 implements ap9 {
    public final /* synthetic */ zu9 a;
    public final /* synthetic */ wu9 b;

    public qu9(wu9 wu9Var, zu9 zu9Var) {
        this.b = wu9Var;
        this.a = zu9Var;
    }

    @Override // ap9
    public final void I(final bp9 bp9Var, final int i, final int i2) {
        uq9 uq9Var;
        final jwb textSelectionHelper;
        final int l;
        wu9 wu9Var = this.b;
        if (wu9Var.H || i == i2 || (uq9Var = wu9Var.F) == null || (textSelectionHelper = uq9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (!(textSelectionHelper.w() && textSelectionHelper.W == wu9Var) && (l = wu9Var.l(this.a.b)) >= 0) {
            wu9Var.post(new Runnable() { // from class: pu9
                @Override // java.lang.Runnable
                public final void run() {
                    wu9 wu9Var2 = qu9.this.b;
                    bp9 bp9Var2 = bp9Var;
                    int length = bp9Var2.length();
                    int i3 = i2;
                    if (length < i3 || bp9Var2.getSelectionStart() == bp9Var2.getSelectionEnd() || !textSelectionHelper.i0(wu9Var2, l, i, i3)) {
                        return;
                    }
                    wu9Var2.H = true;
                    bp9Var2.setSelection(i3);
                    wu9Var2.H = false;
                }
            });
        }
    }

    @Override // ap9
    public final boolean O1(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override // ap9
    public final boolean U(bp9 bp9Var) {
        return false;
    }

    @Override // ap9
    public final void U0(CharSequence charSequence) {
        uq9 uq9Var = this.b.F;
        if (uq9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        uq9Var.a.B4(charSequence.toString());
    }

    @Override // ap9
    public final void d(bp9 bp9Var) {
        uq9 uq9Var = this.b.F;
        if (uq9Var != null) {
            mr9 mr9Var = uq9Var.a;
            mr9Var.p4(bp9Var);
            mr9Var.q3.r(bp9Var, true);
        }
    }

    @Override // ap9
    public final boolean l() {
        wu9 wu9Var = this.b;
        uq9 uq9Var = wu9Var.F;
        if (uq9Var == null || wu9Var.a == null) {
            return false;
        }
        return uq9Var.a.c5();
    }

    @Override // ap9
    public final void l1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            jtb.d(pagetablecell, editable);
        }
        wu9 wu9Var = this.b;
        wu9Var.w.requestLayout();
        uq9 uq9Var = wu9Var.F;
        if (uq9Var == null || wu9Var.a == null) {
            return;
        }
        uq9Var.a();
    }

    @Override // ap9
    public final boolean s0(bp9 bp9Var) {
        return false;
    }

    @Override // ap9
    public final void z(int i, int i2) {
        aq9 aq9Var;
        wu9 wu9Var = this.b;
        uq9 uq9Var = wu9Var.F;
        if (uq9Var == null || wu9Var.a == null || (aq9Var = uq9Var.a.S3) == null) {
            return;
        }
        aq9Var.f(i, i2);
    }

    @Override // ap9
    public final void v0() {
    }

    @Override // ap9
    public final void F1(bp9 bp9Var) {
    }
}
