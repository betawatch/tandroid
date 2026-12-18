// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ux9 implements mz9 {
    public final /* synthetic */ nc7 a;
    public final /* synthetic */ mm0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ky9 d;

    public ux9(ky9 ky9Var, nc7 nc7Var, mm0 mm0Var, String str) {
        this.d = ky9Var;
        this.a = nc7Var;
        this.b = mm0Var;
        this.c = str;
    }

    @Override // mz9
    public final void a() {
        nc7 nc7Var = this.a;
        nc7Var.a = (byte) 3;
        ky9 ky9Var = this.d;
        ky9Var.l4.remove(nc7Var);
        ky9Var.x3.remove(this.b);
        ky9Var.k3.O(true);
        ky9Var.t3.onContentChanged();
    }

    @Override // mz9
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        ky9 ky9Var = this.d;
        kj4.H(ky9Var.r3).g0(str, document);
        nc7 nc7Var = this.a;
        nc7Var.h = document;
        nc7Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        ky9Var.l4.remove(nc7Var);
        ky9Var.k3.O(false);
        ky9Var.t3.onContentChanged();
    }

    @Override // mz9
    public final void g(float f) {
        this.a.f = f;
        mm0 mm0Var = this.b;
        ky9 ky9Var = this.d;
        View J1 = ky9Var.J1(mm0Var);
        if (J1 instanceof rv9) {
            rv9 rv9Var = (rv9) J1;
            rv9Var.g(rv9Var.h());
            rv9Var.l();
            rv9Var.m(false);
            rv9Var.requestLayout();
            rv9Var.invalidate();
        }
        ky9Var.t3.onContentChanged();
    }

    @Override // mz9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // mz9
    public final void d(TLRPC.Document document) {
    }

    @Override // mz9
    public final void f(TLRPC.Document document) {
    }

    @Override // mz9
    public final void b(int i, int i2) {
    }
}
