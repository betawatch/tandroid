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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qr8 implements l13 {
    public final /* synthetic */ String a;
    public final /* synthetic */ bzc b;
    public final /* synthetic */ l17 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public qr8(PhotoViewer photoViewer, String str, bzc bzcVar, l17 l17Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = bzcVar;
        this.c = l17Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // l13
    public final void A(String str) {
        PhotoViewer photoViewer = this.n;
        ct8 ct8Var = photoViewer.d;
        if (ct8Var != null) {
            boolean Q = ct8Var.Q();
            l17 l17Var = this.c;
            if (Q) {
                if (photoViewer.n4 == null) {
                    return;
                }
                photoViewer.G7 = true;
                c();
                photoViewer.r5.p(this.a, this.b, str, null, false, photoViewer.n4.a(), null, null, photoViewer.t0(), l17Var.c, null, null);
                return;
            }
            photoViewer.G7 = true;
            c();
            l17Var.h = this.a;
            photoViewer.d.L(photoViewer.R4, this.b, this.d, this.e, this.f, this.h);
            v28.f(yuc.w0).m(v28.y3, Boolean.TRUE);
        }
    }

    @Override // l13
    public final qh7 B() {
        return null;
    }

    @Override // l13
    public final boolean D() {
        return this.n.H7 != null;
    }

    @Override // l13
    public final boolean F() {
        return false;
    }

    @Override // l13
    public final boolean G(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final String I(boolean z) {
        return null;
    }

    @Override // l13
    public final boolean M() {
        return false;
    }

    @Override // l13
    public final d76 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // l13
    public final boolean Q() {
        return this.n.D7 != null;
    }

    @Override // l13
    public final boolean U(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final void V(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // l13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // l13
    public final boolean Z() {
        return true;
    }

    @Override // l13
    public final long a() {
        return this.n.G5;
    }

    @Override // l13
    public final boolean b() {
        return false;
    }

    public final void c() {
        n13 e = n13.e();
        ImageReceiver imageReceiver = e.A;
        l17 l17Var = this.c;
        if (l17Var.c != null) {
            try {
                new File(l17Var.c).delete();
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
            l17Var.c = null;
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
        TLRPC.PhotoSize W = sz5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        mk4.I(photoViewer.X);
        l17Var.c = mk4.M(W, null, true, true).toString();
    }

    @Override // l13
    public final boolean d() {
        return false;
    }

    @Override // l13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // l13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // l13
    public final boolean h() {
        return false;
    }

    @Override // l13
    public final TLRPC.PollAnswer j() {
        return null;
    }

    @Override // l13
    public final boolean l() {
        return true;
    }

    @Override // l13
    public final void m(CharSequence charSequence, String str, uw1 uw1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, uw1Var, null);
    }

    @Override // l13
    public final boolean n() {
        return false;
    }

    @Override // l13
    public final boolean o(int i) {
        return false;
    }

    @Override // l13
    public final void q(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.H7);
    }

    @Override // l13
    public final boolean s() {
        return true;
    }

    @Override // l13
    public final void x(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.D7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // l13
    public final boolean y() {
        ct8 ct8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        wx1 wx1Var = photoViewer.n4;
        if ((wx1Var == null || (chat = wx1Var.e) == null || fh2.t(chat)) && (ct8Var = photoViewer.d) != null) {
            return (ct8Var.Q() && photoViewer.n4 == null) ? false : true;
        }
        return false;
    }

    @Override // l13
    public final void R() {
    }

    @Override // l13
    public final void S() {
    }

    @Override // l13
    public final void u() {
    }

    @Override // l13
    public final void v() {
    }

    @Override // l13
    public final void E(TLRPC.Document document) {
    }

    @Override // l13
    public final void H(TLRPC.Document document) {
    }

    @Override // l13
    public final void K(TLRPC.Document document) {
    }

    @Override // l13
    public final void O(xoa xoaVar) {
    }

    @Override // l13
    public final void r(TLRPC.Document document) {
    }

    @Override // l13
    public final void t(TLRPC.Document document) {
    }

    @Override // l13
    public final void w(TLRPC.Document document) {
    }

    @Override // l13
    public final void P(Object obj, Object obj2) {
    }

    @Override // l13
    public final void T(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // l13
    public final void z(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // l13
    public final void p(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
