// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class rl9 implements gn9 {
    public final /* synthetic */ v27 a;
    public final /* synthetic */ mk0 b;
    public final /* synthetic */ em9 c;

    public rl9(em9 em9Var, v27 v27Var, mk0 mk0Var) {
        this.c = em9Var;
        this.a = v27Var;
        this.b = mk0Var;
    }

    @Override // gn9
    public final void a() {
        v27 v27Var = this.a;
        v27Var.a = (byte) 3;
        em9 em9Var = this.c;
        em9Var.h4.remove(v27Var);
        em9Var.u4(this.b, v27Var);
        em9Var.p3.onContentChanged();
    }

    @Override // gn9
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            v27 v27Var = this.a;
            v27Var.j = i;
            v27Var.k = i2;
        }
        View F1 = this.c.F1(this.b);
        if (F1 instanceof bn9) {
            F1.requestLayout();
            F1.invalidate();
        }
    }

    @Override // gn9
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        v27 v27Var = this.a;
        v27Var.g = photo;
        v27Var.a = (byte) 2;
        TLRPC.PhotoSize x = zc4.x(photo.sizes, hl.Z0(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            v27Var.j = i;
            v27Var.k = i2;
        }
        mk0 mk0Var = this.b;
        TL_iv.PageBlock M3 = em9.M3(mk0Var, v27Var);
        if (M3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) M3).photo_id = photo.id;
        }
        em9 em9Var = this.c;
        em9Var.h4.remove(v27Var);
        em9Var.r4(mk0Var);
        em9Var.p3.onContentChanged();
    }

    @Override // gn9
    public final void d(TLRPC.Document document) {
        v27 v27Var = this.a;
        v27Var.h = document;
        v27Var.a = (byte) 2;
        mk0 mk0Var = this.b;
        TL_iv.PageBlock M3 = em9.M3(mk0Var, v27Var);
        if (M3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) M3).video_id = document.id;
        }
        em9 em9Var = this.c;
        em9Var.h4.remove(v27Var);
        em9Var.r4(mk0Var);
        em9Var.p3.onContentChanged();
    }

    @Override // gn9
    public final void g(float f) {
        this.a.f = f;
        mk0 mk0Var = this.b;
        em9 em9Var = this.c;
        View F1 = em9Var.F1(mk0Var);
        if (F1 instanceof bn9) {
            F1.requestLayout();
            F1.invalidate();
        }
        em9Var.p3.onContentChanged();
    }

    @Override // gn9
    public final void e(TLRPC.Document document) {
    }

    @Override // gn9
    public final void f(TLRPC.Document document) {
    }
}
