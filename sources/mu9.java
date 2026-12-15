// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class mu9 implements xo9 {
    public final /* synthetic */ vu9 a;
    public final /* synthetic */ su9 b;

    public mu9(su9 su9Var, vu9 vu9Var) {
        this.b = su9Var;
        this.a = vu9Var;
    }

    @Override // xo9
    public final void I(final yo9 yo9Var, final int i, final int i2) {
        rq9 rq9Var;
        final fwb textSelectionHelper;
        final int l;
        su9 su9Var = this.b;
        if (su9Var.H || i == i2 || (rq9Var = su9Var.F) == null || (textSelectionHelper = rq9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (!(textSelectionHelper.w() && textSelectionHelper.W == su9Var) && (l = su9Var.l(this.a.b)) >= 0) {
            su9Var.post(new Runnable() { // from class: lu9
                @Override // java.lang.Runnable
                public final void run() {
                    su9 su9Var2 = mu9.this.b;
                    yo9 yo9Var2 = yo9Var;
                    int length = yo9Var2.length();
                    int i3 = i2;
                    if (length < i3 || yo9Var2.getSelectionStart() == yo9Var2.getSelectionEnd() || !textSelectionHelper.i0(su9Var2, l, i, i3)) {
                        return;
                    }
                    su9Var2.H = true;
                    yo9Var2.setSelection(i3);
                    su9Var2.H = false;
                }
            });
        }
    }

    @Override // xo9
    public final boolean O1(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override // xo9
    public final boolean U(yo9 yo9Var) {
        return false;
    }

    @Override // xo9
    public final void U0(CharSequence charSequence) {
        rq9 rq9Var = this.b.F;
        if (rq9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        rq9Var.a.B4(charSequence.toString());
    }

    @Override // xo9
    public final void d(yo9 yo9Var) {
        rq9 rq9Var = this.b.F;
        if (rq9Var != null) {
            jr9 jr9Var = rq9Var.a;
            jr9Var.p4(yo9Var);
            jr9Var.q3.r(yo9Var, true);
        }
    }

    @Override // xo9
    public final boolean l() {
        su9 su9Var = this.b;
        rq9 rq9Var = su9Var.F;
        if (rq9Var == null || su9Var.a == null) {
            return false;
        }
        return rq9Var.a.c5();
    }

    @Override // xo9
    public final void l1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            dtb.d(pagetablecell, editable);
        }
        su9 su9Var = this.b;
        su9Var.w.requestLayout();
        rq9 rq9Var = su9Var.F;
        if (rq9Var == null || su9Var.a == null) {
            return;
        }
        rq9Var.a();
    }

    @Override // xo9
    public final boolean s0(yo9 yo9Var) {
        return false;
    }

    @Override // xo9
    public final void z(int i, int i2) {
        xp9 xp9Var;
        su9 su9Var = this.b;
        rq9 rq9Var = su9Var.F;
        if (rq9Var == null || su9Var.a == null || (xp9Var = rq9Var.a.S3) == null) {
            return;
        }
        xp9Var.f(i, i2);
    }

    @Override // xo9
    public final void v0() {
    }

    @Override // xo9
    public final void F1(yo9 yo9Var) {
    }
}
