// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jk8 implements gz2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ xoc b;
    public final /* synthetic */ tu6 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public jk8(PhotoViewer photoViewer, String str, xoc xocVar, tu6 tu6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = xocVar;
        this.c = tu6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // gz2
    public final boolean A() {
        return false;
    }

    @Override // gz2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final String D(boolean z) {
        return null;
    }

    @Override // gz2
    public final boolean F() {
        return false;
    }

    @Override // gz2
    public final s06 G(ViewGroup viewGroup) {
        return null;
    }

    public final void H() {
        iz2 e = iz2.e();
        ImageReceiver imageReceiver = e.A;
        tu6 tu6Var = this.c;
        if (tu6Var.c != null) {
            try {
                new File(tu6Var.c).delete();
            } catch (Exception e2) {
                bg4.g(e2, true);
            }
            tu6Var.c = null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        imageReceiver.setAlpha(1.0f);
        imageReceiver.i0(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        imageReceiver.h(canvas, null);
        if (e.C != null) {
            canvas.save();
            canvas.scale(createBitmap.getWidth() / e.C.getWidth(), createBitmap.getHeight() / e.C.getHeight());
            e.C.setAlpha(1.0f);
            Path path = new Path();
            path.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = rt5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        wf4.H(photoViewer.U);
        tu6Var.c = wf4.L(W, null, true, true).toString();
    }

    @Override // gz2
    public final boolean L() {
        return this.n.A7 != null;
    }

    @Override // gz2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final void R(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        H();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // gz2
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override // gz2
    public final boolean T() {
        return true;
    }

    @Override // gz2
    public final long a() {
        return this.n.D5;
    }

    @Override // gz2
    public final boolean b() {
        return false;
    }

    @Override // gz2
    public final boolean c() {
        return false;
    }

    @Override // gz2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // gz2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // gz2
    public final boolean f() {
        return false;
    }

    @Override // gz2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // gz2
    public final boolean h() {
        return true;
    }

    @Override // gz2
    public final void i(CharSequence charSequence, String str, ux1 ux1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        H();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, ux1Var, null);
    }

    @Override // gz2
    public final boolean j() {
        return false;
    }

    @Override // gz2
    public final boolean k(int i) {
        return false;
    }

    @Override // gz2
    public final void m(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        H();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.E7);
    }

    @Override // gz2
    public final boolean o() {
        return true;
    }

    @Override // gz2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        H();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.A7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // gz2
    public final boolean u() {
        xl8 xl8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        gw1 gw1Var = photoViewer.k4;
        if ((gw1Var == null || (chat = gw1Var.e) == null || bf2.t(chat)) && (xl8Var = photoViewer.d) != null) {
            return (xl8Var.Q() && photoViewer.k4 == null) ? false : true;
        }
        return false;
    }

    @Override // gz2
    public final void w(String str) {
        PhotoViewer photoViewer = this.n;
        xl8 xl8Var = photoViewer.d;
        if (xl8Var != null) {
            boolean Q = xl8Var.Q();
            tu6 tu6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.D7 = true;
                H();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), tu6Var.c, null, null);
                return;
            }
            photoViewer.D7 = true;
            H();
            tu6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            rv7.f(dlc.t0).m(rv7.v3, Boolean.TRUE);
        }
    }

    @Override // gz2
    public final ab7 x() {
        return null;
    }

    @Override // gz2
    public final boolean y() {
        return this.n.E7 != null;
    }

    @Override // gz2
    public final void C(TLRPC.Document document) {
    }

    @Override // gz2
    public final void E(TLRPC.Document document) {
    }

    @Override // gz2
    public final void J(jga jgaVar) {
    }

    @Override // gz2
    public final void M() {
    }

    @Override // gz2
    public final void O() {
    }

    @Override // gz2
    public final void n(TLRPC.Document document) {
    }

    @Override // gz2
    public final void p(TLRPC.Document document) {
    }

    @Override // gz2
    public final void q() {
    }

    @Override // gz2
    public final void r() {
    }

    @Override // gz2
    public final void s(TLRPC.Document document) {
    }

    @Override // gz2
    public final void z(TLRPC.Document document) {
    }

    @Override // gz2
    public final void K(Object obj, Object obj2) {
    }

    @Override // gz2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // gz2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // gz2
    public final void l(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
