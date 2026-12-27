// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class m2a implements iw9 {
    public final /* synthetic */ q2a a;

    public m2a(q2a q2aVar) {
        this.a = q2aVar;
    }

    @Override // iw9
    public final void G(jw9 jw9Var, int i, int i2) {
        n2a n2aVar;
        hod textSelectionHelper;
        q2a q2aVar = this.a;
        if (q2aVar.n || i == i2 || (n2aVar = q2aVar.H) == null || (textSelectionHelper = ((ey9) n2aVar).a.getTextSelectionHelper()) == null) {
            return;
        }
        jw9Var.post(new z11((Object) this, (Object) jw9Var, i2, (Object) textSelectionHelper, i, (byte) 7));
    }

    @Override // iw9
    public final void H1(jw9 jw9Var) {
        jn0 jn0Var;
        q2a q2aVar = this.a;
        n2a n2aVar = q2aVar.H;
        if (n2aVar == null || (jn0Var = q2aVar.y) == null) {
            return;
        }
        ((ey9) n2aVar).a.c4(jn0Var);
    }

    @Override // iw9
    public final boolean M(jw9 jw9Var) {
        return false;
    }

    @Override // iw9
    public final boolean Q1(boolean z) {
        return false;
    }

    @Override // iw9
    public final void Z0(CharSequence charSequence) {
        n2a n2aVar = this.a.H;
        if (n2aVar != null) {
            ey9 ey9Var = (ey9) n2aVar;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            ey9Var.a.D4(charSequence.toString());
        }
    }

    @Override // iw9
    public final void e(jw9 jw9Var) {
        n2a n2aVar = this.a.H;
        if (n2aVar != null) {
            uy9 uy9Var = ((ey9) n2aVar).a;
            uy9Var.r4(jw9Var);
            uy9Var.s3.Y(jw9Var, true);
        }
    }

    @Override // iw9
    public final boolean p() {
        q2a q2aVar = this.a;
        n2a n2aVar = q2aVar.H;
        if (n2aVar == null || q2aVar.y == null) {
            return false;
        }
        return ((ey9) n2aVar).a.e5();
    }

    @Override // iw9
    public final void v(int i, int i2) {
        jx9 jx9Var;
        q2a q2aVar = this.a;
        n2a n2aVar = q2aVar.H;
        if (n2aVar == null || q2aVar.y == null || (jx9Var = ((ey9) n2aVar).a.U3) == null) {
            return;
        }
        jx9Var.f(i, i2);
    }

    @Override // iw9
    public final boolean v0(jw9 jw9Var) {
        jw9 jw9Var2 = this.a.f;
        jw9Var2.P();
        jw9Var2.setSelection(jw9Var2.length());
        return true;
    }

    @Override // iw9
    public final void y1(Editable editable) {
        q2a q2aVar = this.a;
        if (q2aVar.y != null) {
            q2aVar.v();
            n2a n2aVar = q2aVar.H;
            if (n2aVar != null) {
                uy9 uy9Var = ((ey9) n2aVar).a;
                jx9 jx9Var = uy9Var.U3;
                if (jx9Var != null) {
                    jx9Var.g();
                }
                uy9Var.s3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = q2aVar.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                q2aVar.invalidate();
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                q2aVar.invalidate();
                int measuredWidth = q2aVar.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (q2aVar.e(measuredWidth, q2aVar.getPaddingBottom() + q2aVar.h.getMeasuredHeight() + q2aVar.b.getMeasuredHeight() + q2aVar.getPaddingTop()) == q2aVar.S) {
                        return;
                    }
                }
                q2aVar.requestLayout();
            }
        }
    }

    @Override // iw9
    public final void w0() {
    }
}
