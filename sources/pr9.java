// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class pr9 implements ll9 {
    public final /* synthetic */ tr9 a;

    public pr9(tr9 tr9Var) {
        this.a = tr9Var;
    }

    @Override // ll9
    public final boolean F(ml9 ml9Var) {
        ml9 ml9Var2 = this.a.f;
        ml9Var2.P();
        ml9Var2.setSelection(ml9Var2.length());
        return true;
    }

    @Override // ll9
    public final void M(CharSequence charSequence) {
        qr9 qr9Var = this.a.E;
        if (qr9Var != null) {
            hn9 hn9Var = (hn9) qr9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            hn9Var.a.B4(charSequence.toString());
        }
    }

    @Override // ll9
    public final void O(Editable editable) {
        tr9 tr9Var = this.a;
        if (tr9Var.y != null) {
            tr9Var.v();
            qr9 qr9Var = tr9Var.E;
            if (qr9Var != null) {
                xn9 xn9Var = ((hn9) qr9Var).a;
                km9 km9Var = xn9Var.R3;
                if (km9Var != null) {
                    km9Var.g();
                }
                xn9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = tr9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                tr9Var.invalidate();
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                tr9Var.invalidate();
                int measuredWidth = tr9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (tr9Var.e(measuredWidth, tr9Var.getPaddingBottom() + tr9Var.h.getMeasuredHeight() + tr9Var.b.getMeasuredHeight() + tr9Var.getPaddingTop()) == tr9Var.P) {
                        return;
                    }
                }
                tr9Var.requestLayout();
            }
        }
    }

    @Override // ll9
    public final void P(ml9 ml9Var) {
        jl0 jl0Var;
        tr9 tr9Var = this.a;
        qr9 qr9Var = tr9Var.E;
        if (qr9Var == null || (jl0Var = tr9Var.y) == null) {
            return;
        }
        ((hn9) qr9Var).a.a4(jl0Var);
    }

    @Override // ll9
    public final boolean S(boolean z) {
        return false;
    }

    @Override // ll9
    public final void e(ml9 ml9Var) {
        qr9 qr9Var = this.a.E;
        if (qr9Var != null) {
            xn9 xn9Var = ((hn9) qr9Var).a;
            xn9Var.p4(ml9Var);
            xn9Var.p3.g(ml9Var, true);
        }
    }

    @Override // ll9
    public final boolean h() {
        tr9 tr9Var = this.a;
        qr9 qr9Var = tr9Var.E;
        if (qr9Var == null || tr9Var.y == null) {
            return false;
        }
        return ((hn9) qr9Var).a.c5();
    }

    @Override // ll9
    public final void p(int i, int i2) {
        km9 km9Var;
        tr9 tr9Var = this.a;
        qr9 qr9Var = tr9Var.E;
        if (qr9Var == null || tr9Var.y == null || (km9Var = ((hn9) qr9Var).a.R3) == null) {
            return;
        }
        km9Var.f(i, i2);
    }

    @Override // ll9
    public final void s(ml9 ml9Var, int i, int i2) {
        qr9 qr9Var;
        yrb textSelectionHelper;
        tr9 tr9Var = this.a;
        if (tr9Var.n || i == i2 || (qr9Var = tr9Var.E) == null || (textSelectionHelper = ((hn9) qr9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        ml9Var.post(new f01(this, ml9Var, i2, textSelectionHelper, i, (byte) 7));
    }

    @Override // ll9
    public final boolean z(ml9 ml9Var) {
        return false;
    }

    @Override // ll9
    public final void G() {
    }
}
