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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class lha extends Drawable implements ly, kr7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final vl[] f;
    public final upb h;
    public final RectF n;
    public final boolean r;
    public final lm s;
    public boolean w;
    public boolean x;
    public w69 y;

    public lha(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new vl[2];
        this.n = new RectF();
        this.s = new lm(new kha(this, (byte) 1), 320L, q53.h, 0);
        this.r = true;
        int i = etb.d6;
        paint.setColor(etb.w0(null, i, false));
        paint2.setColor(etb.w0(null, i, false));
        paint2.setShadowLayer(gl.M(2.33f), 0.0f, gl.M(2.0f), etb.p1(0.18f, -16777216));
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.q(user);
        imageReceiver.U(user, bc0Var, null);
        imageReceiver.q0(gl.M(16.0f));
        imageReceiver2.Z(iq5.b(document), "120_120", iq5.c(ud4.x(document.thumbs, or7.E1, false, null, false), document), "120_120", rq3.d(document.thumbs, etb.a7, 0.35f, false), 0L, null, null, 0);
        this.h = new upb(rgc.r(user), 14.0f, null);
    }

    @Override // ly
    public final void a(w69 w69Var) {
        this.y = w69Var;
        this.d.p0(w69Var);
        this.c.p0(w69Var);
    }

    @Override // ly
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.K();
        this.d.K();
        or7.f(dgc.t0).n(this, or7.C1);
        vl[] vlVarArr = this.f;
        vl vlVar = vlVarArr[0];
        if (vlVar != null) {
            vlVar.o(this.y);
        }
        vl vlVar2 = vlVarArr[1];
        if (vlVar2 != null) {
            vlVar2.o(this.y);
        }
    }

    @Override // ly
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.I();
        this.d.I();
        or7.f(dgc.t0).b(this, or7.C1);
        vl[] vlVarArr = this.f;
        vl vlVar = vlVarArr[0];
        if (vlVar != null) {
            vlVar.b(this.y);
        }
        vl vlVar2 = vlVarArr[1];
        if (vlVar2 != null) {
            vlVar2.b(this.y);
        }
    }

    public final void d() {
        vl vlVar;
        TLRPC.TL_messages_stickerSet n0 = nv6.d0(dgc.t0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 == null || n0.documents.isEmpty()) {
            this.w = true;
            return;
        }
        TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
        int i = 1 - this.e;
        this.e = i;
        vl[] vlVarArr = this.f;
        vl vlVar2 = vlVarArr[i];
        if (vlVar2 != null) {
            vlVar2.o(this.y);
        }
        vlVarArr[this.e] = vl.l(dgc.t0, 9, document);
        vlVarArr[this.e].setColorFilter(new PorterDuffColorFilter(etb.w0(null, etb.Fi, false), PorterDuff.Mode.SRC_IN));
        if (this.x && (vlVar = vlVarArr[this.e]) != null) {
            vlVar.b(this.y);
        }
        gl.e3(new kha(this, (byte) 0), 2500L);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.B0 && this.w && this.x) {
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
        vl vlVar;
        vl vlVar2;
        Rect bounds = getBounds();
        int w0 = etb.w0(null, etb.d6, false);
        Paint paint = this.a;
        if (paint.getColor() != w0) {
            paint.setColor(w0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != w0) {
            paint2.setColor(w0);
        }
        boolean z = this.r;
        float M = gl.M((z ? 48 : 28) + 38 + 6.66f) + this.h.c;
        float f5 = M / 2.0f;
        float M2 = gl.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - f5, bounds.centerY() - M2, bounds.centerX() + f5, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        float f6 = rectF.left;
        float f7 = rectF.top;
        float M3 = gl.M(32.0f);
        float M4 = gl.M(32.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(f6, f7, M3, M4);
        imageReceiver.h(canvas, null);
        this.h.c(gl.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, etb.w0(null, etb.G6, false), canvas);
        if (z) {
            float M5 = rectF.right - gl.M(22.66f);
            canvas.drawCircle(M5, rectF.centerY(), gl.M(24.0f), paint2);
            float centerY = rectF.centerY() - gl.M(16.0f);
            float M6 = gl.M(32.0f);
            float M7 = gl.M(32.0f);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.i0(M5 - gl.M(16.0f), centerY, M6, M7);
            imageReceiver2.h(canvas, null);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - gl.M(30.66f)), (int) (rectF.centerY() - gl.M(12.0f)));
        vl[] vlVarArr = this.f;
        if (e >= 1.0f || (vlVar2 = vlVarArr[0]) == null) {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        } else {
            canvas.save();
            f = 24.0f;
            canvas.translate(0.0f, (this.e == 0 ? -1 : 1) * gl.M(9.0f) * e);
            float f8 = 1.0f - e;
            f2 = 1.0f;
            float f9 = (f8 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f9, f9, gl.M(12.0f), gl.M(12.0f));
            vlVar2.setBounds(0, 0, gl.M(24.0f), gl.M(24.0f));
            vlVar2.setAlpha((int) (f8 * 255.0f));
            vlVar2.draw(canvas);
            canvas.restore();
        }
        if (e > 0.0f && (vlVar = vlVarArr[1]) != null) {
            canvas.save();
            canvas.translate(0.0f, (f2 - e) * gl.M(9.0f) * (this.e != 1 ? 1 : -1));
            float f10 = (0.4f * e) + 0.6f;
            canvas.scale(f10, f10, gl.M(f3), gl.M(f3));
            vlVar.setBounds(0, 0, gl.M(f), gl.M(f));
            vlVar.setAlpha((int) (e * f4));
            vlVar.draw(canvas);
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

    public lha(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new vl[2];
        this.n = new RectF();
        this.s = new lm(new kha(this, (byte) 1), 320L, q53.h, 0);
        this.r = false;
        int i = etb.d6;
        paint.setColor(etb.w0(null, i, false));
        paint2.setColor(etb.w0(null, i, false));
        paint2.setShadowLayer(gl.M(2.33f), 0.0f, gl.M(2.0f), etb.p1(0.18f, -16777216));
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.q(user);
        imageReceiver.U(user, bc0Var, null);
        imageReceiver.q0(gl.M(16.0f));
        d();
        this.h = new upb(rgc.r(user), 14.0f, null);
    }
}
