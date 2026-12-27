// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class uv9 implements iw9 {
    public final /* synthetic */ xv9 a;

    public uv9(xv9 xv9Var) {
        this.a = xv9Var;
    }

    @Override // iw9
    public final void G(jw9 jw9Var, int i, int i2) {
        dy9 dy9Var;
        hod textSelectionHelper;
        xv9 xv9Var = this.a;
        if (xv9Var.n || i == i2 || (dy9Var = xv9Var.h) == null || (textSelectionHelper = dy9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == xv9Var) {
            return;
        }
        xv9Var.post(new z11((Object) this, (Object) jw9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // iw9
    public final void H1(jw9 jw9Var) {
        jn0 jn0Var;
        uy9 uy9Var;
        ArrayList arrayList;
        int indexOf;
        xv9 xv9Var = this.a;
        dy9 dy9Var = xv9Var.h;
        if (dy9Var == null || (jn0Var = xv9Var.f) == null || (indexOf = (arrayList = (uy9Var = dy9Var.a).w3).indexOf(jn0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jn0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            uy9Var.j3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((jn0) arrayList.get(i)).i || uy9.C3((jn0) arrayList.get(i))) {
            return;
        }
        uy9Var.post(new qx9(uy9Var, (jn0) arrayList.get(i), (byte) 25));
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
        dy9 dy9Var = this.a.h;
        if (dy9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        dy9Var.a.D4(charSequence.toString());
    }

    @Override // iw9
    public final void e(jw9 jw9Var) {
        dy9 dy9Var = this.a.h;
        if (dy9Var != null) {
            uy9 uy9Var = dy9Var.a;
            uy9Var.r4(jw9Var);
            uy9Var.s3.Y(jw9Var, true);
        }
    }

    @Override // iw9
    public final boolean p() {
        xv9 xv9Var = this.a;
        dy9 dy9Var = xv9Var.h;
        if (dy9Var == null || xv9Var.f == null) {
            return false;
        }
        return dy9Var.a.e5();
    }

    @Override // iw9
    public final boolean v0(jw9 jw9Var) {
        xv9 xv9Var = this.a;
        if (xv9Var.h == null || xv9Var.f == null || jw9Var.length() != 0) {
            return false;
        }
        xv9Var.h.a(xv9Var.f);
        return true;
    }

    @Override // iw9
    public final void w0() {
        jn0 jn0Var;
        xv9 xv9Var = this.a;
        dy9 dy9Var = xv9Var.h;
        if (dy9Var == null || (jn0Var = xv9Var.f) == null) {
            return;
        }
        dy9Var.a(jn0Var);
    }

    @Override // iw9
    public final void y1(Editable editable) {
        xv9 xv9Var = this.a;
        jn0 jn0Var = xv9Var.f;
        if (jn0Var != null) {
            jn0Var.s = true;
            jn0Var.r = xv9Var.d.u2;
        }
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = s2a.f(editable);
            }
        }
        dy9 dy9Var = xv9Var.h;
        if (dy9Var == null || xv9Var.f == null) {
            return;
        }
        uy9 uy9Var = dy9Var.a;
        jx9 jx9Var = uy9Var.U3;
        if (jx9Var != null) {
            jx9Var.g();
        }
        uy9Var.s3.onContentChanged();
    }

    @Override // iw9
    public final void v(int i, int i2) {
    }
}
