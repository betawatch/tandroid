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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fj8 implements ty2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ wmc b;
    public final /* synthetic */ vt6 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public fj8(PhotoViewer photoViewer, String str, wmc wmcVar, vt6 vt6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = wmcVar;
        this.c = vt6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    public final void A() {
        vy2 e = vy2.e();
        ImageReceiver imageReceiver = e.A;
        vt6 vt6Var = this.c;
        if (vt6Var.c != null) {
            try {
                new File(vt6Var.c).delete();
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
            vt6Var.c = null;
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
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = us5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        gf4.H(photoViewer.U);
        vt6Var.c = gf4.L(W, null, true, true).toString();
    }

    @Override // ty2
    public final boolean B() {
        return false;
    }

    @Override // ty2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final String E(boolean z) {
        return null;
    }

    @Override // ty2
    public final boolean H() {
        return false;
    }

    @Override // ty2
    public final uz5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ty2
    public final boolean M() {
        return this.n.A7 != null;
    }

    @Override // ty2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final void S(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        A();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // ty2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ty2
    public final boolean U() {
        return true;
    }

    @Override // ty2
    public final long a() {
        return this.n.D5;
    }

    @Override // ty2
    public final boolean b() {
        return false;
    }

    @Override // ty2
    public final boolean c() {
        return false;
    }

    @Override // ty2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ty2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ty2
    public final boolean f() {
        return false;
    }

    @Override // ty2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ty2
    public final boolean h() {
        return true;
    }

    @Override // ty2
    public final boolean i() {
        return false;
    }

    @Override // ty2
    public final boolean j(int i) {
        return false;
    }

    @Override // ty2
    public final void l(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        A();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.E7);
    }

    @Override // ty2
    public final boolean n() {
        return true;
    }

    @Override // ty2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        A();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.A7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // ty2
    public final boolean t() {
        uk8 uk8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        hw1 hw1Var = photoViewer.k4;
        if ((hw1Var == null || (chat = hw1Var.e) == null || ve2.t(chat)) && (uk8Var = photoViewer.d) != null) {
            return (uk8Var.Q() && photoViewer.k4 == null) ? false : true;
        }
        return false;
    }

    @Override // ty2
    public final void v(String str) {
        PhotoViewer photoViewer = this.n;
        uk8 uk8Var = photoViewer.d;
        if (uk8Var != null) {
            boolean Q = uk8Var.Q();
            vt6 vt6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.D7 = true;
                A();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), vt6Var.c, null, null);
                return;
            }
            photoViewer.D7 = true;
            A();
            vt6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            ru7.f(djc.t0).m(ru7.v3, Boolean.TRUE);
        }
    }

    @Override // ty2
    public final void w(CharSequence charSequence, String str, tx1 tx1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.D7 = true;
        A();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, tx1Var, null);
    }

    @Override // ty2
    public final ca7 x() {
        return null;
    }

    @Override // ty2
    public final boolean y() {
        return this.n.E7 != null;
    }

    @Override // ty2
    public final void D(TLRPC.Document document) {
    }

    @Override // ty2
    public final void G(TLRPC.Document document) {
    }

    @Override // ty2
    public final void J(bfa bfaVar) {
    }

    @Override // ty2
    public final void N() {
    }

    @Override // ty2
    public final void P() {
    }

    @Override // ty2
    public final void m(TLRPC.Document document) {
    }

    @Override // ty2
    public final void o(TLRPC.Document document) {
    }

    @Override // ty2
    public final void p() {
    }

    @Override // ty2
    public final void q() {
    }

    @Override // ty2
    public final void r(TLRPC.Document document) {
    }

    @Override // ty2
    public final void z(TLRPC.Document document) {
    }

    @Override // ty2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ty2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ty2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ty2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
