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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ci8 implements my2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ emc b;
    public final /* synthetic */ ws6 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public ci8(PhotoViewer photoViewer, String str, emc emcVar, ws6 ws6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = emcVar;
        this.c = ws6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // my2
    public final boolean A() {
        return false;
    }

    @Override // my2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final String E(boolean z) {
        return null;
    }

    @Override // my2
    public final void F(CharSequence charSequence, String str, ty1 ty1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        v();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, ty1Var, null);
    }

    @Override // my2
    public final boolean I() {
        return false;
    }

    @Override // my2
    public final ny5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // my2
    public final boolean M() {
        return this.n.z7 != null;
    }

    @Override // my2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final void S(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        v();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // my2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // my2
    public final boolean U() {
        return true;
    }

    @Override // my2
    public final long a() {
        return this.n.D5;
    }

    @Override // my2
    public final boolean b() {
        return false;
    }

    @Override // my2
    public final boolean c() {
        return false;
    }

    @Override // my2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // my2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // my2
    public final boolean f() {
        return false;
    }

    @Override // my2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // my2
    public final boolean h() {
        return true;
    }

    @Override // my2
    public final boolean i() {
        return false;
    }

    @Override // my2
    public final boolean j(int i) {
        return false;
    }

    @Override // my2
    public final void l(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        v();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.D7);
    }

    @Override // my2
    public final boolean n() {
        return true;
    }

    @Override // my2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        v();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.z7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // my2
    public final boolean t() {
        oj8 oj8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        bw1 bw1Var = photoViewer.k4;
        if ((bw1Var == null || (chat = bw1Var.e) == null || ne2.t(chat)) && (oj8Var = photoViewer.d) != null) {
            return (oj8Var.Q() && photoViewer.k4 == null) ? false : true;
        }
        return false;
    }

    public final void v() {
        oy2 e = oy2.e();
        ImageReceiver imageReceiver = e.A;
        ws6 ws6Var = this.c;
        if (ws6Var.c != null) {
            try {
                new File(ws6Var.c).delete();
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
            ws6Var.c = null;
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
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = kr5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        ze4.H(photoViewer.U);
        ws6Var.c = ze4.L(W, null, true, true).toString();
    }

    @Override // my2
    public final void w(String str) {
        PhotoViewer photoViewer = this.n;
        oj8 oj8Var = photoViewer.d;
        if (oj8Var != null) {
            boolean Q = oj8Var.Q();
            ws6 ws6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.C7 = true;
                v();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), ws6Var.c, null, null);
                return;
            }
            photoViewer.C7 = true;
            v();
            ws6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            rt7.f(nic.t0).m(rt7.v3, Boolean.TRUE);
        }
    }

    @Override // my2
    public final e97 x() {
        return null;
    }

    @Override // my2
    public final boolean y() {
        return this.n.D7 != null;
    }

    @Override // my2
    public final void D(TLRPC.Document document) {
    }

    @Override // my2
    public final void H(TLRPC.Document document) {
    }

    @Override // my2
    public final void K(dea deaVar) {
    }

    @Override // my2
    public final void N() {
    }

    @Override // my2
    public final void P() {
    }

    @Override // my2
    public final void m(TLRPC.Document document) {
    }

    @Override // my2
    public final void o(TLRPC.Document document) {
    }

    @Override // my2
    public final void p() {
    }

    @Override // my2
    public final void q() {
    }

    @Override // my2
    public final void r(TLRPC.Document document) {
    }

    @Override // my2
    public final void z(TLRPC.Document document) {
    }

    @Override // my2
    public final void L(Object obj, Object obj2) {
    }

    @Override // my2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // my2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // my2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
