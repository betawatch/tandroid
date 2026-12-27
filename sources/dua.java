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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dua extends Drawable implements o00, m28 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final pn[] f;
    public final vmd h;
    public final RectF n;
    public final boolean r;
    public final go s;
    public boolean w;
    public boolean x;
    public ti9 y;

    public dua(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new pn[2];
        this.n = new RectF();
        this.s = new go(new cua(this, (byte) 1), 320L, c93.h, 0);
        this.r = true;
        int i = fqd.X5;
        paint.setColor(fqd.v0(null, i, false));
        paint2.setColor(fqd.v0(null, i, false));
        paint2.setShadowLayer(an.M(2.33f), 0.0f, an.M(2.0f), fqd.q1(0.18f, -16777216));
        je0 je0Var = new je0((bqd) null);
        je0Var.q(user);
        imageReceiver.T(user, je0Var, null);
        imageReceiver.p0(an.M(16.0f));
        imageReceiver2.Y(mz5.b(document), "120_120", mz5.c(gk4.y(document.thumbs, q28.E1, false, null, false), document), "120_120", aw3.d(document.thumbs, fqd.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new vmd(nee.r(user), 14.0f, null);
    }

    @Override // o00
    public final void a(ti9 ti9Var) {
        this.y = ti9Var;
        this.d.o0(ti9Var);
        this.c.o0(ti9Var);
    }

    @Override // o00
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.J();
        this.d.J();
        q28.f(aee.w0).n(this, q28.E1);
        pn[] pnVarArr = this.f;
        pn pnVar = pnVarArr[0];
        if (pnVar != null) {
            pnVar.o(this.y);
        }
        pn pnVar2 = pnVarArr[1];
        if (pnVar2 != null) {
            pnVar2.o(this.y);
        }
    }

    @Override // o00
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.H();
        this.d.H();
        q28.f(aee.w0).b(this, q28.E1);
        pn[] pnVarArr = this.f;
        pn pnVar = pnVarArr[0];
        if (pnVar != null) {
            pnVar.b(this.y);
        }
        pn pnVar2 = pnVarArr[1];
        if (pnVar2 != null) {
            pnVar2.b(this.y);
        }
    }

    public final void d() {
        pn pnVar;
        TLRPC.TL_messages_stickerSet o0 = c57.e0(aee.w0).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (o0 == null || o0.documents.isEmpty()) {
            this.w = true;
            return;
        }
        TLRPC.Document document = o0.documents.get((int) Math.floor(Math.random() * o0.documents.size()));
        int i = 1 - this.e;
        this.e = i;
        pn[] pnVarArr = this.f;
        pn pnVar2 = pnVarArr[i];
        if (pnVar2 != null) {
            pnVar2.o(this.y);
        }
        pnVarArr[this.e] = pn.l(aee.w0, 9, document);
        pnVarArr[this.e].setColorFilter(new PorterDuffColorFilter(fqd.v0(null, fqd.xi, false), PorterDuff.Mode.SRC_IN));
        if (this.x && (pnVar = pnVarArr[this.e]) != null) {
            pnVar.b(this.y);
        }
        an.i3(new cua(this, (byte) 0), 2500L);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.D0 && this.w && this.x) {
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
        pn pnVar;
        pn pnVar2;
        Rect bounds = getBounds();
        int v0 = fqd.v0(null, fqd.X5, false);
        Paint paint = this.a;
        if (paint.getColor() != v0) {
            paint.setColor(v0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != v0) {
            paint2.setColor(v0);
        }
        boolean z = this.r;
        float M = an.M((z ? 48 : 28) + 38 + 6.66f) + this.h.c;
        float f5 = M / 2.0f;
        float M2 = an.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - f5, bounds.centerY() - M2, bounds.centerX() + f5, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        float f6 = rectF.left;
        float f7 = rectF.top;
        float M3 = an.M(32.0f);
        float M4 = an.M(32.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(f6, f7, M3, M4);
        imageReceiver.g(canvas);
        this.h.c(an.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, fqd.v0(null, fqd.A6, false), canvas);
        if (z) {
            float M5 = rectF.right - an.M(22.66f);
            canvas.drawCircle(M5, rectF.centerY(), an.M(24.0f), paint2);
            float centerY = rectF.centerY() - an.M(16.0f);
            float M6 = an.M(32.0f);
            float M7 = an.M(32.0f);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.h0(M5 - an.M(16.0f), centerY, M6, M7);
            imageReceiver2.g(canvas);
            return;
        }
        float f8 = this.s.f(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - an.M(30.66f)), (int) (rectF.centerY() - an.M(12.0f)));
        pn[] pnVarArr = this.f;
        if (f8 >= 1.0f || (pnVar2 = pnVarArr[0]) == null) {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        } else {
            canvas.save();
            f = 24.0f;
            canvas.translate(0.0f, (this.e == 0 ? -1 : 1) * an.M(9.0f) * f8);
            float f9 = 1.0f - f8;
            f2 = 1.0f;
            float f10 = (f9 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f10, f10, an.M(12.0f), an.M(12.0f));
            pnVar2.setBounds(0, 0, an.M(24.0f), an.M(24.0f));
            pnVar2.setAlpha((int) (f9 * 255.0f));
            pnVar2.draw(canvas);
            canvas.restore();
        }
        if (f8 > 0.0f && (pnVar = pnVarArr[1]) != null) {
            canvas.save();
            canvas.translate(0.0f, (f2 - f8) * an.M(9.0f) * (this.e != 1 ? 1 : -1));
            float f11 = (0.4f * f8) + 0.6f;
            canvas.scale(f11, f11, an.M(f3), an.M(f3));
            pnVar.setBounds(0, 0, an.M(f), an.M(f));
            pnVar.setAlpha((int) (f8 * f4));
            pnVar.draw(canvas);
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

    public dua(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new pn[2];
        this.n = new RectF();
        this.s = new go(new cua(this, (byte) 1), 320L, c93.h, 0);
        this.r = false;
        int i = fqd.X5;
        paint.setColor(fqd.v0(null, i, false));
        paint2.setColor(fqd.v0(null, i, false));
        paint2.setShadowLayer(an.M(2.33f), 0.0f, an.M(2.0f), fqd.q1(0.18f, -16777216));
        je0 je0Var = new je0((bqd) null);
        je0Var.q(user);
        imageReceiver.T(user, je0Var, null);
        imageReceiver.p0(an.M(16.0f));
        d();
        this.h = new vmd(nee.r(user), 14.0f, null);
    }
}
