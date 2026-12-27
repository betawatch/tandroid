// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class l3a implements hx9 {
    public final /* synthetic */ p3a a;

    public l3a(p3a p3aVar) {
        this.a = p3aVar;
    }

    @Override // hx9
    public final void G(ix9 ix9Var, int i, int i2) {
        m3a m3aVar;
        qpd textSelectionHelper;
        p3a p3aVar = this.a;
        if (p3aVar.n || i == i2 || (m3aVar = p3aVar.H) == null || (textSelectionHelper = ((ez9) m3aVar).a.getTextSelectionHelper()) == null) {
            return;
        }
        ix9Var.post(new a21((Object) this, (Object) ix9Var, i2, (Object) textSelectionHelper, i, (byte) 7));
    }

    @Override // hx9
    public final void I1(ix9 ix9Var) {
        jn0 jn0Var;
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar == null || (jn0Var = p3aVar.y) == null) {
            return;
        }
        ((ez9) m3aVar).a.c4(jn0Var);
    }

    @Override // hx9
    public final boolean M(ix9 ix9Var) {
        return false;
    }

    @Override // hx9
    public final boolean Q1(boolean z) {
        return false;
    }

    @Override // hx9
    public final void a1(CharSequence charSequence) {
        m3a m3aVar = this.a.H;
        if (m3aVar != null) {
            ez9 ez9Var = (ez9) m3aVar;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            ez9Var.a.D4(charSequence.toString());
        }
    }

    @Override // hx9
    public final void e(ix9 ix9Var) {
        m3a m3aVar = this.a.H;
        if (m3aVar != null) {
            uz9 uz9Var = ((ez9) m3aVar).a;
            uz9Var.r4(ix9Var);
            uz9Var.s3.X(ix9Var, true);
        }
    }

    @Override // hx9
    public final boolean p() {
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar == null || p3aVar.y == null) {
            return false;
        }
        return ((ez9) m3aVar).a.e5();
    }

    @Override // hx9
    public final void v(int i, int i2) {
        iy9 iy9Var;
        p3a p3aVar = this.a;
        m3a m3aVar = p3aVar.H;
        if (m3aVar == null || p3aVar.y == null || (iy9Var = ((ez9) m3aVar).a.U3) == null) {
            return;
        }
        iy9Var.f(i, i2);
    }

    @Override // hx9
    public final boolean w0(ix9 ix9Var) {
        ix9 ix9Var2 = this.a.f;
        ix9Var2.P();
        ix9Var2.setSelection(ix9Var2.length());
        return true;
    }

    @Override // hx9
    public final void z1(Editable editable) {
        p3a p3aVar = this.a;
        if (p3aVar.y != null) {
            p3aVar.v();
            m3a m3aVar = p3aVar.H;
            if (m3aVar != null) {
                uz9 uz9Var = ((ez9) m3aVar).a;
                iy9 iy9Var = uz9Var.U3;
                if (iy9Var != null) {
                    iy9Var.g();
                }
                uz9Var.s3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = p3aVar.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                p3aVar.invalidate();
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                p3aVar.invalidate();
                int measuredWidth = p3aVar.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (p3aVar.e(measuredWidth, p3aVar.getPaddingBottom() + p3aVar.h.getMeasuredHeight() + p3aVar.b.getMeasuredHeight() + p3aVar.getPaddingTop()) == p3aVar.S) {
                        return;
                    }
                }
                p3aVar.requestLayout();
            }
        }
    }

    @Override // hx9
    public final void x0() {
    }
}
