// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class gi9 implements ui9 {
    public final /* synthetic */ ji9 a;

    public gi9(ji9 ji9Var) {
        this.a = ji9Var;
    }

    @Override // ui9
    public final boolean E(vi9 vi9Var) {
        ji9 ji9Var = this.a;
        if (ji9Var.h == null || ji9Var.f == null || vi9Var.length() != 0) {
            return false;
        }
        ji9Var.h.a(ji9Var.f);
        return true;
    }

    @Override // ui9
    public final void F() {
        ml0 ml0Var;
        ji9 ji9Var = this.a;
        qk9 qk9Var = ji9Var.h;
        if (qk9Var == null || (ml0Var = ji9Var.f) == null) {
            return;
        }
        qk9Var.a(ml0Var);
    }

    @Override // ui9
    public final void K(CharSequence charSequence) {
        qk9 qk9Var = this.a.h;
        if (qk9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        qk9Var.a.w4(charSequence.toString());
    }

    @Override // ui9
    public final void M(Editable editable) {
        ji9 ji9Var = this.a;
        ml0 ml0Var = ji9Var.f;
        if (ml0Var != null) {
            ml0Var.s = true;
            ml0Var.r = ji9Var.d.r2;
        }
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = ep9.f(editable);
            }
        }
        qk9 qk9Var = ji9Var.h;
        if (qk9Var == null || ji9Var.f == null) {
            return;
        }
        hl9 hl9Var = qk9Var.a;
        uj9 uj9Var = hl9Var.R3;
        if (uj9Var != null) {
            uj9Var.g();
        }
        hl9Var.p3.onContentChanged();
    }

    @Override // ui9
    public final void P(vi9 vi9Var) {
        ml0 ml0Var;
        hl9 hl9Var;
        ArrayList arrayList;
        int indexOf;
        ji9 ji9Var = this.a;
        qk9 qk9Var = ji9Var.h;
        if (qk9Var == null || (ml0Var = ji9Var.f) == null || (indexOf = (arrayList = (hl9Var = qk9Var.a).t3).indexOf(ml0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) ml0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            hl9Var.g3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((ml0) arrayList.get(i)).i || hl9.v3((ml0) arrayList.get(i))) {
            return;
        }
        hl9Var.post(new bk9(hl9Var, (ml0) arrayList.get(i), (byte) 25));
    }

    @Override // ui9
    public final boolean S(boolean z) {
        return false;
    }

    @Override // ui9
    public final void e(vi9 vi9Var) {
        qk9 qk9Var = this.a.h;
        if (qk9Var != null) {
            hl9 hl9Var = qk9Var.a;
            hl9Var.k4(vi9Var);
            hl9Var.p3.k(vi9Var, true);
        }
    }

    @Override // ui9
    public final boolean h() {
        ji9 ji9Var = this.a;
        qk9 qk9Var = ji9Var.h;
        if (qk9Var == null || ji9Var.f == null) {
            return false;
        }
        return qk9Var.a.X4();
    }

    @Override // ui9
    public final void q(vi9 vi9Var, int i, int i2) {
        qk9 qk9Var;
        cpb textSelectionHelper;
        ji9 ji9Var = this.a;
        if (ji9Var.n || i == i2 || (qk9Var = ji9Var.h) == null || (textSelectionHelper = qk9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == ji9Var) {
            return;
        }
        ji9Var.post(new h01((Object) this, (Object) vi9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // ui9
    public final boolean v(vi9 vi9Var) {
        return false;
    }

    @Override // ui9
    public final void m(int i, int i2) {
    }
}
