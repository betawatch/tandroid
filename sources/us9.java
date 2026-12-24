// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class us9 implements ju9 {
    public final /* synthetic */ a87 a;
    public final /* synthetic */ vl0 b;
    public final /* synthetic */ ht9 c;

    public us9(ht9 ht9Var, a87 a87Var, vl0 vl0Var) {
        this.c = ht9Var;
        this.a = a87Var;
        this.b = vl0Var;
    }

    @Override // ju9
    public final void a() {
        a87 a87Var = this.a;
        a87Var.a = (byte) 3;
        ht9 ht9Var = this.c;
        ht9Var.h4.remove(a87Var);
        ht9Var.z4(this.b, a87Var);
        ht9Var.p3.onContentChanged();
    }

    @Override // ju9
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            a87 a87Var = this.a;
            a87Var.j = i;
            a87Var.k = i2;
        }
        View K1 = this.c.K1(this.b);
        if (K1 instanceof eu9) {
            K1.requestLayout();
            K1.invalidate();
        }
    }

    @Override // ju9
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        a87 a87Var = this.a;
        a87Var.g = photo;
        a87Var.a = (byte) 2;
        TLRPC.PhotoSize y = uf4.y(photo.sizes, bm.b1(false), false, null, false);
        if (y != null && (i = y.w) > 0 && (i2 = y.h) > 0) {
            a87Var.j = i;
            a87Var.k = i2;
        }
        vl0 vl0Var = this.b;
        TL_iv.PageBlock R3 = ht9.R3(vl0Var, a87Var);
        if (R3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) R3).photo_id = photo.id;
        }
        ht9 ht9Var = this.c;
        ht9Var.h4.remove(a87Var);
        ht9Var.w4(vl0Var);
        ht9Var.p3.onContentChanged();
    }

    @Override // ju9
    public final void d(TLRPC.Document document) {
        a87 a87Var = this.a;
        a87Var.h = document;
        a87Var.a = (byte) 2;
        vl0 vl0Var = this.b;
        TL_iv.PageBlock R3 = ht9.R3(vl0Var, a87Var);
        if (R3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) R3).video_id = document.id;
        }
        ht9 ht9Var = this.c;
        ht9Var.h4.remove(a87Var);
        ht9Var.w4(vl0Var);
        ht9Var.p3.onContentChanged();
    }

    @Override // ju9
    public final void g(float f) {
        this.a.f = f;
        vl0 vl0Var = this.b;
        ht9 ht9Var = this.c;
        View K1 = ht9Var.K1(vl0Var);
        if (K1 instanceof eu9) {
            K1.requestLayout();
            K1.invalidate();
        }
        ht9Var.p3.onContentChanged();
    }

    @Override // ju9
    public final void e(TLRPC.Document document) {
    }

    @Override // ju9
    public final void f(TLRPC.Document document) {
    }
}
