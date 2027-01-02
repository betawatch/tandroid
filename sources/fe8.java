// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fe8 implements yv2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ bmf b;
    public final /* synthetic */ vp6 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public fe8(PhotoViewer photoViewer, String str, bmf bmfVar, vp6 vp6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = bmfVar;
        this.c = vp6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // yv2
    public final boolean E1(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final Boolean F(dsb dsbVar) {
        return null;
    }

    @Override // yv2
    public final boolean J1() {
        return false;
    }

    @Override // yv2
    public final boolean K() {
        return false;
    }

    @Override // yv2
    public final boolean M0(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final boolean N0() {
        qf8 qf8Var;
        jlb jlbVar;
        PhotoViewer photoViewer = this.n;
        ku1 ku1Var = photoViewer.n4;
        if ((ku1Var == null || (jlbVar = ku1Var.e) == null || lc2.t(jlbVar)) && (qf8Var = photoViewer.d) != null) {
            return (qf8Var.Q() && photoViewer.n4 == null) ? false : true;
        }
        return false;
    }

    @Override // yv2
    public final uv5 N1(ViewGroup viewGroup) {
        return null;
    }

    @Override // yv2
    public final boolean Q(int i) {
        return false;
    }

    @Override // yv2
    public final void R2(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.u0(), this.c.c, null, null);
    }

    @Override // yv2
    public final void V0(String str) {
        PhotoViewer photoViewer = this.n;
        qf8 qf8Var = photoViewer.d;
        if (qf8Var != null) {
            boolean Q = qf8Var.Q();
            vp6 vp6Var = this.c;
            if (Q) {
                if (photoViewer.n4 == null) {
                    return;
                }
                photoViewer.K7 = true;
                c();
                photoViewer.r5.p(this.a, this.b, str, null, false, photoViewer.n4.a(), null, null, photoViewer.u0(), vp6Var.c, null, null);
                return;
            }
            photoViewer.K7 = true;
            c();
            vp6Var.h = this.a;
            photoViewer.d.L(photoViewer.R4, this.b, this.d, this.e, this.f, this.h);
            jq7.f(yhf.w0).m(jq7.y3, Boolean.TRUE);
        }
    }

    @Override // yv2
    public final void Y(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.u0(), this.c.c, null, photoViewer.L7);
    }

    @Override // yv2
    public final long a() {
        return this.n.G5;
    }

    @Override // yv2
    public final boolean b() {
        return false;
    }

    @Override // yv2
    public final n57 b1() {
        return null;
    }

    @Override // yv2
    public final boolean b3() {
        return true;
    }

    public final void c() {
        aw2 e = aw2.e();
        ImageReceiver imageReceiver = e.A;
        vp6 vp6Var = this.c;
        if (vp6Var.c != null) {
            try {
                new File(vp6Var.c).delete();
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
            vp6Var.c = null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        imageReceiver.setAlpha(1.0f);
        imageReceiver.g0(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        imageReceiver.g(canvas);
        if (e.C != null) {
            canvas.save();
            canvas.scale(createBitmap.getWidth() / e.C.getWidth(), createBitmap.getHeight() / e.C.getHeight());
            e.C.setAlpha(1.0f);
            Path path = new Path();
            path.rewind();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.n;
        qnc X = uo5.X(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        sc4.I(photoViewer.X);
        vp6Var.c = sc4.M(X, null, true, true).toString();
    }

    @Override // yv2
    public final boolean c1() {
        return this.n.L7 != null;
    }

    @Override // yv2
    public final boolean f() {
        return false;
    }

    @Override // yv2
    public final boolean f0() {
        return true;
    }

    @Override // yv2
    public final boolean f2() {
        return this.n.H7 != null;
    }

    @Override // yv2
    public final boolean g1() {
        return false;
    }

    @Override // yv2
    public final void l2(CharSequence charSequence, String str, aw1 aw1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.u0(), this.c.c, aw1Var, null);
    }

    @Override // yv2
    public final void m1(uzc uzcVar, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, uzcVar, photoViewer.H7, photoViewer.u0(), this.c.c, null, null);
    }

    @Override // yv2
    public final bfc r() {
        return null;
    }

    @Override // yv2
    public final boolean t() {
        return false;
    }

    @Override // yv2
    public final boolean t0(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final boc u() {
        return null;
    }

    @Override // yv2
    public final String w1(boolean z) {
        return null;
    }

    @Override // yv2
    public final boolean y() {
        return true;
    }

    @Override // yv2
    public final void C2() {
    }

    @Override // yv2
    public final void l0() {
    }

    @Override // yv2
    public final void m2() {
    }

    @Override // yv2
    public final void o0() {
    }

    @Override // yv2
    public final void C(dsb dsbVar) {
    }

    @Override // yv2
    public final void S1(o6a o6aVar) {
    }

    @Override // yv2
    public final void T(dsb dsbVar) {
    }

    @Override // yv2
    public final void W(dsb dsbVar) {
    }

    @Override // yv2
    public final void n2(dsb dsbVar) {
    }

    @Override // yv2
    public final void v(dsb dsbVar) {
    }

    @Override // yv2
    public final void y2(dsb dsbVar) {
    }

    @Override // yv2
    public final void X(a5c a5cVar, boolean z) {
    }

    @Override // yv2
    public final void Z1(Object obj, Object obj2) {
    }

    @Override // yv2
    public final void Q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // yv2
    public final void U(dsb dsbVar, String str, Object obj, boolean z, int i, int i2) {
    }
}
