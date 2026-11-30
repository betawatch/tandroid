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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class af8 implements ax2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ nic b;
    public final /* synthetic */ uq6 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public af8(PhotoViewer photoViewer, String str, nic nicVar, uq6 uq6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = nicVar;
        this.c = uq6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // ax2
    public final boolean A() {
        return false;
    }

    @Override // ax2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final String E(boolean z) {
        return null;
    }

    @Override // ax2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        s();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, ux1Var, null);
    }

    @Override // ax2
    public final boolean H() {
        return false;
    }

    @Override // ax2
    public final jw5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ax2
    public final boolean M() {
        return this.n.z7 != null;
    }

    @Override // ax2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final void S(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        s();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // ax2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ax2
    public final boolean U() {
        return true;
    }

    @Override // ax2
    public final long a() {
        return this.n.D5;
    }

    @Override // ax2
    public final boolean b() {
        return false;
    }

    @Override // ax2
    public final boolean c() {
        return false;
    }

    @Override // ax2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ax2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ax2
    public final boolean f() {
        return false;
    }

    @Override // ax2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ax2
    public final boolean h() {
        return true;
    }

    @Override // ax2
    public final boolean i() {
        return false;
    }

    @Override // ax2
    public final boolean j(int i) {
        return false;
    }

    @Override // ax2
    public final void l(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        s();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.D7);
    }

    @Override // ax2
    public final boolean n() {
        return true;
    }

    public final void s() {
        cx2 e = cx2.e();
        ImageReceiver imageReceiver = e.A;
        uq6 uq6Var = this.c;
        if (uq6Var.c != null) {
            try {
                new File(uq6Var.c).delete();
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
            uq6Var.c = null;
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
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize V = lp5.V(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        zc4.H(photoViewer.U);
        uq6Var.c = zc4.K(V, null, true, true).toString();
    }

    @Override // ax2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        s();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.z7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // ax2
    public final boolean u() {
        mg8 mg8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        cv1 cv1Var = photoViewer.k4;
        if ((cv1Var == null || (chat = cv1Var.e) == null || gd2.t(chat)) && (mg8Var = photoViewer.d) != null) {
            return (mg8Var.Q() && photoViewer.k4 == null) ? false : true;
        }
        return false;
    }

    @Override // ax2
    public final void w(String str) {
        PhotoViewer photoViewer = this.n;
        mg8 mg8Var = photoViewer.d;
        if (mg8Var != null) {
            boolean Q = mg8Var.Q();
            uq6 uq6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.C7 = true;
                s();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), uq6Var.c, null, null);
                return;
            }
            photoViewer.C7 = true;
            s();
            uq6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            lq7.f(wec.t0).m(lq7.t3, Boolean.TRUE);
        }
    }

    @Override // ax2
    public final a77 x() {
        return null;
    }

    @Override // ax2
    public final boolean y() {
        return this.n.D7 != null;
    }

    @Override // ax2
    public final void D(TLRPC.Document document) {
    }

    @Override // ax2
    public final void G(TLRPC.Document document) {
    }

    @Override // ax2
    public final void K(dba dbaVar) {
    }

    @Override // ax2
    public final void N() {
    }

    @Override // ax2
    public final void O() {
    }

    @Override // ax2
    public final void m(TLRPC.Document document) {
    }

    @Override // ax2
    public final void o(TLRPC.Document document) {
    }

    @Override // ax2
    public final void p() {
    }

    @Override // ax2
    public final void q() {
    }

    @Override // ax2
    public final void r(TLRPC.Document document) {
    }

    @Override // ax2
    public final void z(TLRPC.Document document) {
    }

    @Override // ax2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ax2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ax2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ax2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
