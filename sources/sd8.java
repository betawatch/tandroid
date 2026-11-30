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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sd8 implements yw2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ fhc b;
    public final /* synthetic */ rp6 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public sd8(PhotoViewer photoViewer, String str, fhc fhcVar, rp6 rp6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = fhcVar;
        this.c = rp6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // yw2
    public final boolean A() {
        return false;
    }

    @Override // yw2
    public final boolean C(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final String E(boolean z) {
        return null;
    }

    @Override // yw2
    public final void F(CharSequence charSequence, String str, ux1 ux1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.B7 = true;
        q();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.s0(), this.c.c, ux1Var, null);
    }

    @Override // yw2
    public final boolean H() {
        return false;
    }

    @Override // yw2
    public final gv5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // yw2
    public final boolean M() {
        return this.n.y7 != null;
    }

    @Override // yw2
    public final boolean Q(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final void R(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.B7 = true;
        q();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.s0(), this.c.c, null, null);
    }

    @Override // yw2
    public final Boolean S(TLRPC.Document document) {
        return null;
    }

    @Override // yw2
    public final boolean T() {
        return true;
    }

    @Override // yw2
    public final long a() {
        return this.n.D5;
    }

    @Override // yw2
    public final boolean b() {
        return false;
    }

    @Override // yw2
    public final boolean c() {
        return false;
    }

    @Override // yw2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // yw2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // yw2
    public final boolean f() {
        return false;
    }

    @Override // yw2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // yw2
    public final boolean h() {
        return true;
    }

    @Override // yw2
    public final boolean i() {
        return false;
    }

    @Override // yw2
    public final boolean j(int i) {
        return false;
    }

    @Override // yw2
    public final void l(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.B7 = true;
        q();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.s0(), this.c.c, null, photoViewer.C7);
    }

    @Override // yw2
    public final boolean n() {
        return true;
    }

    public final void q() {
        ax2 e = ax2.e();
        ImageReceiver imageReceiver = e.A;
        rp6 rp6Var = this.c;
        if (rp6Var.c != null) {
            try {
                new File(rp6Var.c).delete();
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
            rp6Var.c = null;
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
        Drawable[] drawableArr = PhotoViewer.d9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize V = ho5.V(createBitmap, photoViewer.d0(), 512.0f, 512.0f, 83);
        tc4.H(photoViewer.U);
        rp6Var.c = tc4.K(V, null, true, true).toString();
    }

    @Override // yw2
    public final void t(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.B7 = true;
        q();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.y7, photoViewer.s0(), this.c.c, null, null);
    }

    @Override // yw2
    public final boolean u() {
        ef8 ef8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        cv1 cv1Var = photoViewer.k4;
        if ((cv1Var == null || (chat = cv1Var.e) == null || fd2.t(chat)) && (ef8Var = photoViewer.d) != null) {
            return (ef8Var.Q() && photoViewer.k4 == null) ? false : true;
        }
        return false;
    }

    @Override // yw2
    public final void w(String str) {
        PhotoViewer photoViewer = this.n;
        ef8 ef8Var = photoViewer.d;
        if (ef8Var != null) {
            boolean Q = ef8Var.Q();
            rp6 rp6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.B7 = true;
                q();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.s0(), rp6Var.c, null, null);
                return;
            }
            photoViewer.B7 = true;
            q();
            rp6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            ep7.f(pdc.t0).m(ep7.u3, Boolean.TRUE);
        }
    }

    @Override // yw2
    public final y57 x() {
        return null;
    }

    @Override // yw2
    public final boolean y() {
        return this.n.C7 != null;
    }

    @Override // yw2
    public final void N() {
    }

    @Override // yw2
    public final void O() {
    }

    @Override // yw2
    public final void p() {
    }

    @Override // yw2
    public final void r() {
    }

    @Override // yw2
    public final void D(TLRPC.Document document) {
    }

    @Override // yw2
    public final void G(TLRPC.Document document) {
    }

    @Override // yw2
    public final void K(w9a w9aVar) {
    }

    @Override // yw2
    public final void m(TLRPC.Document document) {
    }

    @Override // yw2
    public final void o(TLRPC.Document document) {
    }

    @Override // yw2
    public final void s(TLRPC.Document document) {
    }

    @Override // yw2
    public final void z(TLRPC.Document document) {
    }

    @Override // yw2
    public final void L(Object obj, Object obj2) {
    }

    @Override // yw2
    public final void P(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // yw2
    public final void v(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // yw2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
