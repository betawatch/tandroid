// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class um9 implements jo9 {
    public final /* synthetic */ u37 a;
    public final /* synthetic */ xk0 b;
    public final /* synthetic */ hn9 c;

    public um9(hn9 hn9Var, u37 u37Var, xk0 xk0Var) {
        this.c = hn9Var;
        this.a = u37Var;
        this.b = xk0Var;
    }

    @Override // jo9
    public final void a() {
        u37 u37Var = this.a;
        u37Var.a = (byte) 3;
        hn9 hn9Var = this.c;
        hn9Var.h4.remove(u37Var);
        hn9Var.x4(this.b, u37Var);
        hn9Var.p3.onContentChanged();
    }

    @Override // jo9
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            u37 u37Var = this.a;
            u37Var.j = i;
            u37Var.k = i2;
        }
        View I1 = this.c.I1(this.b);
        if (I1 instanceof eo9) {
            I1.requestLayout();
            I1.invalidate();
        }
    }

    @Override // jo9
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        u37 u37Var = this.a;
        u37Var.g = photo;
        u37Var.a = (byte) 2;
        TLRPC.PhotoSize x = vd4.x(photo.sizes, gl.Z0(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            u37Var.j = i;
            u37Var.k = i2;
        }
        xk0 xk0Var = this.b;
        TL_iv.PageBlock P3 = hn9.P3(xk0Var, u37Var);
        if (P3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) P3).photo_id = photo.id;
        }
        hn9 hn9Var = this.c;
        hn9Var.h4.remove(u37Var);
        hn9Var.u4(xk0Var);
        hn9Var.p3.onContentChanged();
    }

    @Override // jo9
    public final void d(TLRPC.Document document) {
        u37 u37Var = this.a;
        u37Var.h = document;
        u37Var.a = (byte) 2;
        xk0 xk0Var = this.b;
        TL_iv.PageBlock P3 = hn9.P3(xk0Var, u37Var);
        if (P3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) P3).video_id = document.id;
        }
        hn9 hn9Var = this.c;
        hn9Var.h4.remove(u37Var);
        hn9Var.u4(xk0Var);
        hn9Var.p3.onContentChanged();
    }

    @Override // jo9
    public final void g(float f) {
        this.a.f = f;
        xk0 xk0Var = this.b;
        hn9 hn9Var = this.c;
        View I1 = hn9Var.I1(xk0Var);
        if (I1 instanceof eo9) {
            I1.requestLayout();
            I1.invalidate();
        }
        hn9Var.p3.onContentChanged();
    }

    @Override // jo9
    public final void e(TLRPC.Document document) {
    }

    @Override // jo9
    public final void f(TLRPC.Document document) {
    }
}
