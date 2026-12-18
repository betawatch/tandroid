// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class iv9 implements xv9 {
    public final /* synthetic */ lv9 a;

    public iv9(lv9 lv9Var) {
        this.a = lv9Var;
    }

    @Override // xv9
    public final void F(yv9 yv9Var, int i, int i2) {
        sx9 sx9Var;
        k4c textSelectionHelper;
        lv9 lv9Var = this.a;
        if (lv9Var.n || i == i2 || (sx9Var = lv9Var.h) == null || (textSelectionHelper = sx9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == lv9Var) {
            return;
        }
        lv9Var.post(new g11((Object) this, (Object) yv9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // xv9
    public final void F1(yv9 yv9Var) {
        mm0 mm0Var;
        ky9 ky9Var;
        ArrayList arrayList;
        int indexOf;
        lv9 lv9Var = this.a;
        sx9 sx9Var = lv9Var.h;
        if (sx9Var == null || (mm0Var = lv9Var.f) == null || (indexOf = (arrayList = (ky9Var = sx9Var.a).x3).indexOf(mm0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mm0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            ky9Var.k3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((mm0) arrayList.get(i)).i || ky9.A3((mm0) arrayList.get(i))) {
            return;
        }
        ky9Var.post(new ex9(ky9Var, (mm0) arrayList.get(i), (byte) 25));
    }

    @Override // xv9
    public final boolean N(yv9 yv9Var) {
        return false;
    }

    @Override // xv9
    public final boolean N1(boolean z) {
        return false;
    }

    @Override // xv9
    public final void Z0(CharSequence charSequence) {
        sx9 sx9Var = this.a.h;
        if (sx9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        sx9Var.a.B4(charSequence.toString());
    }

    @Override // xv9
    public final void a(yv9 yv9Var) {
        sx9 sx9Var = this.a.h;
        if (sx9Var != null) {
            ky9 ky9Var = sx9Var.a;
            ky9Var.p4(yv9Var);
            ky9Var.t3.x(yv9Var, true);
        }
    }

    @Override // xv9
    public final boolean l() {
        lv9 lv9Var = this.a;
        sx9 sx9Var = lv9Var.h;
        if (sx9Var == null || lv9Var.f == null) {
            return false;
        }
        return sx9Var.a.c5();
    }

    @Override // xv9
    public final boolean w0(yv9 yv9Var) {
        lv9 lv9Var = this.a;
        if (lv9Var.h == null || lv9Var.f == null || yv9Var.length() != 0) {
            return false;
        }
        lv9Var.h.a(lv9Var.f);
        return true;
    }

    @Override // xv9
    public final void w1(Editable editable) {
        lv9 lv9Var = this.a;
        mm0 mm0Var = lv9Var.f;
        if (mm0Var != null) {
            mm0Var.s = true;
            mm0Var.r = lv9Var.d.u2;
        }
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = i2a.f(editable);
            }
        }
        sx9 sx9Var = lv9Var.h;
        if (sx9Var == null || lv9Var.f == null) {
            return;
        }
        ky9 ky9Var = sx9Var.a;
        xw9 xw9Var = ky9Var.V3;
        if (xw9Var != null) {
            xw9Var.g();
        }
        ky9Var.t3.onContentChanged();
    }

    @Override // xv9
    public final void x0() {
        mm0 mm0Var;
        lv9 lv9Var = this.a;
        sx9 sx9Var = lv9Var.h;
        if (sx9Var == null || (mm0Var = lv9Var.f) == null) {
            return;
        }
        sx9Var.a(mm0Var);
    }

    @Override // xv9
    public final void u(int i, int i2) {
    }
}
