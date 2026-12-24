// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class gq9 implements vq9 {
    public final /* synthetic */ jq9 a;

    public gq9(jq9 jq9Var) {
        this.a = jq9Var;
    }

    @Override // vq9
    public final boolean E0(wq9 wq9Var) {
        jq9 jq9Var = this.a;
        if (jq9Var.h == null || jq9Var.f == null || wq9Var.length() != 0) {
            return false;
        }
        jq9Var.h.a(jq9Var.f);
        return true;
    }

    @Override // vq9
    public final void F0() {
        vl0 vl0Var;
        jq9 jq9Var = this.a;
        qs9 qs9Var = jq9Var.h;
        if (qs9Var == null || (vl0Var = jq9Var.f) == null) {
            return;
        }
        qs9Var.a(vl0Var);
    }

    @Override // vq9
    public final void H1(Editable editable) {
        jq9 jq9Var = this.a;
        vl0 vl0Var = jq9Var.f;
        if (vl0Var != null) {
            vl0Var.s = true;
            vl0Var.r = jq9Var.d.r2;
        }
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = fx9.f(editable);
            }
        }
        qs9 qs9Var = jq9Var.h;
        if (qs9Var == null || jq9Var.f == null) {
            return;
        }
        ht9 ht9Var = qs9Var.a;
        wr9 wr9Var = ht9Var.R3;
        if (wr9Var != null) {
            wr9Var.g();
        }
        ht9Var.p3.onContentChanged();
    }

    @Override // vq9
    public final void J(wq9 wq9Var, int i, int i2) {
        qs9 qs9Var;
        qyb textSelectionHelper;
        jq9 jq9Var = this.a;
        if (jq9Var.n || i == i2 || (qs9Var = jq9Var.h) == null || (textSelectionHelper = qs9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == jq9Var) {
            return;
        }
        jq9Var.post(new n01((Object) this, (Object) wq9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // vq9
    public final boolean S(wq9 wq9Var) {
        return false;
    }

    @Override // vq9
    public final void T1(wq9 wq9Var) {
        vl0 vl0Var;
        ht9 ht9Var;
        ArrayList arrayList;
        int indexOf;
        jq9 jq9Var = this.a;
        qs9 qs9Var = jq9Var.h;
        if (qs9Var == null || (vl0Var = jq9Var.f) == null || (indexOf = (arrayList = (ht9Var = qs9Var.a).t3).indexOf(vl0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) vl0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            ht9Var.g3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((vl0) arrayList.get(i)).i || ht9.B3((vl0) arrayList.get(i))) {
            return;
        }
        ht9Var.post(new ds9(ht9Var, (vl0) arrayList.get(i), (byte) 25));
    }

    @Override // vq9
    public final boolean b2(boolean z) {
        return false;
    }

    @Override // vq9
    public final void d(wq9 wq9Var) {
        qs9 qs9Var = this.a.h;
        if (qs9Var != null) {
            ht9 ht9Var = qs9Var.a;
            ht9Var.q4(wq9Var);
            ht9Var.p3.x(wq9Var, true);
        }
    }

    @Override // vq9
    public final void i1(CharSequence charSequence) {
        qs9 qs9Var = this.a.h;
        if (qs9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        qs9Var.a.C4(charSequence.toString());
    }

    @Override // vq9
    public final boolean m() {
        jq9 jq9Var = this.a;
        qs9 qs9Var = jq9Var.h;
        if (qs9Var == null || jq9Var.f == null) {
            return false;
        }
        return qs9Var.a.d5();
    }

    @Override // vq9
    public final void y(int i, int i2) {
    }
}
