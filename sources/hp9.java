// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class hp9 implements vp9 {
    public final /* synthetic */ kp9 a;

    public hp9(kp9 kp9Var) {
        this.a = kp9Var;
    }

    @Override // vp9
    public final void C1(wp9 wp9Var) {
        nm0 nm0Var;
        fs9 fs9Var;
        ArrayList arrayList;
        int indexOf;
        kp9 kp9Var = this.a;
        or9 or9Var = kp9Var.h;
        if (or9Var == null || (nm0Var = kp9Var.f) == null || (indexOf = (arrayList = (fs9Var = or9Var.a).w3).indexOf(nm0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nm0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            fs9Var.j3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((nm0) arrayList.get(i)).i || fs9.C3((nm0) arrayList.get(i))) {
            return;
        }
        fs9Var.post(new br9(fs9Var, (nm0) arrayList.get(i), (byte) 25));
    }

    @Override // vp9
    public final void D(wp9 wp9Var, int i, int i2) {
        or9 or9Var;
        yje textSelectionHelper;
        kp9 kp9Var = this.a;
        if (kp9Var.n || i == i2 || (or9Var = kp9Var.h) == null || (textSelectionHelper = or9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == kp9Var) {
            return;
        }
        kp9Var.post(new z01((Object) this, (Object) wp9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // vp9
    public final boolean F1(boolean z) {
        return false;
    }

    @Override // vp9
    public final void I0(CharSequence charSequence) {
        or9 or9Var = this.a.h;
        if (or9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        or9Var.a.D4(charSequence.toString());
    }

    @Override // vp9
    public final boolean M(wp9 wp9Var) {
        return false;
    }

    @Override // vp9
    public final void a(wp9 wp9Var) {
        or9 or9Var = this.a.h;
        if (or9Var != null) {
            fs9 fs9Var = or9Var.a;
            fs9Var.r4(wp9Var);
            fs9Var.s3.L(wp9Var, true);
        }
    }

    @Override // vp9
    public final boolean h() {
        kp9 kp9Var = this.a;
        or9 or9Var = kp9Var.h;
        if (or9Var == null || kp9Var.f == null) {
            return false;
        }
        return or9Var.a.e5();
    }

    @Override // vp9
    public final void i1(Editable editable) {
        kp9 kp9Var = this.a;
        nm0 nm0Var = kp9Var.f;
        if (nm0Var != null) {
            nm0Var.s = true;
            nm0Var.r = kp9Var.d.u2;
        }
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = dw9.f(editable);
            }
        }
        or9 or9Var = kp9Var.h;
        if (or9Var == null || kp9Var.f == null) {
            return;
        }
        fs9 fs9Var = or9Var.a;
        uq9 uq9Var = fs9Var.U3;
        if (uq9Var != null) {
            uq9Var.g();
        }
        fs9Var.s3.onContentChanged();
    }

    @Override // vp9
    public final boolean p0(wp9 wp9Var) {
        kp9 kp9Var = this.a;
        if (kp9Var.h == null || kp9Var.f == null || wp9Var.length() != 0) {
            return false;
        }
        kp9Var.h.a(kp9Var.f);
        return true;
    }

    @Override // vp9
    public final void q0() {
        nm0 nm0Var;
        kp9 kp9Var = this.a;
        or9 or9Var = kp9Var.h;
        if (or9Var == null || (nm0Var = kp9Var.f) == null) {
            return;
        }
        or9Var.a(nm0Var);
    }

    @Override // vp9
    public final void x(int i, int i2) {
    }
}
