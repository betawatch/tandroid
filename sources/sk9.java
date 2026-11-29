// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class sk9 implements jm9 {
    public final /* synthetic */ n27 a;
    public final /* synthetic */ ml0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ hl9 d;

    public sk9(hl9 hl9Var, n27 n27Var, ml0 ml0Var, String str) {
        this.d = hl9Var;
        this.a = n27Var;
        this.b = ml0Var;
        this.c = str;
    }

    @Override // jm9
    public final void a() {
        n27 n27Var = this.a;
        n27Var.a = (byte) 3;
        hl9 hl9Var = this.d;
        hl9Var.h4.remove(n27Var);
        hl9Var.t3.remove(this.b);
        hl9Var.g3.O(true);
        hl9Var.p3.onContentChanged();
    }

    @Override // jm9
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        hl9 hl9Var = this.d;
        ad4.G(hl9Var.n3).e0(str, document);
        n27 n27Var = this.a;
        n27Var.h = document;
        n27Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        hl9Var.h4.remove(n27Var);
        hl9Var.g3.O(false);
        hl9Var.p3.onContentChanged();
    }

    @Override // jm9
    public final void g(float f) {
        this.a.f = f;
        ml0 ml0Var = this.b;
        hl9 hl9Var = this.d;
        View E1 = hl9Var.E1(ml0Var);
        if (E1 instanceof pi9) {
            pi9 pi9Var = (pi9) E1;
            pi9Var.g(pi9Var.i());
            pi9Var.m();
            pi9Var.n(false);
            pi9Var.requestLayout();
            pi9Var.invalidate();
        }
        hl9Var.p3.onContentChanged();
    }

    @Override // jm9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // jm9
    public final void d(TLRPC.Document document) {
    }

    @Override // jm9
    public final void f(TLRPC.Document document) {
    }

    @Override // jm9
    public final void b(int i, int i2) {
    }
}
