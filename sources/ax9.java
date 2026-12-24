// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ax9 implements ox9 {
    public final /* synthetic */ dx9 a;

    public ax9(dx9 dx9Var) {
        this.a = dx9Var;
    }

    @Override // ox9
    public final void F1(px9 px9Var) {
        nn0 nn0Var;
        b0a b0aVar;
        ArrayList arrayList;
        int indexOf;
        dx9 dx9Var = this.a;
        kz9 kz9Var = dx9Var.h;
        if (kz9Var == null || (nn0Var = dx9Var.f) == null || (indexOf = (arrayList = (b0aVar = kz9Var.a).w3).indexOf(nn0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nn0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            b0aVar.j3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((nn0) arrayList.get(i)).i || b0a.B3((nn0) arrayList.get(i))) {
            return;
        }
        b0aVar.post(new wy9(b0aVar, (nn0) arrayList.get(i), (byte) 25));
    }

    @Override // ox9
    public final boolean L(px9 px9Var) {
        return false;
    }

    @Override // ox9
    public final boolean N1(boolean z) {
        return false;
    }

    @Override // ox9
    public final void Y0(CharSequence charSequence) {
        kz9 kz9Var = this.a.h;
        if (kz9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        kz9Var.a.C4(charSequence.toString());
    }

    @Override // ox9
    public final void a(px9 px9Var) {
        kz9 kz9Var = this.a.h;
        if (kz9Var != null) {
            b0a b0aVar = kz9Var.a;
            b0aVar.q4(px9Var);
            b0aVar.s3.B(px9Var, true);
        }
    }

    @Override // ox9
    public final boolean g() {
        dx9 dx9Var = this.a;
        kz9 kz9Var = dx9Var.h;
        if (kz9Var == null || dx9Var.f == null) {
            return false;
        }
        return kz9Var.a.d5();
    }

    @Override // ox9
    public final boolean v0(px9 px9Var) {
        dx9 dx9Var = this.a;
        if (dx9Var.h == null || dx9Var.f == null || px9Var.length() != 0) {
            return false;
        }
        dx9Var.h.a(dx9Var.f);
        return true;
    }

    @Override // ox9
    public final void v1(Editable editable) {
        dx9 dx9Var = this.a;
        nn0 nn0Var = dx9Var.f;
        if (nn0Var != null) {
            nn0Var.s = true;
            nn0Var.r = dx9Var.d.u2;
        }
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = y3a.f(editable);
            }
        }
        kz9 kz9Var = dx9Var.h;
        if (kz9Var == null || dx9Var.f == null) {
            return;
        }
        b0a b0aVar = kz9Var.a;
        py9 py9Var = b0aVar.U3;
        if (py9Var != null) {
            py9Var.g();
        }
        b0aVar.s3.onContentChanged();
    }

    @Override // ox9
    public final void w0() {
        nn0 nn0Var;
        dx9 dx9Var = this.a;
        kz9 kz9Var = dx9Var.h;
        if (kz9Var == null || (nn0Var = dx9Var.f) == null) {
            return;
        }
        kz9Var.a(nn0Var);
    }

    @Override // ox9
    public final void x(px9 px9Var, int i, int i2) {
        kz9 kz9Var;
        m6c textSelectionHelper;
        dx9 dx9Var = this.a;
        if (dx9Var.n || i == i2 || (kz9Var = dx9Var.h) == null || (textSelectionHelper = kz9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == dx9Var) {
            return;
        }
        dx9Var.post(new g21((Object) this, (Object) px9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // ox9
    public final void t(int i, int i2) {
    }
}
