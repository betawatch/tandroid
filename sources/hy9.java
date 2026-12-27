// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hy9 implements xz9 {
    public final /* synthetic */ ed7 a;
    public final /* synthetic */ jn0 b;
    public final /* synthetic */ uy9 c;

    public hy9(uy9 uy9Var, ed7 ed7Var, jn0 jn0Var) {
        this.c = uy9Var;
        this.a = ed7Var;
        this.b = jn0Var;
    }

    @Override // xz9
    public final void a() {
        ed7 ed7Var = this.a;
        ed7Var.a = (byte) 3;
        uy9 uy9Var = this.c;
        uy9Var.k4.remove(ed7Var);
        uy9Var.A4(this.b, ed7Var);
        uy9Var.s3.onContentChanged();
    }

    @Override // xz9
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            ed7 ed7Var = this.a;
            ed7Var.j = i;
            ed7Var.k = i2;
        }
        View L1 = this.c.L1(this.b);
        if (L1 instanceof rz9) {
            L1.requestLayout();
            L1.invalidate();
        }
    }

    @Override // xz9
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        ed7 ed7Var = this.a;
        ed7Var.g = photo;
        ed7Var.a = (byte) 2;
        TLRPC.PhotoSize y = gk4.y(photo.sizes, an.b1(false), false, null, false);
        if (y != null && (i = y.w) > 0 && (i2 = y.h) > 0) {
            ed7Var.j = i;
            ed7Var.k = i2;
        }
        jn0 jn0Var = this.b;
        TL_iv.PageBlock S3 = uy9.S3(jn0Var, ed7Var);
        if (S3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) S3).photo_id = photo.id;
        }
        uy9 uy9Var = this.c;
        uy9Var.k4.remove(ed7Var);
        uy9Var.x4(jn0Var);
        uy9Var.s3.onContentChanged();
    }

    @Override // xz9
    public final void d(TLRPC.Document document) {
        ed7 ed7Var = this.a;
        ed7Var.h = document;
        ed7Var.a = (byte) 2;
        jn0 jn0Var = this.b;
        TL_iv.PageBlock S3 = uy9.S3(jn0Var, ed7Var);
        if (S3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) S3).video_id = document.id;
        }
        uy9 uy9Var = this.c;
        uy9Var.k4.remove(ed7Var);
        uy9Var.x4(jn0Var);
        uy9Var.s3.onContentChanged();
    }

    @Override // xz9
    public final void g(float f) {
        this.a.f = f;
        jn0 jn0Var = this.b;
        uy9 uy9Var = this.c;
        View L1 = uy9Var.L1(jn0Var);
        if (L1 instanceof rz9) {
            L1.requestLayout();
            L1.invalidate();
        }
        uy9Var.s3.onContentChanged();
    }

    @Override // xz9
    public final void e(TLRPC.Document document) {
    }

    @Override // xz9
    public final void f(TLRPC.Document document) {
    }
}
