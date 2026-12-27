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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lr8 implements e13 {
    public final /* synthetic */ String a;
    public final /* synthetic */ die b;
    public final /* synthetic */ f17 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public lr8(PhotoViewer photoViewer, String str, die dieVar, f17 f17Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = dieVar;
        this.c = f17Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // e13
    public final void B(String str) {
        PhotoViewer photoViewer = this.n;
        ys8 ys8Var = photoViewer.d;
        if (ys8Var != null) {
            boolean Q = ys8Var.Q();
            f17 f17Var = this.c;
            if (Q) {
                if (photoViewer.n4 == null) {
                    return;
                }
                photoViewer.G7 = true;
                c();
                photoViewer.r5.p(this.a, this.b, str, null, false, photoViewer.n4.a(), null, null, photoViewer.u0(), f17Var.c, null, null);
                return;
            }
            photoViewer.G7 = true;
            c();
            f17Var.h = this.a;
            photoViewer.d.L(photoViewer.R4, this.b, this.d, this.e, this.f, this.h);
            q28.f(aee.w0).m(q28.y3, Boolean.TRUE);
        }
    }

    @Override // e13
    public final hh7 D() {
        return null;
    }

    @Override // e13
    public final boolean E() {
        return this.n.H7 != null;
    }

    @Override // e13
    public final boolean G() {
        return false;
    }

    @Override // e13
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final String J(boolean z) {
        return null;
    }

    @Override // e13
    public final boolean L() {
        return false;
    }

    @Override // e13
    public final w66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // e13
    public final boolean Q() {
        return this.n.D7 != null;
    }

    @Override // e13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final void W(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.u0(), this.c.c, null, null);
    }

    @Override // e13
    public final Boolean Y(TLRPC.Document document) {
        return null;
    }

    @Override // e13
    public final boolean Z() {
        return true;
    }

    @Override // e13
    public final long a() {
        return this.n.G5;
    }

    @Override // e13
    public final boolean b() {
        return false;
    }

    public final void c() {
        g13 e = g13.e();
        ImageReceiver imageReceiver = e.A;
        f17 f17Var = this.c;
        if (f17Var.c != null) {
            try {
                new File(f17Var.c).delete();
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
            f17Var.c = null;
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
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = lz5.W(createBitmap, photoViewer.f0(), 512.0f, 512.0f, 83);
        gk4.I(photoViewer.X);
        f17Var.c = gk4.M(W, null, true, true).toString();
    }

    @Override // e13
    public final boolean d() {
        return false;
    }

    @Override // e13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // e13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // e13
    public final boolean g() {
        return false;
    }

    @Override // e13
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override // e13
    public final boolean k() {
        return true;
    }

    @Override // e13
    public final boolean m() {
        return false;
    }

    @Override // e13
    public final boolean n(int i) {
        return false;
    }

    @Override // e13
    public final void p(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.u0(), this.c.c, null, photoViewer.H7);
    }

    @Override // e13
    public final void q(CharSequence charSequence, String str, ow1 ow1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.u0(), this.c.c, ow1Var, null);
    }

    @Override // e13
    public final boolean s() {
        return true;
    }

    @Override // e13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.D7, photoViewer.u0(), this.c.c, null, null);
    }

    @Override // e13
    public final boolean z() {
        ys8 ys8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        qx1 qx1Var = photoViewer.n4;
        if ((qx1Var == null || (chat = qx1Var.e) == null || xg2.t(chat)) && (ys8Var = photoViewer.d) != null) {
            return (ys8Var.Q() && photoViewer.n4 == null) ? false : true;
        }
        return false;
    }

    @Override // e13
    public final void R() {
    }

    @Override // e13
    public final void T() {
    }

    @Override // e13
    public final void v() {
    }

    @Override // e13
    public final void w() {
    }

    @Override // e13
    public final void F(TLRPC.Document document) {
    }

    @Override // e13
    public final void I(TLRPC.Document document) {
    }

    @Override // e13
    public final void K(TLRPC.Document document) {
    }

    @Override // e13
    public final void O(qoa qoaVar) {
    }

    @Override // e13
    public final void r(TLRPC.Document document) {
    }

    @Override // e13
    public final void u(TLRPC.Document document) {
    }

    @Override // e13
    public final void x(TLRPC.Document document) {
    }

    @Override // e13
    public final void P(Object obj, Object obj2) {
    }

    @Override // e13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // e13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // e13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
