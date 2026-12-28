// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class du9 implements co9 {
    public final /* synthetic */ hu9 a;

    public du9(hu9 hu9Var) {
        this.a = hu9Var;
    }

    @Override // co9
    public final boolean C1(boolean z) {
        return false;
    }

    @Override // co9
    public final void D(do9 do9Var, int i, int i2) {
        eu9 eu9Var;
        che textSelectionHelper;
        hu9 hu9Var = this.a;
        if (hu9Var.n || i == i2 || (eu9Var = hu9Var.H) == null || (textSelectionHelper = ((wp9) eu9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        do9Var.post(new y01((Object) this, (Object) do9Var, i2, (Object) textSelectionHelper, i, (byte) 7));
    }

    @Override // co9
    public final void F0(CharSequence charSequence) {
        eu9 eu9Var = this.a.H;
        if (eu9Var != null) {
            wp9 wp9Var = (wp9) eu9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            wp9Var.a.D4(charSequence.toString());
        }
    }

    @Override // co9
    public final boolean M(do9 do9Var) {
        return false;
    }

    @Override // co9
    public final boolean S(do9 do9Var) {
        do9 do9Var2 = this.a.f;
        do9Var2.P();
        do9Var2.setSelection(do9Var2.length());
        return true;
    }

    @Override // co9
    public final void a(do9 do9Var) {
        eu9 eu9Var = this.a.H;
        if (eu9Var != null) {
            mq9 mq9Var = ((wp9) eu9Var).a;
            mq9Var.r4(do9Var);
            mq9Var.s3.L(do9Var, true);
        }
    }

    @Override // co9
    public final boolean h() {
        hu9 hu9Var = this.a;
        eu9 eu9Var = hu9Var.H;
        if (eu9Var == null || hu9Var.y == null) {
            return false;
        }
        return ((wp9) eu9Var).a.e5();
    }

    @Override // co9
    public final void h1(Editable editable) {
        hu9 hu9Var = this.a;
        if (hu9Var.y != null) {
            hu9Var.v();
            eu9 eu9Var = hu9Var.H;
            if (eu9Var != null) {
                mq9 mq9Var = ((wp9) eu9Var).a;
                bp9 bp9Var = mq9Var.U3;
                if (bp9Var != null) {
                    bp9Var.g();
                }
                mq9Var.s3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = hu9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                hu9Var.invalidate();
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                hu9Var.invalidate();
                int measuredWidth = hu9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (hu9Var.e(measuredWidth, hu9Var.getPaddingBottom() + hu9Var.h.getMeasuredHeight() + hu9Var.b.getMeasuredHeight() + hu9Var.getPaddingTop()) == hu9Var.S) {
                        return;
                    }
                }
                hu9Var.requestLayout();
            }
        }
    }

    @Override // co9
    public final void w1(do9 do9Var) {
        nm0 nm0Var;
        hu9 hu9Var = this.a;
        eu9 eu9Var = hu9Var.H;
        if (eu9Var == null || (nm0Var = hu9Var.y) == null) {
            return;
        }
        ((wp9) eu9Var).a.c4(nm0Var);
    }

    @Override // co9
    public final void x(int i, int i2) {
        bp9 bp9Var;
        hu9 hu9Var = this.a;
        eu9 eu9Var = hu9Var.H;
        if (eu9Var == null || hu9Var.y == null || (bp9Var = ((wp9) eu9Var).a.U3) == null) {
            return;
        }
        bp9Var.f(i, i2);
    }

    @Override // co9
    public final void q0() {
    }
}
