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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qs8 implements n13 {
    public final /* synthetic */ String a;
    public final /* synthetic */ n0d b;
    public final /* synthetic */ a27 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public qs8(PhotoViewer photoViewer, String str, n0d n0dVar, a27 a27Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = n0dVar;
        this.c = a27Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // n13
    public final void A(String str) {
        PhotoViewer photoViewer = this.n;
        cu8 cu8Var = photoViewer.d;
        if (cu8Var != null) {
            boolean Q = cu8Var.Q();
            a27 a27Var = this.c;
            if (Q) {
                if (photoViewer.n4 == null) {
                    return;
                }
                photoViewer.G7 = true;
                c();
                photoViewer.r5.p(this.a, this.b, str, null, false, photoViewer.n4.a(), null, null, photoViewer.t0(), a27Var.c, null, null);
                return;
            }
            photoViewer.G7 = true;
            c();
            a27Var.h = this.a;
            photoViewer.d.L(photoViewer.R4, this.b, this.d, this.e, this.f, this.h);
            j38.f(hwc.w0).m(j38.y3, Boolean.TRUE);
        }
    }

    @Override // n13
    public final fi7 B() {
        return null;
    }

    @Override // n13
    public final boolean D() {
        return this.n.H7 != null;
    }

    @Override // n13
    public final boolean F() {
        return false;
    }

    @Override // n13
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final String I(boolean z) {
        return null;
    }

    @Override // n13
    public final boolean M() {
        return false;
    }

    @Override // n13
    public final g76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // n13
    public final boolean Q() {
        return this.n.D7 != null;
    }

    @Override // n13
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final void V(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // n13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // n13
    public final boolean Y() {
        return true;
    }

    @Override // n13
    public final long a() {
        return this.n.G5;
    }

    @Override // n13
    public final boolean b() {
        return false;
    }

    public final void c() {
        p13 e = p13.e();
        ImageReceiver imageReceiver = e.A;
        a27 a27Var = this.c;
        if (a27Var.c != null) {
            try {
                new File(a27Var.c).delete();
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
            a27Var.c = null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        imageReceiver.setAlpha(1.0f);
        imageReceiver.h0(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        imageReceiver.g(canvas);
        if (e.C != null) {
            canvas.save();
            canvas.scale(createBitmap.getWidth() / e.C.getWidth(), createBitmap.getHeight() / e.C.getHeight());
            e.C.setAlpha(1.0f);
            Path path = new Path();
            path.rewind();
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = wz5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        ok4.I(photoViewer.X);
        a27Var.c = ok4.M(W, null, true, true).toString();
    }

    @Override // n13
    public final boolean d() {
        return false;
    }

    @Override // n13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // n13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // n13
    public final boolean h() {
        return false;
    }

    @Override // n13
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override // n13
    public final boolean l() {
        return true;
    }

    @Override // n13
    public final void m(CharSequence charSequence, String str, ww1 ww1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, ww1Var, null);
    }

    @Override // n13
    public final boolean n() {
        return false;
    }

    @Override // n13
    public final boolean o(int i) {
        return false;
    }

    @Override // n13
    public final void q(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.H7);
    }

    @Override // n13
    public final boolean s() {
        return true;
    }

    @Override // n13
    public final void x(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.D7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // n13
    public final boolean y() {
        cu8 cu8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        yx1 yx1Var = photoViewer.n4;
        if ((yx1Var == null || (chat = yx1Var.e) == null || hh2.t(chat)) && (cu8Var = photoViewer.d) != null) {
            return (cu8Var.Q() && photoViewer.n4 == null) ? false : true;
        }
        return false;
    }

    @Override // n13
    public final void R() {
    }

    @Override // n13
    public final void S() {
    }

    @Override // n13
    public final void u() {
    }

    @Override // n13
    public final void v() {
    }

    @Override // n13
    public final void E(TLRPC.Document document) {
    }

    @Override // n13
    public final void H(TLRPC.Document document) {
    }

    @Override // n13
    public final void K(TLRPC.Document document) {
    }

    @Override // n13
    public final void O(xpa xpaVar) {
    }

    @Override // n13
    public final void r(TLRPC.Document document) {
    }

    @Override // n13
    public final void t(TLRPC.Document document) {
    }

    @Override // n13
    public final void w(TLRPC.Document document) {
    }

    @Override // n13
    public final void P(Object obj, Object obj2) {
    }

    @Override // n13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // n13
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // n13
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
