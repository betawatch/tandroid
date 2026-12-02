// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class ik9 implements wk9 {
    public final /* synthetic */ lk9 a;

    public ik9(lk9 lk9Var) {
        this.a = lk9Var;
    }

    @Override // wk9
    public final boolean H(xk9 xk9Var) {
        lk9 lk9Var = this.a;
        if (lk9Var.h == null || lk9Var.f == null || xk9Var.length() != 0) {
            return false;
        }
        lk9Var.h.a(lk9Var.f);
        return true;
    }

    @Override // wk9
    public final void I() {
        xk0 xk0Var;
        lk9 lk9Var = this.a;
        rm9 rm9Var = lk9Var.h;
        if (rm9Var == null || (xk0Var = lk9Var.f) == null) {
            return;
        }
        rm9Var.a(xk0Var);
    }

    @Override // wk9
    public final void P(CharSequence charSequence) {
        rm9 rm9Var = this.a.h;
        if (rm9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        rm9Var.a.A4(charSequence.toString());
    }

    @Override // wk9
    public final void T(Editable editable) {
        lk9 lk9Var = this.a;
        xk0 xk0Var = lk9Var.f;
        if (xk0Var != null) {
            xk0Var.s = true;
            xk0Var.r = lk9Var.d.r2;
        }
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = gr9.f(editable);
            }
        }
        rm9 rm9Var = lk9Var.h;
        if (rm9Var == null || lk9Var.f == null) {
            return;
        }
        in9 in9Var = rm9Var.a;
        vl9 vl9Var = in9Var.R3;
        if (vl9Var != null) {
            vl9Var.g();
        }
        in9Var.p3.onContentChanged();
    }

    @Override // wk9
    public final void W(xk9 xk9Var) {
        xk0 xk0Var;
        in9 in9Var;
        ArrayList arrayList;
        int indexOf;
        lk9 lk9Var = this.a;
        rm9 rm9Var = lk9Var.h;
        if (rm9Var == null || (xk0Var = lk9Var.f) == null || (indexOf = (arrayList = (in9Var = rm9Var.a).t3).indexOf(xk0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) xk0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            in9Var.g3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((xk0) arrayList.get(i)).i || in9.z3((xk0) arrayList.get(i))) {
            return;
        }
        in9Var.post(new cm9(in9Var, (xk0) arrayList.get(i), (byte) 25));
    }

    @Override // wk9
    public final boolean Y(boolean z) {
        return false;
    }

    @Override // wk9
    public final void e(xk9 xk9Var) {
        rm9 rm9Var = this.a.h;
        if (rm9Var != null) {
            in9 in9Var = rm9Var.a;
            in9Var.o4(xk9Var);
            in9Var.p3.g(xk9Var, true);
        }
    }

    @Override // wk9
    public final boolean h() {
        lk9 lk9Var = this.a;
        rm9 rm9Var = lk9Var.h;
        if (rm9Var == null || lk9Var.f == null) {
            return false;
        }
        return rm9Var.a.b5();
    }

    @Override // wk9
    public final void u(xk9 xk9Var, int i, int i2) {
        rm9 rm9Var;
        grb textSelectionHelper;
        lk9 lk9Var = this.a;
        if (lk9Var.n || i == i2 || (rm9Var = lk9Var.h) == null || (textSelectionHelper = rm9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == lk9Var) {
            return;
        }
        lk9Var.post(new tz0((Object) this, (Object) xk9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // wk9
    public final boolean z(xk9 xk9Var) {
        return false;
    }

    @Override // wk9
    public final void m(int i, int i2) {
    }
}
