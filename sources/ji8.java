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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ji8 implements ry2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ lmc b;
    public final /* synthetic */ ct6 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public ji8(PhotoViewer photoViewer, String str, lmc lmcVar, ct6 ct6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = lmcVar;
        this.c = ct6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // ry2
    public final boolean A(TLRPC.Document document) {
        return false;
    }

    public final void C() {
        ty2 e = ty2.e();
        ImageReceiver imageReceiver = e.A;
        ct6 ct6Var = this.c;
        if (ct6Var.c != null) {
            try {
                new File(ct6Var.c).delete();
            } catch (Exception e2) {
                if4.g(e2, true);
            }
            ct6Var.c = null;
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
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = rr5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        df4.H(photoViewer.U);
        ct6Var.c = df4.L(W, null, true, true).toString();
    }

    @Override // ry2
    public final String D(boolean z) {
        return null;
    }

    @Override // ry2
    public final void E(CharSequence charSequence, String str, yy1 yy1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, yy1Var, null);
    }

    @Override // ry2
    public final boolean H() {
        return false;
    }

    @Override // ry2
    public final sy5 I(ViewGroup viewGroup) {
        return null;
    }

    @Override // ry2
    public final boolean M() {
        return this.n.z7 != null;
    }

    @Override // ry2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final void S(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // ry2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ry2
    public final boolean U() {
        return true;
    }

    @Override // ry2
    public final long a() {
        return this.n.D5;
    }

    @Override // ry2
    public final boolean b() {
        return false;
    }

    @Override // ry2
    public final boolean c() {
        return false;
    }

    @Override // ry2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ry2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ry2
    public final boolean f() {
        return false;
    }

    @Override // ry2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ry2
    public final boolean h() {
        return true;
    }

    @Override // ry2
    public final boolean i() {
        return false;
    }

    @Override // ry2
    public final boolean j(int i) {
        return false;
    }

    @Override // ry2
    public final void l(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.D7);
    }

    @Override // ry2
    public final boolean n() {
        return true;
    }

    @Override // ry2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        C();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.z7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // ry2
    public final boolean t() {
        wj8 wj8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        gw1 gw1Var = photoViewer.k4;
        if ((gw1Var == null || (chat = gw1Var.e) == null || se2.t(chat)) && (wj8Var = photoViewer.d) != null) {
            return (wj8Var.Q() && photoViewer.k4 == null) ? false : true;
        }
        return false;
    }

    @Override // ry2
    public final void v(String str) {
        PhotoViewer photoViewer = this.n;
        wj8 wj8Var = photoViewer.d;
        if (wj8Var != null) {
            boolean Q = wj8Var.Q();
            ct6 ct6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.C7 = true;
                C();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), ct6Var.c, null, null);
                return;
            }
            photoViewer.C7 = true;
            C();
            ct6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            yt7.f(uic.t0).m(yt7.v3, Boolean.TRUE);
        }
    }

    @Override // ry2
    public final k97 w() {
        return null;
    }

    @Override // ry2
    public final boolean x() {
        return this.n.D7 != null;
    }

    @Override // ry2
    public final boolean z() {
        return false;
    }

    @Override // ry2
    public final void B(TLRPC.Document document) {
    }

    @Override // ry2
    public final void G(TLRPC.Document document) {
    }

    @Override // ry2
    public final void J(oea oeaVar) {
    }

    @Override // ry2
    public final void N() {
    }

    @Override // ry2
    public final void P() {
    }

    @Override // ry2
    public final void m(TLRPC.Document document) {
    }

    @Override // ry2
    public final void o(TLRPC.Document document) {
    }

    @Override // ry2
    public final void p() {
    }

    @Override // ry2
    public final void q() {
    }

    @Override // ry2
    public final void r(TLRPC.Document document) {
    }

    @Override // ry2
    public final void y(TLRPC.Document document) {
    }

    @Override // ry2
    public final void K(Object obj, Object obj2) {
    }

    @Override // ry2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ry2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ry2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
