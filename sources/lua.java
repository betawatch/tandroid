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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class lua extends Drawable implements q00, r28 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final rn[] f;
    public final t3c h;
    public final RectF n;
    public final boolean r;
    public final io s;
    public boolean w;
    public boolean x;
    public yi9 y;

    public lua(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new rn[2];
        this.n = new RectF();
        this.s = new io(new kua(this, (byte) 1), 320L, k93.h, 0);
        this.r = true;
        int i = d7c.X5;
        paint.setColor(d7c.v0(null, i, false));
        paint2.setColor(d7c.v0(null, i, false));
        paint2.setShadowLayer(cn.M(2.33f), 0.0f, cn.M(2.0f), d7c.q1(0.18f, -16777216));
        le0 le0Var = new le0((z6c) null);
        le0Var.q(user);
        imageReceiver.T(user, le0Var, null);
        imageReceiver.p0(cn.M(16.0f));
        imageReceiver2.Y(tz5.b(document), "120_120", tz5.c(mk4.y(document.thumbs, v28.E1, false, null, false), document), "120_120", fw3.d(document.thumbs, d7c.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new t3c(lvc.r(user), 14.0f, null);
    }

    @Override // q00
    public final void a(yi9 yi9Var) {
        this.y = yi9Var;
        this.d.o0(yi9Var);
        this.c.o0(yi9Var);
    }

    @Override // q00
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.J();
        this.d.J();
        v28.f(yuc.w0).n(this, v28.E1);
        rn[] rnVarArr = this.f;
        rn rnVar = rnVarArr[0];
        if (rnVar != null) {
            rnVar.o(this.y);
        }
        rn rnVar2 = rnVarArr[1];
        if (rnVar2 != null) {
            rnVar2.o(this.y);
        }
    }

    @Override // q00
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.H();
        this.d.H();
        v28.f(yuc.w0).b(this, v28.E1);
        rn[] rnVarArr = this.f;
        rn rnVar = rnVarArr[0];
        if (rnVar != null) {
            rnVar.b(this.y);
        }
        rn rnVar2 = rnVarArr[1];
        if (rnVar2 != null) {
            rnVar2.b(this.y);
        }
    }

    public final void d() {
        rn rnVar;
        TLRPC.TL_messages_stickerSet o0 = i57.e0(yuc.w0).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (o0 == null || o0.documents.isEmpty()) {
            this.w = true;
            return;
        }
        TLRPC.Document document = o0.documents.get((int) Math.floor(Math.random() * o0.documents.size()));
        int i = 1 - this.e;
        this.e = i;
        rn[] rnVarArr = this.f;
        rn rnVar2 = rnVarArr[i];
        if (rnVar2 != null) {
            rnVar2.o(this.y);
        }
        rnVarArr[this.e] = rn.l(yuc.w0, 9, document);
        rnVarArr[this.e].setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.xi, false), PorterDuff.Mode.SRC_IN));
        if (this.x && (rnVar = rnVarArr[this.e]) != null) {
            rnVar.b(this.y);
        }
        cn.h3(new kua(this, (byte) 0), 2500L);
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.D0 && this.w && this.x) {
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
        rn rnVar;
        rn rnVar2;
        Rect bounds = getBounds();
        int v0 = d7c.v0(null, d7c.X5, false);
        Paint paint = this.a;
        if (paint.getColor() != v0) {
            paint.setColor(v0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != v0) {
            paint2.setColor(v0);
        }
        boolean z = this.r;
        float M = cn.M((z ? 48 : 28) + 38 + 6.66f) + this.h.c;
        float f5 = M / 2.0f;
        float M2 = cn.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - f5, bounds.centerY() - M2, bounds.centerX() + f5, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        float f6 = rectF.left;
        float f7 = rectF.top;
        float M3 = cn.M(32.0f);
        float M4 = cn.M(32.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.h0(f6, f7, M3, M4);
        imageReceiver.g(canvas);
        this.h.c(cn.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, d7c.v0(null, d7c.A6, false), canvas);
        if (z) {
            float M5 = rectF.right - cn.M(22.66f);
            canvas.drawCircle(M5, rectF.centerY(), cn.M(24.0f), paint2);
            float centerY = rectF.centerY() - cn.M(16.0f);
            float M6 = cn.M(32.0f);
            float M7 = cn.M(32.0f);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.h0(M5 - cn.M(16.0f), centerY, M6, M7);
            imageReceiver2.g(canvas);
            return;
        }
        float f8 = this.s.f(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - cn.M(30.66f)), (int) (rectF.centerY() - cn.M(12.0f)));
        rn[] rnVarArr = this.f;
        if (f8 >= 1.0f || (rnVar2 = rnVarArr[0]) == null) {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        } else {
            canvas.save();
            f = 24.0f;
            canvas.translate(0.0f, (this.e == 0 ? -1 : 1) * cn.M(9.0f) * f8);
            float f9 = 1.0f - f8;
            f2 = 1.0f;
            float f10 = (f9 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f10, f10, cn.M(12.0f), cn.M(12.0f));
            rnVar2.setBounds(0, 0, cn.M(24.0f), cn.M(24.0f));
            rnVar2.setAlpha((int) (f9 * 255.0f));
            rnVar2.draw(canvas);
            canvas.restore();
        }
        if (f8 > 0.0f && (rnVar = rnVarArr[1]) != null) {
            canvas.save();
            canvas.translate(0.0f, (f2 - f8) * cn.M(9.0f) * (this.e != 1 ? 1 : -1));
            float f11 = (0.4f * f8) + 0.6f;
            canvas.scale(f11, f11, cn.M(f3), cn.M(f3));
            rnVar.setBounds(0, 0, cn.M(f), cn.M(f));
            rnVar.setAlpha((int) (f8 * f4));
            rnVar.draw(canvas);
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

    public lua(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new rn[2];
        this.n = new RectF();
        this.s = new io(new kua(this, (byte) 1), 320L, k93.h, 0);
        this.r = false;
        int i = d7c.X5;
        paint.setColor(d7c.v0(null, i, false));
        paint2.setColor(d7c.v0(null, i, false));
        paint2.setShadowLayer(cn.M(2.33f), 0.0f, cn.M(2.0f), d7c.q1(0.18f, -16777216));
        le0 le0Var = new le0((z6c) null);
        le0Var.q(user);
        imageReceiver.T(user, le0Var, null);
        imageReceiver.p0(cn.M(16.0f));
        d();
        this.h = new t3c(lvc.r(user), 14.0f, null);
    }
}
