// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class br9 implements ml9 {
    public final /* synthetic */ kr9 a;
    public final /* synthetic */ hr9 b;

    public br9(hr9 hr9Var, kr9 kr9Var) {
        this.b = hr9Var;
        this.a = kr9Var;
    }

    @Override // ml9
    public final boolean F(nl9 nl9Var) {
        return false;
    }

    @Override // ml9
    public final void M(CharSequence charSequence) {
        fn9 fn9Var = this.b.F;
        if (fn9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        fn9Var.a.B4(charSequence.toString());
    }

    @Override // ml9
    public final void O(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            xob.d(pagetablecell, editable);
        }
        hr9 hr9Var = this.b;
        hr9Var.w.requestLayout();
        fn9 fn9Var = hr9Var.F;
        if (fn9Var == null || hr9Var.a == null) {
            return;
        }
        fn9Var.a();
    }

    @Override // ml9
    public final boolean S(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override // ml9
    public final void e(nl9 nl9Var) {
        fn9 fn9Var = this.b.F;
        if (fn9Var != null) {
            xn9 xn9Var = fn9Var.a;
            xn9Var.p4(nl9Var);
            xn9Var.p3.g(nl9Var, true);
        }
    }

    @Override // ml9
    public final boolean h() {
        hr9 hr9Var = this.b;
        fn9 fn9Var = hr9Var.F;
        if (fn9Var == null || hr9Var.a == null) {
            return false;
        }
        return fn9Var.a.c5();
    }

    @Override // ml9
    public final void p(int i, int i2) {
        lm9 lm9Var;
        hr9 hr9Var = this.b;
        fn9 fn9Var = hr9Var.F;
        if (fn9Var == null || hr9Var.a == null || (lm9Var = fn9Var.a.R3) == null) {
            return;
        }
        lm9Var.f(i, i2);
    }

    @Override // ml9
    public final void s(final nl9 nl9Var, final int i, final int i2) {
        fn9 fn9Var;
        final zrb textSelectionHelper;
        final int l;
        hr9 hr9Var = this.b;
        if (hr9Var.H || i == i2 || (fn9Var = hr9Var.F) == null || (textSelectionHelper = fn9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (!(textSelectionHelper.w() && textSelectionHelper.W == hr9Var) && (l = hr9Var.l(this.a.b)) >= 0) {
            hr9Var.post(new Runnable() { // from class: ar9
                @Override // java.lang.Runnable
                public final void run() {
                    hr9 hr9Var2 = br9.this.b;
                    nl9 nl9Var2 = nl9Var;
                    int length = nl9Var2.length();
                    int i3 = i2;
                    if (length < i3 || nl9Var2.getSelectionStart() == nl9Var2.getSelectionEnd() || !textSelectionHelper.i0(hr9Var2, l, i, i3)) {
                        return;
                    }
                    hr9Var2.H = true;
                    nl9Var2.setSelection(i3);
                    hr9Var2.H = false;
                }
            });
        }
    }

    @Override // ml9
    public final boolean z(nl9 nl9Var) {
        return false;
    }

    @Override // ml9
    public final void G() {
    }

    @Override // ml9
    public final void P(nl9 nl9Var) {
    }
}
