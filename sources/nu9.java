// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class nu9 implements yo9 {
    public final /* synthetic */ wu9 a;
    public final /* synthetic */ tu9 b;

    public nu9(tu9 tu9Var, wu9 wu9Var) {
        this.b = tu9Var;
        this.a = wu9Var;
    }

    @Override // yo9
    public final void I(final zo9 zo9Var, final int i, final int i2) {
        sq9 sq9Var;
        final hwb textSelectionHelper;
        final int l;
        tu9 tu9Var = this.b;
        if (tu9Var.H || i == i2 || (sq9Var = tu9Var.F) == null || (textSelectionHelper = sq9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (!(textSelectionHelper.w() && textSelectionHelper.W == tu9Var) && (l = tu9Var.l(this.a.b)) >= 0) {
            tu9Var.post(new Runnable() { // from class: mu9
                @Override // java.lang.Runnable
                public final void run() {
                    tu9 tu9Var2 = nu9.this.b;
                    zo9 zo9Var2 = zo9Var;
                    int length = zo9Var2.length();
                    int i3 = i2;
                    if (length < i3 || zo9Var2.getSelectionStart() == zo9Var2.getSelectionEnd() || !textSelectionHelper.i0(tu9Var2, l, i, i3)) {
                        return;
                    }
                    tu9Var2.H = true;
                    zo9Var2.setSelection(i3);
                    tu9Var2.H = false;
                }
            });
        }
    }

    @Override // yo9
    public final boolean O1(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override // yo9
    public final boolean U(zo9 zo9Var) {
        return false;
    }

    @Override // yo9
    public final void U0(CharSequence charSequence) {
        sq9 sq9Var = this.b.F;
        if (sq9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        sq9Var.a.B4(charSequence.toString());
    }

    @Override // yo9
    public final void d(zo9 zo9Var) {
        sq9 sq9Var = this.b.F;
        if (sq9Var != null) {
            kr9 kr9Var = sq9Var.a;
            kr9Var.p4(zo9Var);
            kr9Var.q3.r(zo9Var, true);
        }
    }

    @Override // yo9
    public final boolean l() {
        tu9 tu9Var = this.b;
        sq9 sq9Var = tu9Var.F;
        if (sq9Var == null || tu9Var.a == null) {
            return false;
        }
        return sq9Var.a.c5();
    }

    @Override // yo9
    public final void l1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            gtb.d(pagetablecell, editable);
        }
        tu9 tu9Var = this.b;
        tu9Var.w.requestLayout();
        sq9 sq9Var = tu9Var.F;
        if (sq9Var == null || tu9Var.a == null) {
            return;
        }
        sq9Var.a();
    }

    @Override // yo9
    public final boolean s0(zo9 zo9Var) {
        return false;
    }

    @Override // yo9
    public final void z(int i, int i2) {
        yp9 yp9Var;
        tu9 tu9Var = this.b;
        sq9 sq9Var = tu9Var.F;
        if (sq9Var == null || tu9Var.a == null || (yp9Var = sq9Var.a.S3) == null) {
            return;
        }
        yp9Var.f(i, i2);
    }

    @Override // yo9
    public final void v0() {
    }

    @Override // yo9
    public final void F1(zo9 zo9Var) {
    }
}
