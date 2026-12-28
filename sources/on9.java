// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class on9 implements co9 {
    public final /* synthetic */ rn9 a;

    public on9(rn9 rn9Var) {
        this.a = rn9Var;
    }

    @Override // co9
    public final boolean C1(boolean z) {
        return false;
    }

    @Override // co9
    public final void D(do9 do9Var, int i, int i2) {
        vp9 vp9Var;
        che textSelectionHelper;
        rn9 rn9Var = this.a;
        if (rn9Var.n || i == i2 || (vp9Var = rn9Var.h) == null || (textSelectionHelper = vp9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == rn9Var) {
            return;
        }
        rn9Var.post(new y01((Object) this, (Object) do9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // co9
    public final void F0(CharSequence charSequence) {
        vp9 vp9Var = this.a.h;
        if (vp9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        vp9Var.a.D4(charSequence.toString());
    }

    @Override // co9
    public final boolean M(do9 do9Var) {
        return false;
    }

    @Override // co9
    public final boolean S(do9 do9Var) {
        rn9 rn9Var = this.a;
        if (rn9Var.h == null || rn9Var.f == null || do9Var.length() != 0) {
            return false;
        }
        rn9Var.h.a(rn9Var.f);
        return true;
    }

    @Override // co9
    public final void a(do9 do9Var) {
        vp9 vp9Var = this.a.h;
        if (vp9Var != null) {
            mq9 mq9Var = vp9Var.a;
            mq9Var.r4(do9Var);
            mq9Var.s3.L(do9Var, true);
        }
    }

    @Override // co9
    public final boolean h() {
        rn9 rn9Var = this.a;
        vp9 vp9Var = rn9Var.h;
        if (vp9Var == null || rn9Var.f == null) {
            return false;
        }
        return vp9Var.a.e5();
    }

    @Override // co9
    public final void h1(Editable editable) {
        rn9 rn9Var = this.a;
        nm0 nm0Var = rn9Var.f;
        if (nm0Var != null) {
            nm0Var.s = true;
            nm0Var.r = rn9Var.d.u2;
        }
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = ju9.f(editable);
            }
        }
        vp9 vp9Var = rn9Var.h;
        if (vp9Var == null || rn9Var.f == null) {
            return;
        }
        mq9 mq9Var = vp9Var.a;
        bp9 bp9Var = mq9Var.U3;
        if (bp9Var != null) {
            bp9Var.g();
        }
        mq9Var.s3.onContentChanged();
    }

    @Override // co9
    public final void q0() {
        nm0 nm0Var;
        rn9 rn9Var = this.a;
        vp9 vp9Var = rn9Var.h;
        if (vp9Var == null || (nm0Var = rn9Var.f) == null) {
            return;
        }
        vp9Var.a(nm0Var);
    }

    @Override // co9
    public final void w1(do9 do9Var) {
        nm0 nm0Var;
        mq9 mq9Var;
        ArrayList arrayList;
        int indexOf;
        rn9 rn9Var = this.a;
        vp9 vp9Var = rn9Var.h;
        if (vp9Var == null || (nm0Var = rn9Var.f) == null || (indexOf = (arrayList = (mq9Var = vp9Var.a).w3).indexOf(nm0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nm0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            mq9Var.j3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((nm0) arrayList.get(i)).i || mq9.C3((nm0) arrayList.get(i))) {
            return;
        }
        mq9Var.post(new ip9(mq9Var, (nm0) arrayList.get(i), (byte) 25));
    }

    @Override // co9
    public final void x(int i, int i2) {
    }
}
