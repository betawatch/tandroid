// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fq0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public xub h;
    public TL_keyboard.KeyboardInlineButton i;
    public rr0 j;
    public pr0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public qh6 r;
    public zv9 s;
    public Drawable t;
    public qm u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public fq0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, cyb cybVar, aia aiaVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = bm.M(Math.min(6.75f, joa.U0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = bm.M(joa.U0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = bm.M(joa.U0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        boolean z4 = true;
        canvas.drawPath(this.n, aiaVar.b(1.0f, 1));
        pr0 pr0Var = this.k;
        int a = pr0Var != null ? pr0Var.a() : 1;
        if (a != 1) {
            int F = ft8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(gyb.p1(0.7f, gyb.u0(gyb.Ml, cybVar)));
            } else if (F == 2) {
                paint.setColor(gyb.p1(0.7f, gyb.u0(gyb.Ol, cybVar)));
            } else if (F == 3) {
                paint.setColor(gyb.p1(0.7f, gyb.u0(gyb.Nl, cybVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        canvas.save();
        canvas.clipPath(this.n);
        qh6 qh6Var = this.r;
        if (z) {
            if (qh6Var == null) {
                qh6 qh6Var2 = new qh6();
                this.r = qh6Var2;
                qh6Var2.k(5.5f);
                qh6 qh6Var3 = this.r;
                qh6Var3.D = true;
                qh6Var3.x.setStrokeWidth(bm.O(1.25f));
            } else if (qh6Var.c() || this.r.d()) {
                qh6 qh6Var4 = this.r;
                qh6Var4.b = -1L;
                qh6Var4.c = -1L;
            }
        } else if (qh6Var != null && !qh6Var.d() && !this.r.c()) {
            this.r.a();
        }
        qh6 qh6Var5 = this.r;
        if (qh6Var5 == null || !(z || qh6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(bm.O(0.625f), bm.O(0.625f));
            this.r.j(fArr);
            this.r.f(rectF2);
            int p1 = z3 ? gyb.p1(0.125f, gyb.u0(gyb.Ba, cybVar)) : gyb.u0(gyb.Yc, cybVar);
            this.r.h(gyb.p1(1.0f, p1), gyb.p1(2.5f, p1), gyb.p1(3.0f, p1), gyb.p1(10.0f, p1));
            this.r.setAlpha(uv7.d4);
            this.r.draw(canvas);
        }
        zv9 zv9Var = this.s;
        if (zv9Var != null) {
            zv9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(uv7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : bm.M(26.0f);
        float y = ds1.y(rectF.width() - (this.h.j() + (this.t != null ? bm.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (bm.M(24.0f) / 2.0f));
                int i = (int) y;
                this.t.setBounds(i, centerY, bm.M(24.0f) + i, bm.M(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : uv7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - bm.M(15.0f)) - M4);
            this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) lrb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable Q0 = gyb.Q0("drawableBotLock", cybVar);
                    rg0.s(Q0, (((int) rectF.right) - bm.M(3.0f)) - Q0.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                    Q0.draw(canvas);
                }
            } else if (lrb.b(this.i)) {
                Drawable Q02 = gyb.Q0("drawableBotWebView", cybVar);
                rg0.s(Q02, (((int) rectF.right) - bm.M(3.0f)) - Q02.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                Q02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable Q03 = xc6.r(tL_inlineButtonTypeUrl.url) ? gyb.Q0("drawableBotWebView", cybVar) : this.l ? gyb.Q0("drawable_botInvite", cybVar) : gyb.Q0("drawableBotLink", cybVar);
                rg0.s(Q03, (((int) rectF.right) - bm.M(3.0f)) - Q03.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                Q03.draw(canvas);
            } else if (lrb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || lrb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable Q04 = gyb.Q0("drawableBotInline", cybVar);
                rg0.s(Q04, (((int) rectF.right) - bm.M(3.0f)) - Q04.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                Q04.draw(canvas);
            } else if (lrb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                rg0.s(gyb.q4, (((int) rectF.right) - bm.M(5.0f)) - gyb.q4.getIntrinsicWidth(), rectF.top + bm.M(4.0f));
                gyb.q4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (bm.M(20.0f) / 2.0f));
        int i2 = (int) y;
        this.u.setBounds(i2, centerY2, bm.M(20.0f) + i2, bm.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : uv7.d4);
        this.u.draw(canvas);
        y += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - bm.M(15.0f)) - M4);
        this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) lrb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / bm.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return jo4.z(1.0f, this.w, 0.04f, 0.96f);
    }

    public final void c(boolean z) {
        ValueAnimator valueAnimator;
        if (this.v != z) {
            this.v = z;
            this.a.run();
            if (z && (valueAnimator = this.x) != null) {
                valueAnimator.removeAllListeners();
                this.x.cancel();
            }
            if (z) {
                return;
            }
            float f = this.w;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new g0(this, (byte) 17));
                this.x.addListener(new h0(this, (byte) 24));
                o40.p(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
