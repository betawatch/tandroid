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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fq0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public mub h;
    public TL_keyboard.KeyboardInlineButton i;
    public rr0 j;
    public pr0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public lh6 r;
    public tv9 s;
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
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, rxb rxbVar, uha uhaVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = bm.M(Math.min(6.75f, doa.U0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = bm.M(doa.U0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = bm.M(doa.U0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        boolean z4 = true;
        canvas.drawPath(this.n, uhaVar.b(1.0f, 1));
        pr0 pr0Var = this.k;
        int a = pr0Var != null ? pr0Var.a() : 1;
        if (a != 1) {
            int F = zs8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(vxb.p1(0.7f, vxb.u0(vxb.Ml, rxbVar)));
            } else if (F == 2) {
                paint.setColor(vxb.p1(0.7f, vxb.u0(vxb.Ol, rxbVar)));
            } else if (F == 3) {
                paint.setColor(vxb.p1(0.7f, vxb.u0(vxb.Nl, rxbVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        canvas.save();
        canvas.clipPath(this.n);
        lh6 lh6Var = this.r;
        if (z) {
            if (lh6Var == null) {
                lh6 lh6Var2 = new lh6();
                this.r = lh6Var2;
                lh6Var2.k(5.5f);
                lh6 lh6Var3 = this.r;
                lh6Var3.D = true;
                lh6Var3.x.setStrokeWidth(bm.O(1.25f));
            } else if (lh6Var.c() || this.r.d()) {
                lh6 lh6Var4 = this.r;
                lh6Var4.b = -1L;
                lh6Var4.c = -1L;
            }
        } else if (lh6Var != null && !lh6Var.d() && !this.r.c()) {
            this.r.a();
        }
        lh6 lh6Var5 = this.r;
        if (lh6Var5 == null || !(z || lh6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(bm.O(0.625f), bm.O(0.625f));
            this.r.j(fArr);
            this.r.f(rectF2);
            int p1 = z3 ? vxb.p1(0.125f, vxb.u0(vxb.Ba, rxbVar)) : vxb.u0(vxb.Yc, rxbVar);
            this.r.h(vxb.p1(1.0f, p1), vxb.p1(2.5f, p1), vxb.p1(3.0f, p1), vxb.p1(10.0f, p1));
            this.r.setAlpha(ov7.d4);
            this.r.draw(canvas);
        }
        tv9 tv9Var = this.s;
        if (tv9Var != null) {
            tv9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(ov7.d4);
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
                this.t.setAlpha(this.m ? 128 : ov7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - bm.M(15.0f)) - M4);
            this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) yqb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable Q0 = vxb.Q0("drawableBotLock", rxbVar);
                    rg0.s(Q0, (((int) rectF.right) - bm.M(3.0f)) - Q0.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                    Q0.draw(canvas);
                }
            } else if (yqb.b(this.i)) {
                Drawable Q02 = vxb.Q0("drawableBotWebView", rxbVar);
                rg0.s(Q02, (((int) rectF.right) - bm.M(3.0f)) - Q02.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                Q02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable Q03 = sc6.r(tL_inlineButtonTypeUrl.url) ? vxb.Q0("drawableBotWebView", rxbVar) : this.l ? vxb.Q0("drawable_botInvite", rxbVar) : vxb.Q0("drawableBotLink", rxbVar);
                rg0.s(Q03, (((int) rectF.right) - bm.M(3.0f)) - Q03.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                Q03.draw(canvas);
            } else if (yqb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || yqb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable Q04 = vxb.Q0("drawableBotInline", rxbVar);
                rg0.s(Q04, (((int) rectF.right) - bm.M(3.0f)) - Q04.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                Q04.draw(canvas);
            } else if (yqb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                rg0.s(vxb.q4, (((int) rectF.right) - bm.M(5.0f)) - vxb.q4.getIntrinsicWidth(), rectF.top + bm.M(4.0f));
                vxb.q4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (bm.M(20.0f) / 2.0f));
        int i2 = (int) y;
        this.u.setBounds(i2, centerY2, bm.M(20.0f) + i2, bm.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : ov7.d4);
        this.u.draw(canvas);
        y += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - bm.M(15.0f)) - M4);
        this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) yqb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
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
        return go4.z(1.0f, this.w, 0.04f, 0.96f);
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
