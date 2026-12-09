// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class lt9 implements xn9 {
    public final /* synthetic */ ut9 a;
    public final /* synthetic */ rt9 b;

    public lt9(rt9 rt9Var, ut9 ut9Var) {
        this.b = rt9Var;
        this.a = ut9Var;
    }

    @Override // xn9
    public final boolean E(yn9 yn9Var) {
        return false;
    }

    @Override // xn9
    public final void L(CharSequence charSequence) {
        rp9 rp9Var = this.b.F;
        if (rp9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        rp9Var.a.B4(charSequence.toString());
    }

    @Override // xn9
    public final void Q(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            orb.d(pagetablecell, editable);
        }
        rt9 rt9Var = this.b;
        rt9Var.w.requestLayout();
        rp9 rp9Var = rt9Var.F;
        if (rp9Var == null || rt9Var.a == null) {
            return;
        }
        rp9Var.a();
    }

    @Override // xn9
    public final boolean V(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override // xn9
    public final void d(yn9 yn9Var) {
        rp9 rp9Var = this.b.F;
        if (rp9Var != null) {
            jq9 jq9Var = rp9Var.a;
            jq9Var.p4(yn9Var);
            jq9Var.q3.m(yn9Var, true);
        }
    }

    @Override // xn9
    public final boolean h() {
        rt9 rt9Var = this.b;
        rp9 rp9Var = rt9Var.F;
        if (rp9Var == null || rt9Var.a == null) {
            return false;
        }
        return rp9Var.a.c5();
    }

    @Override // xn9
    public final void k(int i, int i2) {
        wo9 wo9Var;
        rt9 rt9Var = this.b;
        rp9 rp9Var = rt9Var.F;
        if (rp9Var == null || rt9Var.a == null || (wo9Var = rp9Var.a.S3) == null) {
            return;
        }
        wo9Var.f(i, i2);
    }

    @Override // xn9
    public final void t(final yn9 yn9Var, final int i, final int i2) {
        rp9 rp9Var;
        final pub textSelectionHelper;
        final int l;
        rt9 rt9Var = this.b;
        if (rt9Var.H || i == i2 || (rp9Var = rt9Var.F) == null || (textSelectionHelper = rp9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (!(textSelectionHelper.w() && textSelectionHelper.W == rt9Var) && (l = rt9Var.l(this.a.b)) >= 0) {
            rt9Var.post(new Runnable() { // from class: kt9
                @Override // java.lang.Runnable
                public final void run() {
                    rt9 rt9Var2 = lt9.this.b;
                    yn9 yn9Var2 = yn9Var;
                    int length = yn9Var2.length();
                    int i3 = i2;
                    if (length < i3 || yn9Var2.getSelectionStart() == yn9Var2.getSelectionEnd() || !textSelectionHelper.i0(rt9Var2, l, i, i3)) {
                        return;
                    }
                    rt9Var2.H = true;
                    yn9Var2.setSelection(i3);
                    rt9Var2.H = false;
                }
            });
        }
    }

    @Override // xn9
    public final boolean y(yn9 yn9Var) {
        return false;
    }

    @Override // xn9
    public final void G() {
    }

    @Override // xn9
    public final void T(yn9 yn9Var) {
    }
}
