// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class gga extends Drawable implements yx, hq7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final wl[] f;
    public final mob h;
    public final RectF n;
    public final boolean r;
    public final mm s;
    public boolean w;
    public boolean x;
    public s59 y;

    public gga(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new wl[2];
        this.n = new RectF();
        this.s = new mm(new fga(this, (byte) 1), 320L, v43.h, 0);
        this.r = true;
        int i = xrb.d6;
        paint.setColor(xrb.w0(null, i, false));
        paint2.setColor(xrb.w0(null, i, false));
        paint2.setShadowLayer(hl.M(2.33f), 0.0f, hl.M(2.0f), xrb.p1(0.18f, -16777216));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.q(user);
        imageReceiver.U(user, rb0Var, null);
        imageReceiver.q0(hl.M(16.0f));
        imageReceiver2.Z(mp5.b(document), "120_120", mp5.c(zc4.x(document.thumbs, lq7.E1, false, null, false), document), "120_120", yp3.d(document.thumbs, xrb.a7, 0.35f, false), 0L, null, null, 0);
        this.h = new mob(jfc.r(user), 14.0f, null);
    }

    @Override // yx
    public final void a(s59 s59Var) {
        this.y = s59Var;
        this.d.p0(s59Var);
        this.c.p0(s59Var);
    }

    @Override // yx
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.K();
        this.d.K();
        lq7.f(wec.t0).n(this, lq7.C1);
        wl[] wlVarArr = this.f;
        wl wlVar = wlVarArr[0];
        if (wlVar != null) {
            wlVar.o(this.y);
        }
        wl wlVar2 = wlVarArr[1];
        if (wlVar2 != null) {
            wlVar2.o(this.y);
        }
    }

    @Override // yx
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.I();
        this.d.I();
        lq7.f(wec.t0).b(this, lq7.C1);
        wl[] wlVarArr = this.f;
        wl wlVar = wlVarArr[0];
        if (wlVar != null) {
            wlVar.b(this.y);
        }
        wl wlVar2 = wlVarArr[1];
        if (wlVar2 != null) {
            wlVar2.b(this.y);
        }
    }

    public final void d() {
        wl wlVar;
        TLRPC.TL_messages_stickerSet n0 = qu6.d0(wec.t0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 == null || n0.documents.isEmpty()) {
            this.w = true;
            return;
        }
        TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
        int i = 1 - this.e;
        this.e = i;
        wl[] wlVarArr = this.f;
        wl wlVar2 = wlVarArr[i];
        if (wlVar2 != null) {
            wlVar2.o(this.y);
        }
        wlVarArr[this.e] = wl.l(wec.t0, 9, document);
        wlVarArr[this.e].setColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.Fi, false), PorterDuff.Mode.SRC_IN));
        if (this.x && (wlVar = wlVarArr[this.e]) != null) {
            wlVar.b(this.y);
        }
        hl.e3(new fga(this, (byte) 0), 2500L);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.B0 && this.w && this.x) {
            this.w = false;
            d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        wl wlVar;
        wl wlVar2;
        Rect bounds = getBounds();
        int w0 = xrb.w0(null, xrb.d6, false);
        Paint paint = this.a;
        if (paint.getColor() != w0) {
            paint.setColor(w0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != w0) {
            paint2.setColor(w0);
        }
        boolean z = this.r;
        float M = hl.M((z ? 48 : 28) + 38 + 6.66f) + this.h.c;
        float f5 = M / 2.0f;
        float M2 = hl.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - f5, bounds.centerY() - M2, bounds.centerX() + f5, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        float f6 = rectF.left;
        float f7 = rectF.top;
        float M3 = hl.M(32.0f);
        float M4 = hl.M(32.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(f6, f7, M3, M4);
        imageReceiver.h(canvas, null);
        this.h.c(hl.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, xrb.w0(null, xrb.G6, false), canvas);
        if (z) {
            float M5 = rectF.right - hl.M(22.66f);
            canvas.drawCircle(M5, rectF.centerY(), hl.M(24.0f), paint2);
            float centerY = rectF.centerY() - hl.M(16.0f);
            float M6 = hl.M(32.0f);
            float M7 = hl.M(32.0f);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.i0(M5 - hl.M(16.0f), centerY, M6, M7);
            imageReceiver2.h(canvas, null);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - hl.M(30.66f)), (int) (rectF.centerY() - hl.M(12.0f)));
        wl[] wlVarArr = this.f;
        if (e >= 1.0f || (wlVar2 = wlVarArr[0]) == null) {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        } else {
            canvas.save();
            f = 24.0f;
            canvas.translate(0.0f, (this.e == 0 ? -1 : 1) * hl.M(9.0f) * e);
            float f8 = 1.0f - e;
            f2 = 1.0f;
            float f9 = (f8 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f9, f9, hl.M(12.0f), hl.M(12.0f));
            wlVar2.setBounds(0, 0, hl.M(24.0f), hl.M(24.0f));
            wlVar2.setAlpha((int) (f8 * 255.0f));
            wlVar2.draw(canvas);
            canvas.restore();
        }
        if (e > 0.0f && (wlVar = wlVarArr[1]) != null) {
            canvas.save();
            canvas.translate(0.0f, (f2 - e) * hl.M(9.0f) * (this.e != 1 ? 1 : -1));
            float f10 = (0.4f * e) + 0.6f;
            canvas.scale(f10, f10, hl.M(f3), hl.M(f3));
            wlVar.setBounds(0, 0, hl.M(f), hl.M(f));
            wlVar.setAlpha((int) (e * f4));
            wlVar.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public gga(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new wl[2];
        this.n = new RectF();
        this.s = new mm(new fga(this, (byte) 1), 320L, v43.h, 0);
        this.r = false;
        int i = xrb.d6;
        paint.setColor(xrb.w0(null, i, false));
        paint2.setColor(xrb.w0(null, i, false));
        paint2.setShadowLayer(hl.M(2.33f), 0.0f, hl.M(2.0f), xrb.p1(0.18f, -16777216));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.q(user);
        imageReceiver.U(user, rb0Var, null);
        imageReceiver.q0(hl.M(16.0f));
        d();
        this.h = new mob(jfc.r(user), 14.0f, null);
    }
}
