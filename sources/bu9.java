// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class bu9 implements xn9 {
    public final /* synthetic */ fu9 a;

    public bu9(fu9 fu9Var) {
        this.a = fu9Var;
    }

    @Override // xn9
    public final boolean E(yn9 yn9Var) {
        yn9 yn9Var2 = this.a.f;
        yn9Var2.P();
        yn9Var2.setSelection(yn9Var2.length());
        return true;
    }

    @Override // xn9
    public final void L(CharSequence charSequence) {
        cu9 cu9Var = this.a.E;
        if (cu9Var != null) {
            tp9 tp9Var = (tp9) cu9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            tp9Var.a.B4(charSequence.toString());
        }
    }

    @Override // xn9
    public final void Q(Editable editable) {
        fu9 fu9Var = this.a;
        if (fu9Var.y != null) {
            fu9Var.v();
            cu9 cu9Var = fu9Var.E;
            if (cu9Var != null) {
                jq9 jq9Var = ((tp9) cu9Var).a;
                wo9 wo9Var = jq9Var.S3;
                if (wo9Var != null) {
                    wo9Var.g();
                }
                jq9Var.q3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = fu9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                fu9Var.invalidate();
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                fu9Var.invalidate();
                int measuredWidth = fu9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (fu9Var.e(measuredWidth, fu9Var.getPaddingBottom() + fu9Var.h.getMeasuredHeight() + fu9Var.b.getMeasuredHeight() + fu9Var.getPaddingTop()) == fu9Var.P) {
                        return;
                    }
                }
                fu9Var.requestLayout();
            }
        }
    }

    @Override // xn9
    public final void T(yn9 yn9Var) {
        vl0 vl0Var;
        fu9 fu9Var = this.a;
        cu9 cu9Var = fu9Var.E;
        if (cu9Var == null || (vl0Var = fu9Var.y) == null) {
            return;
        }
        ((tp9) cu9Var).a.a4(vl0Var);
    }

    @Override // xn9
    public final boolean V(boolean z) {
        return false;
    }

    @Override // xn9
    public final void d(yn9 yn9Var) {
        cu9 cu9Var = this.a.E;
        if (cu9Var != null) {
            jq9 jq9Var = ((tp9) cu9Var).a;
            jq9Var.p4(yn9Var);
            jq9Var.q3.m(yn9Var, true);
        }
    }

    @Override // xn9
    public final boolean h() {
        fu9 fu9Var = this.a;
        cu9 cu9Var = fu9Var.E;
        if (cu9Var == null || fu9Var.y == null) {
            return false;
        }
        return ((tp9) cu9Var).a.c5();
    }

    @Override // xn9
    public final void k(int i, int i2) {
        wo9 wo9Var;
        fu9 fu9Var = this.a;
        cu9 cu9Var = fu9Var.E;
        if (cu9Var == null || fu9Var.y == null || (wo9Var = ((tp9) cu9Var).a.S3) == null) {
            return;
        }
        wo9Var.f(i, i2);
    }

    @Override // xn9
    public final void t(yn9 yn9Var, int i, int i2) {
        cu9 cu9Var;
        pub textSelectionHelper;
        fu9 fu9Var = this.a;
        if (fu9Var.n || i == i2 || (cu9Var = fu9Var.E) == null || (textSelectionHelper = ((tp9) cu9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        yn9Var.post(new q01(this, yn9Var, i2, textSelectionHelper, i, (byte) 7));
    }

    @Override // xn9
    public final boolean y(yn9 yn9Var) {
        return false;
    }

    @Override // xn9
    public final void G() {
    }
}
