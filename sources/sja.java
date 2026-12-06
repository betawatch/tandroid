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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class sja extends Drawable implements ez, ut7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final jm[] f;
    public final hsb h;
    public final RectF n;
    public final boolean r;
    public final zm s;
    public boolean w;
    public boolean x;
    public g99 y;

    public sja(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new jm[2];
        this.n = new RectF();
        this.s = new zm(new rja(this, (byte) 1), 320L, n63.h, 0);
        this.r = true;
        int i = svb.d6;
        paint.setColor(svb.x0(null, i, false));
        paint2.setColor(svb.x0(null, i, false));
        paint2.setShadowLayer(ul.M(2.33f), 0.0f, ul.M(2.0f), svb.r1(0.18f, -16777216));
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.q(user);
        imageReceiver.U(user, uc0Var, null);
        imageReceiver.q0(ul.M(16.0f));
        imageReceiver2.Z(sr5.b(document), "120_120", sr5.c(df4.x(document.thumbs, yt7.E1, false, null, false), document), "120_120", sr3.d(document.thumbs, svb.a7, 0.35f, false), 0L, null, null, 0);
        this.h = new hsb(ijc.r(user), 14.0f, null);
    }

    @Override // ez
    public final void a(g99 g99Var) {
        this.y = g99Var;
        this.d.p0(g99Var);
        this.c.p0(g99Var);
    }

    @Override // ez
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.K();
        this.d.K();
        yt7.f(uic.t0).n(this, yt7.E1);
        jm[] jmVarArr = this.f;
        jm jmVar = jmVarArr[0];
        if (jmVar != null) {
            jmVar.o(this.y);
        }
        jm jmVar2 = jmVarArr[1];
        if (jmVar2 != null) {
            jmVar2.o(this.y);
        }
    }

    @Override // ez
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.I();
        this.d.I();
        yt7.f(uic.t0).b(this, yt7.E1);
        jm[] jmVarArr = this.f;
        jm jmVar = jmVarArr[0];
        if (jmVar != null) {
            jmVar.b(this.y);
        }
        jm jmVar2 = jmVarArr[1];
        if (jmVar2 != null) {
            jmVar2.b(this.y);
        }
    }

    public final void d() {
        jm jmVar;
        TLRPC.TL_messages_stickerSet n0 = yw6.d0(uic.t0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 == null || n0.documents.isEmpty()) {
            this.w = true;
            return;
        }
        TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
        int i = 1 - this.e;
        this.e = i;
        jm[] jmVarArr = this.f;
        jm jmVar2 = jmVarArr[i];
        if (jmVar2 != null) {
            jmVar2.o(this.y);
        }
        jmVarArr[this.e] = jm.l(uic.t0, 9, document);
        jmVarArr[this.e].setColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.Di, false), PorterDuff.Mode.SRC_IN));
        if (this.x && (jmVar = jmVarArr[this.e]) != null) {
            jmVar.b(this.y);
        }
        ul.f3(new rja(this, (byte) 0), 2500L);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.D0 && this.w && this.x) {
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
        jm jmVar;
        jm jmVar2;
        Rect bounds = getBounds();
        int x0 = svb.x0(null, svb.d6, false);
        Paint paint = this.a;
        if (paint.getColor() != x0) {
            paint.setColor(x0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != x0) {
            paint2.setColor(x0);
        }
        boolean z = this.r;
        float M = ul.M((z ? 48 : 28) + 38 + 6.66f) + this.h.c;
        float f5 = M / 2.0f;
        float M2 = ul.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - f5, bounds.centerY() - M2, bounds.centerX() + f5, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        float f6 = rectF.left;
        float f7 = rectF.top;
        float M3 = ul.M(32.0f);
        float M4 = ul.M(32.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(f6, f7, M3, M4);
        imageReceiver.h(canvas, null);
        this.h.c(ul.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, svb.x0(null, svb.G6, false), canvas);
        if (z) {
            float M5 = rectF.right - ul.M(22.66f);
            canvas.drawCircle(M5, rectF.centerY(), ul.M(24.0f), paint2);
            float centerY = rectF.centerY() - ul.M(16.0f);
            float M6 = ul.M(32.0f);
            float M7 = ul.M(32.0f);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.i0(M5 - ul.M(16.0f), centerY, M6, M7);
            imageReceiver2.h(canvas, null);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - ul.M(30.66f)), (int) (rectF.centerY() - ul.M(12.0f)));
        jm[] jmVarArr = this.f;
        if (e >= 1.0f || (jmVar2 = jmVarArr[0]) == null) {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        } else {
            canvas.save();
            f = 24.0f;
            canvas.translate(0.0f, (this.e == 0 ? -1 : 1) * ul.M(9.0f) * e);
            float f8 = 1.0f - e;
            f2 = 1.0f;
            float f9 = (f8 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f9, f9, ul.M(12.0f), ul.M(12.0f));
            jmVar2.setBounds(0, 0, ul.M(24.0f), ul.M(24.0f));
            jmVar2.setAlpha((int) (f8 * 255.0f));
            jmVar2.draw(canvas);
            canvas.restore();
        }
        if (e > 0.0f && (jmVar = jmVarArr[1]) != null) {
            canvas.save();
            canvas.translate(0.0f, (f2 - e) * ul.M(9.0f) * (this.e != 1 ? 1 : -1));
            float f10 = (0.4f * e) + 0.6f;
            canvas.scale(f10, f10, ul.M(f3), ul.M(f3));
            jmVar.setBounds(0, 0, ul.M(f), ul.M(f));
            jmVar.setAlpha((int) (e * f4));
            jmVar.draw(canvas);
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

    public sja(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new jm[2];
        this.n = new RectF();
        this.s = new zm(new rja(this, (byte) 1), 320L, n63.h, 0);
        this.r = false;
        int i = svb.d6;
        paint.setColor(svb.x0(null, i, false));
        paint2.setColor(svb.x0(null, i, false));
        paint2.setShadowLayer(ul.M(2.33f), 0.0f, ul.M(2.0f), svb.r1(0.18f, -16777216));
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.q(user);
        imageReceiver.U(user, uc0Var, null);
        imageReceiver.q0(ul.M(16.0f));
        d();
        this.h = new hsb(ijc.r(user), 14.0f, null);
    }
}
