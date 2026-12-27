// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fy9 implements xz9 {
    public final /* synthetic */ ed7 a;
    public final /* synthetic */ jn0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ uy9 d;

    public fy9(uy9 uy9Var, ed7 ed7Var, jn0 jn0Var, String str) {
        this.d = uy9Var;
        this.a = ed7Var;
        this.b = jn0Var;
        this.c = str;
    }

    @Override // xz9
    public final void a() {
        ed7 ed7Var = this.a;
        ed7Var.a = (byte) 3;
        uy9 uy9Var = this.d;
        uy9Var.k4.remove(ed7Var);
        uy9Var.w3.remove(this.b);
        uy9Var.j3.O(true);
        uy9Var.s3.onContentChanged();
    }

    @Override // xz9
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        uy9 uy9Var = this.d;
        gk4.I(uy9Var.q3).h0(str, document);
        ed7 ed7Var = this.a;
        ed7Var.h = document;
        ed7Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        uy9Var.k4.remove(ed7Var);
        uy9Var.j3.O(false);
        uy9Var.s3.onContentChanged();
    }

    @Override // xz9
    public final void g(float f) {
        this.a.f = f;
        jn0 jn0Var = this.b;
        uy9 uy9Var = this.d;
        View L1 = uy9Var.L1(jn0Var);
        if (L1 instanceof dw9) {
            dw9 dw9Var = (dw9) L1;
            dw9Var.h(dw9Var.j());
            dw9Var.l();
            dw9Var.m(false);
            dw9Var.requestLayout();
            dw9Var.invalidate();
        }
        uy9Var.s3.onContentChanged();
    }

    @Override // xz9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // xz9
    public final void d(TLRPC.Document document) {
    }

    @Override // xz9
    public final void f(TLRPC.Document document) {
    }

    @Override // xz9
    public final void b(int i, int i2) {
    }
}
