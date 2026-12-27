// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class tw9 implements hx9 {
    public final /* synthetic */ ww9 a;

    public tw9(ww9 ww9Var) {
        this.a = ww9Var;
    }

    @Override // hx9
    public final void G(ix9 ix9Var, int i, int i2) {
        dz9 dz9Var;
        qpd textSelectionHelper;
        ww9 ww9Var = this.a;
        if (ww9Var.n || i == i2 || (dz9Var = ww9Var.h) == null || (textSelectionHelper = dz9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == ww9Var) {
            return;
        }
        ww9Var.post(new a21((Object) this, (Object) ix9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // hx9
    public final void I1(ix9 ix9Var) {
        jn0 jn0Var;
        uz9 uz9Var;
        ArrayList arrayList;
        int indexOf;
        ww9 ww9Var = this.a;
        dz9 dz9Var = ww9Var.h;
        if (dz9Var == null || (jn0Var = ww9Var.f) == null || (indexOf = (arrayList = (uz9Var = dz9Var.a).w3).indexOf(jn0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jn0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            uz9Var.j3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((jn0) arrayList.get(i)).i || uz9.C3((jn0) arrayList.get(i))) {
            return;
        }
        uz9Var.post(new py9(uz9Var, (jn0) arrayList.get(i), (byte) 25));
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
        dz9 dz9Var = this.a.h;
        if (dz9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        dz9Var.a.D4(charSequence.toString());
    }

    @Override // hx9
    public final void e(ix9 ix9Var) {
        dz9 dz9Var = this.a.h;
        if (dz9Var != null) {
            uz9 uz9Var = dz9Var.a;
            uz9Var.r4(ix9Var);
            uz9Var.s3.X(ix9Var, true);
        }
    }

    @Override // hx9
    public final boolean p() {
        ww9 ww9Var = this.a;
        dz9 dz9Var = ww9Var.h;
        if (dz9Var == null || ww9Var.f == null) {
            return false;
        }
        return dz9Var.a.e5();
    }

    @Override // hx9
    public final boolean w0(ix9 ix9Var) {
        ww9 ww9Var = this.a;
        if (ww9Var.h == null || ww9Var.f == null || ix9Var.length() != 0) {
            return false;
        }
        ww9Var.h.a(ww9Var.f);
        return true;
    }

    @Override // hx9
    public final void x0() {
        jn0 jn0Var;
        ww9 ww9Var = this.a;
        dz9 dz9Var = ww9Var.h;
        if (dz9Var == null || (jn0Var = ww9Var.f) == null) {
            return;
        }
        dz9Var.a(jn0Var);
    }

    @Override // hx9
    public final void z1(Editable editable) {
        ww9 ww9Var = this.a;
        jn0 jn0Var = ww9Var.f;
        if (jn0Var != null) {
            jn0Var.s = true;
            jn0Var.r = ww9Var.d.u2;
        }
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = r3a.f(editable);
            }
        }
        dz9 dz9Var = ww9Var.h;
        if (dz9Var == null || ww9Var.f == null) {
            return;
        }
        uz9 uz9Var = dz9Var.a;
        iy9 iy9Var = uz9Var.U3;
        if (iy9Var != null) {
            iy9Var.g();
        }
        uz9Var.s3.onContentChanged();
    }

    @Override // hx9
    public final void v(int i, int i2) {
    }
}
