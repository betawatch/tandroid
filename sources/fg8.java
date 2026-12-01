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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fg8 implements tx2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ vjc b;
    public final /* synthetic */ rr6 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public fg8(PhotoViewer photoViewer, String str, vjc vjcVar, rr6 rr6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = vjcVar;
        this.c = rr6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // tx2
    public final boolean A() {
        return false;
    }

    @Override // tx2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final String D(boolean z) {
        return null;
    }

    @Override // tx2
    public final void E(CharSequence charSequence, String str, gy1 gy1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        v();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, gy1Var, null);
    }

    @Override // tx2
    public final boolean H() {
        return false;
    }

    @Override // tx2
    public final hx5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // tx2
    public final boolean M() {
        return this.n.z7 != null;
    }

    @Override // tx2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final void S(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        v();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // tx2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // tx2
    public final boolean U() {
        return true;
    }

    @Override // tx2
    public final long a() {
        return this.n.D5;
    }

    @Override // tx2
    public final boolean b() {
        return false;
    }

    @Override // tx2
    public final boolean c() {
        return false;
    }

    @Override // tx2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // tx2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // tx2
    public final boolean f() {
        return false;
    }

    @Override // tx2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // tx2
    public final boolean h() {
        return true;
    }

    @Override // tx2
    public final boolean i() {
        return false;
    }

    @Override // tx2
    public final boolean j(int i) {
        return false;
    }

    @Override // tx2
    public final void l(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        v();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.D7);
    }

    @Override // tx2
    public final boolean n() {
        return true;
    }

    @Override // tx2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        v();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.z7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // tx2
    public final boolean t() {
        rh8 rh8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        ov1 ov1Var = photoViewer.k4;
        if ((ov1Var == null || (chat = ov1Var.e) == null || ae2.t(chat)) && (rh8Var = photoViewer.d) != null) {
            return (rh8Var.Q() && photoViewer.k4 == null) ? false : true;
        }
        return false;
    }

    public final void v() {
        vx2 e = vx2.e();
        ImageReceiver imageReceiver = e.A;
        rr6 rr6Var = this.c;
        if (rr6Var.c != null) {
            try {
                new File(rr6Var.c).delete();
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
            rr6Var.c = null;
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
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize V = hq5.V(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        ud4.H(photoViewer.U);
        rr6Var.c = ud4.L(V, null, true, true).toString();
    }

    @Override // tx2
    public final void w(String str) {
        PhotoViewer photoViewer = this.n;
        rh8 rh8Var = photoViewer.d;
        if (rh8Var != null) {
            boolean Q = rh8Var.Q();
            rr6 rr6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.C7 = true;
                v();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), rr6Var.c, null, null);
                return;
            }
            photoViewer.C7 = true;
            v();
            rr6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            or7.f(dgc.t0).m(or7.t3, Boolean.TRUE);
        }
    }

    @Override // tx2
    public final z77 x() {
        return null;
    }

    @Override // tx2
    public final boolean y() {
        return this.n.D7 != null;
    }

    @Override // tx2
    public final void N() {
    }

    @Override // tx2
    public final void P() {
    }

    @Override // tx2
    public final void p() {
    }

    @Override // tx2
    public final void q() {
    }

    @Override // tx2
    public final void C(TLRPC.Document document) {
    }

    @Override // tx2
    public final void F(TLRPC.Document document) {
    }

    @Override // tx2
    public final void K(hca hcaVar) {
    }

    @Override // tx2
    public final void m(TLRPC.Document document) {
    }

    @Override // tx2
    public final void o(TLRPC.Document document) {
    }

    @Override // tx2
    public final void r(TLRPC.Document document) {
    }

    @Override // tx2
    public final void z(TLRPC.Document document) {
    }

    @Override // tx2
    public final void L(Object obj, Object obj2) {
    }

    @Override // tx2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // tx2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // tx2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
