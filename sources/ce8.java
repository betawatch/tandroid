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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ce8 implements vx2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ qhc b;
    public final /* synthetic */ lq6 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public ce8(PhotoViewer photoViewer, String str, qhc qhcVar, lq6 lq6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = qhcVar;
        this.c = lq6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // vx2
    public final boolean B() {
        return false;
    }

    @Override // vx2
    public final boolean D(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final String F(boolean z) {
        return null;
    }

    @Override // vx2
    public final boolean I() {
        return false;
    }

    @Override // vx2
    public final bw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // vx2
    public final boolean M() {
        return this.n.z7 != null;
    }

    @Override // vx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final void S(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        s();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // vx2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // vx2
    public final boolean U() {
        return true;
    }

    @Override // vx2
    public final long a() {
        return this.n.D5;
    }

    @Override // vx2
    public final boolean b() {
        return false;
    }

    @Override // vx2
    public final boolean c() {
        return false;
    }

    @Override // vx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // vx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // vx2
    public final boolean f() {
        return false;
    }

    @Override // vx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // vx2
    public final boolean h() {
        return true;
    }

    @Override // vx2
    public final boolean i() {
        return false;
    }

    @Override // vx2
    public final boolean j(int i) {
        return false;
    }

    @Override // vx2
    public final void l(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        s();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.D7);
    }

    @Override // vx2
    public final void m(CharSequence charSequence, String str, ox1 ox1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        s();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, ox1Var, null);
    }

    @Override // vx2
    public final boolean o() {
        return true;
    }

    public final void s() {
        xx2 e = xx2.e();
        ImageReceiver imageReceiver = e.A;
        lq6 lq6Var = this.c;
        if (lq6Var.c != null) {
            try {
                new File(lq6Var.c).delete();
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
            lq6Var.c = null;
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
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize V = dp5.V(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        ad4.G(photoViewer.U);
        lq6Var.c = ad4.J(V, null, true, true).toString();
    }

    @Override // vx2
    public final void u(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        s();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.z7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // vx2
    public final boolean v() {
        of8 of8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        zv1 zv1Var = photoViewer.k4;
        if ((zv1Var == null || (chat = zv1Var.e) == null || de2.t(chat)) && (of8Var = photoViewer.d) != null) {
            return (of8Var.Q() && photoViewer.k4 == null) ? false : true;
        }
        return false;
    }

    @Override // vx2
    public final void x(String str) {
        PhotoViewer photoViewer = this.n;
        of8 of8Var = photoViewer.d;
        if (of8Var != null) {
            boolean Q = of8Var.Q();
            lq6 lq6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.C7 = true;
                s();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), lq6Var.c, null, null);
                return;
            }
            photoViewer.C7 = true;
            s();
            lq6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            op7.f(aec.t0).m(op7.t3, Boolean.TRUE);
        }
    }

    @Override // vx2
    public final s67 y() {
        return null;
    }

    @Override // vx2
    public final boolean z() {
        return this.n.D7 != null;
    }

    @Override // vx2
    public final void N() {
    }

    @Override // vx2
    public final void P() {
    }

    @Override // vx2
    public final void q() {
    }

    @Override // vx2
    public final void r() {
    }

    @Override // vx2
    public final void A(TLRPC.Document document) {
    }

    @Override // vx2
    public final void E(TLRPC.Document document) {
    }

    @Override // vx2
    public final void H(TLRPC.Document document) {
    }

    @Override // vx2
    public final void K(caa caaVar) {
    }

    @Override // vx2
    public final void n(TLRPC.Document document) {
    }

    @Override // vx2
    public final void p(TLRPC.Document document) {
    }

    @Override // vx2
    public final void t(TLRPC.Document document) {
    }

    @Override // vx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // vx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // vx2
    public final void w(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // vx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
