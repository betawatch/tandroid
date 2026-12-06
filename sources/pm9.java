// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class pm9 implements dn9 {
    public final /* synthetic */ sm9 a;

    public pm9(sm9 sm9Var) {
        this.a = sm9Var;
    }

    @Override // dn9
    public final boolean E(en9 en9Var) {
        sm9 sm9Var = this.a;
        if (sm9Var.h == null || sm9Var.f == null || en9Var.length() != 0) {
            return false;
        }
        sm9Var.h.a(sm9Var.f);
        return true;
    }

    @Override // dn9
    public final void F() {
        ql0 ql0Var;
        sm9 sm9Var = this.a;
        xo9 xo9Var = sm9Var.h;
        if (xo9Var == null || (ql0Var = sm9Var.f) == null) {
            return;
        }
        xo9Var.a(ql0Var);
    }

    @Override // dn9
    public final void J(CharSequence charSequence) {
        xo9 xo9Var = this.a.h;
        if (xo9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        xo9Var.a.B4(charSequence.toString());
    }

    @Override // dn9
    public final void M(Editable editable) {
        sm9 sm9Var = this.a;
        ql0 ql0Var = sm9Var.f;
        if (ql0Var != null) {
            ql0Var.s = true;
            ql0Var.r = sm9Var.d.r2;
        }
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = mt9.f(editable);
            }
        }
        xo9 xo9Var = sm9Var.h;
        if (xo9Var == null || sm9Var.f == null) {
            return;
        }
        op9 op9Var = xo9Var.a;
        co9 co9Var = op9Var.S3;
        if (co9Var != null) {
            co9Var.g();
        }
        op9Var.q3.onContentChanged();
    }

    @Override // dn9
    public final void P(en9 en9Var) {
        ql0 ql0Var;
        op9 op9Var;
        ArrayList arrayList;
        int indexOf;
        sm9 sm9Var = this.a;
        xo9 xo9Var = sm9Var.h;
        if (xo9Var == null || (ql0Var = sm9Var.f) == null || (indexOf = (arrayList = (op9Var = xo9Var.a).u3).indexOf(ql0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) ql0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            op9Var.h3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((ql0) arrayList.get(i)).i || op9.A3((ql0) arrayList.get(i))) {
            return;
        }
        op9Var.post(new jo9(op9Var, (ql0) arrayList.get(i), (byte) 25));
    }

    @Override // dn9
    public final boolean R(boolean z) {
        return false;
    }

    @Override // dn9
    public final void d(en9 en9Var) {
        xo9 xo9Var = this.a.h;
        if (xo9Var != null) {
            op9 op9Var = xo9Var.a;
            op9Var.p4(en9Var);
            op9Var.q3.k(en9Var, true);
        }
    }

    @Override // dn9
    public final boolean i() {
        sm9 sm9Var = this.a;
        xo9 xo9Var = sm9Var.h;
        if (xo9Var == null || sm9Var.f == null) {
            return false;
        }
        return xo9Var.a.c5();
    }

    @Override // dn9
    public final void q(en9 en9Var, int i, int i2) {
        xo9 xo9Var;
        ttb textSelectionHelper;
        sm9 sm9Var = this.a;
        if (sm9Var.n || i == i2 || (xo9Var = sm9Var.h) == null || (textSelectionHelper = xo9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == sm9Var) {
            return;
        }
        sm9Var.post(new l01((Object) this, (Object) en9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // dn9
    public final boolean w(en9 en9Var) {
        return false;
    }

    @Override // dn9
    public final void m(int i, int i2) {
    }
}
