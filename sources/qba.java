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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qba extends Drawable implements uz, fq7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final en[] f;
    public final tre h;
    public final RectF n;
    public final boolean r;
    public final un s;
    public boolean w;
    public boolean x;
    public p39 y;

    public qba(w8d w8dVar, dsb dsbVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new en[2];
        this.n = new RectF();
        this.s = new un(new pba(this, (byte) 1), 320L, q33.h, 0);
        this.r = true;
        int i = eve.X5;
        paint.setColor(eve.v0(null, i, false));
        paint2.setColor(eve.v0(null, i, false));
        paint2.setShadowLayer(pm.M(2.33f), 0.0f, pm.M(2.0f), eve.q1(0.18f, -16777216));
        md0 md0Var = new md0((ave) null);
        md0Var.p(w8dVar);
        imageReceiver.S(w8dVar, md0Var, null);
        imageReceiver.o0(pm.M(16.0f));
        imageReceiver2.X(vo5.b(dsbVar), "120_120", vo5.c(sc4.y(dsbVar.thumbs, jq7.E1, false, null, false), dsbVar), "120_120", iuh.f(dsbVar.thumbs, eve.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new tre(hif.r(w8dVar), 14.0f, null);
    }

    @Override // uz
    public final void a(p39 p39Var) {
        this.y = p39Var;
        this.d.n0(p39Var);
        this.c.n0(p39Var);
    }

    @Override // uz
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.J();
        this.d.J();
        jq7.f(yhf.w0).n(this, jq7.E1);
        en[] enVarArr = this.f;
        en enVar = enVarArr[0];
        if (enVar != null) {
            enVar.o(this.y);
        }
        en enVar2 = enVarArr[1];
        if (enVar2 != null) {
            enVar2.o(this.y);
        }
    }

    @Override // uz
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.H();
        this.d.H();
        jq7.f(yhf.w0).b(this, jq7.E1);
        en[] enVarArr = this.f;
        en enVar = enVarArr[0];
        if (enVar != null) {
            enVar.b(this.y);
        }
        en enVar2 = enVarArr[1];
        if (enVar2 != null) {
            enVar2.b(this.y);
        }
    }

    public final void d() {
        en enVar;
        jpd o0 = ut6.e0(yhf.w0).o0(new g5c(), false);
        if (o0 == null || o0.documents.isEmpty()) {
            this.w = true;
            return;
        }
        dsb dsbVar = o0.documents.get((int) Math.floor(Math.random() * o0.documents.size()));
        int i = 1 - this.e;
        this.e = i;
        en[] enVarArr = this.f;
        en enVar2 = enVarArr[i];
        if (enVar2 != null) {
            enVar2.o(this.y);
        }
        enVarArr[this.e] = en.l(yhf.w0, 9, dsbVar);
        enVarArr[this.e].setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.xi, false), PorterDuff.Mode.SRC_IN));
        if (this.x && (enVar = enVarArr[this.e]) != null) {
            enVar.b(this.y);
        }
        pm.i3(new pba(this, (byte) 0), 2500L);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.D0 && this.w && this.x) {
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
        en enVar;
        en enVar2;
        Rect bounds = getBounds();
        int v0 = eve.v0(null, eve.X5, false);
        Paint paint = this.a;
        if (paint.getColor() != v0) {
            paint.setColor(v0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != v0) {
            paint2.setColor(v0);
        }
        boolean z = this.r;
        float M = pm.M((z ? 48 : 28) + 38 + 6.66f) + this.h.c;
        float f5 = M / 2.0f;
        float M2 = pm.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - f5, bounds.centerY() - M2, bounds.centerX() + f5, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        float f6 = rectF.left;
        float f7 = rectF.top;
        float M3 = pm.M(32.0f);
        float M4 = pm.M(32.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(f6, f7, M3, M4);
        imageReceiver.g(canvas);
        this.h.c(pm.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, eve.v0(null, eve.A6, false), canvas);
        if (z) {
            float M5 = rectF.right - pm.M(22.66f);
            canvas.drawCircle(M5, rectF.centerY(), pm.M(24.0f), paint2);
            float centerY = rectF.centerY() - pm.M(16.0f);
            float M6 = pm.M(32.0f);
            float M7 = pm.M(32.0f);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.g0(M5 - pm.M(16.0f), centerY, M6, M7);
            imageReceiver2.g(canvas);
            return;
        }
        float f8 = this.s.f(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - pm.M(30.66f)), (int) (rectF.centerY() - pm.M(12.0f)));
        en[] enVarArr = this.f;
        if (f8 >= 1.0f || (enVar2 = enVarArr[0]) == null) {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        } else {
            canvas.save();
            f = 24.0f;
            canvas.translate(0.0f, (this.e == 0 ? -1 : 1) * pm.M(9.0f) * f8);
            float f9 = 1.0f - f8;
            f2 = 1.0f;
            float f10 = (f9 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f10, f10, pm.M(12.0f), pm.M(12.0f));
            enVar2.setBounds(0, 0, pm.M(24.0f), pm.M(24.0f));
            enVar2.setAlpha((int) (f9 * 255.0f));
            enVar2.draw(canvas);
            canvas.restore();
        }
        if (f8 > 0.0f && (enVar = enVarArr[1]) != null) {
            canvas.save();
            canvas.translate(0.0f, (f2 - f8) * pm.M(9.0f) * (this.e != 1 ? 1 : -1));
            float f11 = (0.4f * f8) + 0.6f;
            canvas.scale(f11, f11, pm.M(f3), pm.M(f3));
            enVar.setBounds(0, 0, pm.M(f), pm.M(f));
            enVar.setAlpha((int) (f8 * f4));
            enVar.draw(canvas);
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

    public qba(w8d w8dVar) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new en[2];
        this.n = new RectF();
        this.s = new un(new pba(this, (byte) 1), 320L, q33.h, 0);
        this.r = false;
        int i = eve.X5;
        paint.setColor(eve.v0(null, i, false));
        paint2.setColor(eve.v0(null, i, false));
        paint2.setShadowLayer(pm.M(2.33f), 0.0f, pm.M(2.0f), eve.q1(0.18f, -16777216));
        md0 md0Var = new md0((ave) null);
        md0Var.p(w8dVar);
        imageReceiver.S(w8dVar, md0Var, null);
        imageReceiver.o0(pm.M(16.0f));
        d();
        this.h = new tre(hif.r(w8dVar), 14.0f, null);
    }
}
