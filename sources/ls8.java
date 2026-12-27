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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ls8 implements f13 {
    public final /* synthetic */ String a;
    public final /* synthetic */ sje b;
    public final /* synthetic */ t17 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public ls8(PhotoViewer photoViewer, String str, sje sjeVar, t17 t17Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = sjeVar;
        this.c = t17Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // f13
    public final void B(String str) {
        PhotoViewer photoViewer = this.n;
        yt8 yt8Var = photoViewer.d;
        if (yt8Var != null) {
            boolean Q = yt8Var.Q();
            t17 t17Var = this.c;
            if (Q) {
                if (photoViewer.n4 == null) {
                    return;
                }
                photoViewer.G7 = true;
                c();
                photoViewer.r5.p(this.a, this.b, str, null, false, photoViewer.n4.a(), null, null, photoViewer.u0(), t17Var.c, null, null);
                return;
            }
            photoViewer.G7 = true;
            c();
            t17Var.h = this.a;
            photoViewer.d.L(photoViewer.R4, this.b, this.d, this.e, this.f, this.h);
            e38.f(mfe.w0).m(e38.y3, Boolean.TRUE);
        }
    }

    @Override // f13
    public final vh7 D() {
        return null;
    }

    @Override // f13
    public final boolean E() {
        return this.n.H7 != null;
    }

    @Override // f13
    public final boolean G() {
        return false;
    }

    @Override // f13
    public final boolean H(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final String J(boolean z) {
        return null;
    }

    @Override // f13
    public final boolean L() {
        return false;
    }

    @Override // f13
    public final y66 N(ViewGroup viewGroup) {
        return null;
    }

    @Override // f13
    public final boolean Q() {
        return this.n.D7 != null;
    }

    @Override // f13
    public final boolean V(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final void W(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.u0(), this.c.c, null, null);
    }

    @Override // f13
    public final Boolean X(TLRPC.Document document) {
        return null;
    }

    @Override // f13
    public final boolean Z() {
        return true;
    }

    @Override // f13
    public final long a() {
        return this.n.G5;
    }

    @Override // f13
    public final boolean b() {
        return false;
    }

    public final void c() {
        h13 e = h13.e();
        ImageReceiver imageReceiver = e.A;
        t17 t17Var = this.c;
        if (t17Var.c != null) {
            try {
                new File(t17Var.c).delete();
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
            t17Var.c = null;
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
        TLRPC.PhotoSize W = nz5.W(createBitmap, photoViewer.f0(), 512.0f, 512.0f, 83);
        hk4.I(photoViewer.X);
        t17Var.c = hk4.M(W, null, true, true).toString();
    }

    @Override // f13
    public final boolean d() {
        return false;
    }

    @Override // f13
    public final TLRPC.TL_messageMediaPoll e() {
        return null;
    }

    @Override // f13
    public final boolean f(TLRPC.Document document) {
        return false;
    }

    @Override // f13
    public final boolean g() {
        return false;
    }

    @Override // f13
    public final TLRPC.PollAnswer h() {
        return null;
    }

    @Override // f13
    public final boolean k() {
        return true;
    }

    @Override // f13
    public final boolean m() {
        return false;
    }

    @Override // f13
    public final boolean n(int i) {
        return false;
    }

    @Override // f13
    public final void p(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.u0(), this.c.c, null, photoViewer.H7);
    }

    @Override // f13
    public final void q(CharSequence charSequence, String str, pw1 pw1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.u0(), this.c.c, pw1Var, null);
    }

    @Override // f13
    public final boolean s() {
        return true;
    }

    @Override // f13
    public final void y(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.G7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.D7, photoViewer.u0(), this.c.c, null, null);
    }

    @Override // f13
    public final boolean z() {
        yt8 yt8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        rx1 rx1Var = photoViewer.n4;
        if ((rx1Var == null || (chat = rx1Var.e) == null || yg2.t(chat)) && (yt8Var = photoViewer.d) != null) {
            return (yt8Var.Q() && photoViewer.n4 == null) ? false : true;
        }
        return false;
    }

    @Override // f13
    public final void R() {
    }

    @Override // f13
    public final void T() {
    }

    @Override // f13
    public final void v() {
    }

    @Override // f13
    public final void w() {
    }

    @Override // f13
    public final void F(TLRPC.Document document) {
    }

    @Override // f13
    public final void I(TLRPC.Document document) {
    }

    @Override // f13
    public final void K(TLRPC.Document document) {
    }

    @Override // f13
    public final void O(ppa ppaVar) {
    }

    @Override // f13
    public final void r(TLRPC.Document document) {
    }

    @Override // f13
    public final void u(TLRPC.Document document) {
    }

    @Override // f13
    public final void x(TLRPC.Document document) {
    }

    @Override // f13
    public final void P(Object obj, Object obj2) {
    }

    @Override // f13
    public final void U(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // f13
    public final void A(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // f13
    public final void o(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
