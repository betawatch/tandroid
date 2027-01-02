// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ci9 implements nj9 {
    public final /* synthetic */ x17 a;
    public final /* synthetic */ em0 b;
    public final /* synthetic */ ni9 c;

    public ci9(ni9 ni9Var, x17 x17Var, em0 em0Var) {
        this.c = ni9Var;
        this.a = x17Var;
        this.b = em0Var;
    }

    @Override // nj9
    public final void c(int i, int i2) {
        if (i > 0 && i2 > 0) {
            x17 x17Var = this.a;
            x17Var.j = i;
            x17Var.k = i2;
        }
        View L1 = this.c.L1(this.b);
        if (L1 instanceof ij9) {
            L1.requestLayout();
            L1.invalidate();
        }
    }

    @Override // nj9
    public final void d() {
        x17 x17Var = this.a;
        x17Var.a = (byte) 3;
        ni9 ni9Var = this.c;
        ni9Var.k4.remove(x17Var);
        ni9Var.A4(this.b, x17Var);
        ni9Var.s3.onContentChanged();
    }

    @Override // nj9
    public final void e(TLRPC.Photo photo) {
        int i;
        int i2;
        x17 x17Var = this.a;
        x17Var.g = photo;
        x17Var.a = (byte) 2;
        qnc y = sc4.y(photo.sizes, pm.b1(false), false, null, false);
        if (y != null && (i = y.w) > 0 && (i2 = y.h) > 0) {
            x17Var.j = i;
            x17Var.k = i2;
        }
        em0 em0Var = this.b;
        oic S3 = ni9.S3(em0Var, x17Var);
        if (S3 instanceof bkc) {
            ((bkc) S3).photo_id = photo.id;
        }
        ni9 ni9Var = this.c;
        ni9Var.k4.remove(x17Var);
        ni9Var.x4(em0Var);
        ni9Var.s3.onContentChanged();
    }

    @Override // nj9
    public final void h(float f) {
        this.a.f = f;
        em0 em0Var = this.b;
        ni9 ni9Var = this.c;
        View L1 = ni9Var.L1(em0Var);
        if (L1 instanceof ij9) {
            L1.requestLayout();
            L1.invalidate();
        }
        ni9Var.s3.onContentChanged();
    }

    @Override // nj9
    public final void j(dsb dsbVar) {
        x17 x17Var = this.a;
        x17Var.h = dsbVar;
        x17Var.a = (byte) 2;
        em0 em0Var = this.b;
        oic S3 = ni9.S3(em0Var, x17Var);
        if (S3 instanceof okc) {
            ((okc) S3).video_id = dsbVar.id;
        }
        ni9 ni9Var = this.c;
        ni9Var.k4.remove(x17Var);
        ni9Var.x4(em0Var);
        ni9Var.s3.onContentChanged();
    }

    @Override // nj9
    public final void g(dsb dsbVar) {
    }

    @Override // nj9
    public final void k(dsb dsbVar) {
    }
}
