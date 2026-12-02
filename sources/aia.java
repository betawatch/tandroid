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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class aia extends Drawable implements yy, as7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final dm[] f;
    public final nqb h;
    public final RectF n;
    public final boolean r;
    public final tm s;
    public boolean w;
    public boolean x;
    public o79 y;

    public aia(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new dm[2];
        this.n = new RectF();
        this.s = new tm(new zha(this, (byte) 1), 320L, j63.h, 0);
        this.r = true;
        int i = xtb.d6;
        paint.setColor(xtb.w0(null, i, false));
        paint2.setColor(xtb.w0(null, i, false));
        paint2.setShadowLayer(ol.M(2.33f), 0.0f, ol.M(2.0f), xtb.p1(0.18f, -16777216));
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.q(user);
        imageReceiver.U(user, oc0Var, null);
        imageReceiver.q0(ol.M(16.0f));
        imageReceiver2.Z(dr5.b(document), "120_120", dr5.c(qe4.x(document.thumbs, es7.E1, false, null, false), document), "120_120", mr3.d(document.thumbs, xtb.a7, 0.35f, false), 0L, null, null, 0);
        this.h = new nqb(mhc.r(user), 14.0f, null);
    }

    @Override // yy
    public final void a(o79 o79Var) {
        this.y = o79Var;
        this.d.p0(o79Var);
        this.c.p0(o79Var);
    }

    @Override // yy
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.K();
        this.d.K();
        es7.f(ygc.t0).n(this, es7.C1);
        dm[] dmVarArr = this.f;
        dm dmVar = dmVarArr[0];
        if (dmVar != null) {
            dmVar.o(this.y);
        }
        dm dmVar2 = dmVarArr[1];
        if (dmVar2 != null) {
            dmVar2.o(this.y);
        }
    }

    @Override // yy
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.I();
        this.d.I();
        es7.f(ygc.t0).b(this, es7.C1);
        dm[] dmVarArr = this.f;
        dm dmVar = dmVarArr[0];
        if (dmVar != null) {
            dmVar.b(this.y);
        }
        dm dmVar2 = dmVarArr[1];
        if (dmVar2 != null) {
            dmVar2.b(this.y);
        }
    }

    public final void d() {
        dm dmVar;
        TLRPC.TL_messages_stickerSet n0 = hw6.d0(ygc.t0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 == null || n0.documents.isEmpty()) {
            this.w = true;
            return;
        }
        TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
        int i = 1 - this.e;
        this.e = i;
        dm[] dmVarArr = this.f;
        dm dmVar2 = dmVarArr[i];
        if (dmVar2 != null) {
            dmVar2.o(this.y);
        }
        dmVarArr[this.e] = dm.l(ygc.t0, 9, document);
        dmVarArr[this.e].setColorFilter(new PorterDuffColorFilter(xtb.w0(null, xtb.Fi, false), PorterDuff.Mode.SRC_IN));
        if (this.x && (dmVar = dmVarArr[this.e]) != null) {
            dmVar.b(this.y);
        }
        ol.e3(new zha(this, (byte) 0), 2500L);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.B0 && this.w && this.x) {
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
        dm dmVar;
        dm dmVar2;
        Rect bounds = getBounds();
        int w0 = xtb.w0(null, xtb.d6, false);
        Paint paint = this.a;
        if (paint.getColor() != w0) {
            paint.setColor(w0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != w0) {
            paint2.setColor(w0);
        }
        boolean z = this.r;
        float M = ol.M((z ? 48 : 28) + 38 + 6.66f) + this.h.c;
        float f5 = M / 2.0f;
        float M2 = ol.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - f5, bounds.centerY() - M2, bounds.centerX() + f5, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        float f6 = rectF.left;
        float f7 = rectF.top;
        float M3 = ol.M(32.0f);
        float M4 = ol.M(32.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(f6, f7, M3, M4);
        imageReceiver.h(canvas, null);
        this.h.c(ol.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, xtb.w0(null, xtb.G6, false), canvas);
        if (z) {
            float M5 = rectF.right - ol.M(22.66f);
            canvas.drawCircle(M5, rectF.centerY(), ol.M(24.0f), paint2);
            float centerY = rectF.centerY() - ol.M(16.0f);
            float M6 = ol.M(32.0f);
            float M7 = ol.M(32.0f);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.i0(M5 - ol.M(16.0f), centerY, M6, M7);
            imageReceiver2.h(canvas, null);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - ol.M(30.66f)), (int) (rectF.centerY() - ol.M(12.0f)));
        dm[] dmVarArr = this.f;
        if (e >= 1.0f || (dmVar2 = dmVarArr[0]) == null) {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        } else {
            canvas.save();
            f = 24.0f;
            canvas.translate(0.0f, (this.e == 0 ? -1 : 1) * ol.M(9.0f) * e);
            float f8 = 1.0f - e;
            f2 = 1.0f;
            float f9 = (f8 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f9, f9, ol.M(12.0f), ol.M(12.0f));
            dmVar2.setBounds(0, 0, ol.M(24.0f), ol.M(24.0f));
            dmVar2.setAlpha((int) (f8 * 255.0f));
            dmVar2.draw(canvas);
            canvas.restore();
        }
        if (e > 0.0f && (dmVar = dmVarArr[1]) != null) {
            canvas.save();
            canvas.translate(0.0f, (f2 - e) * ol.M(9.0f) * (this.e != 1 ? 1 : -1));
            float f10 = (0.4f * e) + 0.6f;
            canvas.scale(f10, f10, ol.M(f3), ol.M(f3));
            dmVar.setBounds(0, 0, ol.M(f), ol.M(f));
            dmVar.setAlpha((int) (e * f4));
            dmVar.draw(canvas);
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

    public aia(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new dm[2];
        this.n = new RectF();
        this.s = new tm(new zha(this, (byte) 1), 320L, j63.h, 0);
        this.r = false;
        int i = xtb.d6;
        paint.setColor(xtb.w0(null, i, false));
        paint2.setColor(xtb.w0(null, i, false));
        paint2.setShadowLayer(ol.M(2.33f), 0.0f, ol.M(2.0f), xtb.p1(0.18f, -16777216));
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.q(user);
        imageReceiver.U(user, oc0Var, null);
        imageReceiver.q0(ol.M(16.0f));
        d();
        this.h = new nqb(mhc.r(user), 14.0f, null);
    }
}
