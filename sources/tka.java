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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tka extends Drawable implements zz, uv7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final cn[] f;
    public final qfe h;
    public final RectF n;
    public final boolean r;
    public final sn s;
    public boolean w;
    public boolean x;
    public sa9 y;

    public tka(qzc qzcVar, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new cn[2];
        this.n = new RectF();
        this.s = new sn(new ska(this, (byte) 1), 320L, h63.h, 0);
        this.r = true;
        int i = aje.X5;
        paint.setColor(aje.v0(null, i, false));
        paint2.setColor(aje.v0(null, i, false));
        paint2.setShadowLayer(nm.M(2.33f), 0.0f, nm.M(2.0f), aje.q1(0.18f, -16777216));
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p(qzcVar);
        imageReceiver.S(qzcVar, sd0Var, null);
        imageReceiver.o0(nm.M(16.0f));
        imageReceiver2.X(yt5.b(document), "120_120", yt5.c(og4.y(document.thumbs, yv7.E1, false, null, false), document), "120_120", at3.d(document.thumbs, aje.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new qfe(n6f.r(qzcVar), 14.0f, null);
    }

    @Override // zz
    public final void a(sa9 sa9Var) {
        this.y = sa9Var;
        this.d.n0(sa9Var);
        this.c.n0(sa9Var);
    }

    @Override // zz
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.J();
        this.d.J();
        yv7.f(b6f.w0).n(this, yv7.E1);
        cn[] cnVarArr = this.f;
        cn cnVar = cnVarArr[0];
        if (cnVar != null) {
            cnVar.o(this.y);
        }
        cn cnVar2 = cnVarArr[1];
        if (cnVar2 != null) {
            cnVar2.o(this.y);
        }
    }

    @Override // zz
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.H();
        this.d.H();
        yv7.f(b6f.w0).b(this, yv7.E1);
        cn[] cnVarArr = this.f;
        cn cnVar = cnVarArr[0];
        if (cnVar != null) {
            cnVar.b(this.y);
        }
        cn cnVar2 = cnVarArr[1];
        if (cnVar2 != null) {
            cnVar2.b(this.y);
        }
    }

    public final void d() {
        cn cnVar;
        TLRPC.TL_messages_stickerSet o0 = sy6.e0(b6f.w0).o0(new b8c(), false);
        if (o0 == null || o0.documents.isEmpty()) {
            this.w = true;
            return;
        }
        TLRPC.Document document = o0.documents.get((int) Math.floor(Math.random() * o0.documents.size()));
        int i = 1 - this.e;
        this.e = i;
        cn[] cnVarArr = this.f;
        cn cnVar2 = cnVarArr[i];
        if (cnVar2 != null) {
            cnVar2.o(this.y);
        }
        cnVarArr[this.e] = cn.l(b6f.w0, 9, document);
        cnVarArr[this.e].setColorFilter(new PorterDuffColorFilter(aje.v0(null, aje.xi, false), PorterDuff.Mode.SRC_IN));
        if (this.x && (cnVar = cnVarArr[this.e]) != null) {
            cnVar.b(this.y);
        }
        nm.i3(new ska(this, (byte) 0), 2500L);
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.D0 && this.w && this.x) {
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
        cn cnVar;
        cn cnVar2;
        Rect bounds = getBounds();
        int v0 = aje.v0(null, aje.X5, false);
        Paint paint = this.a;
        if (paint.getColor() != v0) {
            paint.setColor(v0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != v0) {
            paint2.setColor(v0);
        }
        boolean z = this.r;
        float M = nm.M((z ? 48 : 28) + 38 + 6.66f) + this.h.c;
        float f5 = M / 2.0f;
        float M2 = nm.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - f5, bounds.centerY() - M2, bounds.centerX() + f5, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        float f6 = rectF.left;
        float f7 = rectF.top;
        float M3 = nm.M(32.0f);
        float M4 = nm.M(32.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(f6, f7, M3, M4);
        imageReceiver.g(canvas);
        this.h.c(nm.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, aje.v0(null, aje.A6, false), canvas);
        if (z) {
            float M5 = rectF.right - nm.M(22.66f);
            canvas.drawCircle(M5, rectF.centerY(), nm.M(24.0f), paint2);
            float centerY = rectF.centerY() - nm.M(16.0f);
            float M6 = nm.M(32.0f);
            float M7 = nm.M(32.0f);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.g0(M5 - nm.M(16.0f), centerY, M6, M7);
            imageReceiver2.g(canvas);
            return;
        }
        float f8 = this.s.f(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - nm.M(30.66f)), (int) (rectF.centerY() - nm.M(12.0f)));
        cn[] cnVarArr = this.f;
        if (f8 >= 1.0f || (cnVar2 = cnVarArr[0]) == null) {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        } else {
            canvas.save();
            f = 24.0f;
            canvas.translate(0.0f, (this.e == 0 ? -1 : 1) * nm.M(9.0f) * f8);
            float f9 = 1.0f - f8;
            f2 = 1.0f;
            float f10 = (f9 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f10, f10, nm.M(12.0f), nm.M(12.0f));
            cnVar2.setBounds(0, 0, nm.M(24.0f), nm.M(24.0f));
            cnVar2.setAlpha((int) (f9 * 255.0f));
            cnVar2.draw(canvas);
            canvas.restore();
        }
        if (f8 > 0.0f && (cnVar = cnVarArr[1]) != null) {
            canvas.save();
            canvas.translate(0.0f, (f2 - f8) * nm.M(9.0f) * (this.e != 1 ? 1 : -1));
            float f11 = (0.4f * f8) + 0.6f;
            canvas.scale(f11, f11, nm.M(f3), nm.M(f3));
            cnVar.setBounds(0, 0, nm.M(f), nm.M(f));
            cnVar.setAlpha((int) (f8 * f4));
            cnVar.draw(canvas);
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

    public tka(qzc qzcVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new cn[2];
        this.n = new RectF();
        this.s = new sn(new ska(this, (byte) 1), 320L, h63.h, 0);
        this.r = false;
        int i = aje.X5;
        paint.setColor(aje.v0(null, i, false));
        paint2.setColor(aje.v0(null, i, false));
        paint2.setShadowLayer(nm.M(2.33f), 0.0f, nm.M(2.0f), aje.q1(0.18f, -16777216));
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.p(qzcVar);
        imageReceiver.S(qzcVar, sd0Var, null);
        imageReceiver.o0(nm.M(16.0f));
        d();
        this.h = new qfe(n6f.r(qzcVar), 14.0f, null);
    }
}
