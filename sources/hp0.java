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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hp0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public spb h;
    public TL_keyboard.KeyboardInlineButton i;
    public tq0 j;
    public rq0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public be6 r;
    public rf0 s;
    public Drawable t;
    public vl u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public hp0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, ysb ysbVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = gl.M(Math.min(6.75f, vja.U0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = gl.M(vja.U0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = gl.M(vja.U0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.n, ctb.U0("paintChatActionBackground", ysbVar));
        rq0 rq0Var = this.k;
        boolean z4 = true;
        int a = rq0Var != null ? rq0Var.a() : 1;
        if (a != 1) {
            int F = yo8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(ctb.p1(0.7f, ctb.v0(ctb.Ul, ysbVar)));
            } else if (F == 2) {
                paint.setColor(ctb.p1(0.7f, ctb.v0(ctb.Wl, ysbVar)));
            } else if (F == 3) {
                paint.setColor(ctb.p1(0.7f, ctb.v0(ctb.Vl, ysbVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        if ((ysbVar != null ? ysbVar.h() : ctb.b1()) && (a == 1 || (ysbVar != null && ysbVar.b()))) {
            canvas.drawPath(this.n, ctb.h2);
        }
        canvas.save();
        canvas.clipPath(this.n);
        be6 be6Var = this.r;
        if (z) {
            if (be6Var == null) {
                be6 be6Var2 = new be6();
                this.r = be6Var2;
                be6Var2.j(5.5f);
                be6 be6Var3 = this.r;
                be6Var3.D = true;
                be6Var3.x.setStrokeWidth(gl.O(1.25f));
            } else if (be6Var.c() || this.r.d()) {
                be6 be6Var4 = this.r;
                be6Var4.b = -1L;
                be6Var4.c = -1L;
            }
        } else if (be6Var != null && !be6Var.d() && !this.r.c()) {
            this.r.a();
        }
        be6 be6Var5 = this.r;
        if (be6Var5 == null || !(z || be6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(gl.O(0.625f), gl.O(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            int p1 = z3 ? ctb.p1(0.125f, ctb.v0(ctb.Ha, ysbVar)) : ctb.v0(ctb.ed, ysbVar);
            this.r.g(ctb.p1(1.0f, p1), ctb.p1(2.5f, p1), ctb.p1(3.0f, p1), ctb.p1(10.0f, p1));
            this.r.setAlpha(nr7.d4);
            this.r.draw(canvas);
        }
        rf0 rf0Var = this.s;
        if (rf0Var != null) {
            rf0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(nr7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : gl.M(26.0f);
        float z5 = pp1.z(rectF.width() - (this.h.j() + (this.t != null ? gl.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (gl.M(24.0f) / 2.0f));
                int i = (int) z5;
                this.t.setBounds(i, centerY, gl.M(24.0f) + i, gl.M(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : nr7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - gl.M(15.0f)) - M4);
            this.h.f(canvas, z5, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) gmb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable Q0 = ctb.Q0("drawableBotLock", ysbVar);
                    tf0.t(Q0, (((int) rectF.right) - gl.M(3.0f)) - Q0.getIntrinsicWidth(), rectF.top + gl.M(3.0f));
                    Q0.draw(canvas);
                }
            } else if (gmb.b(this.i)) {
                Drawable Q02 = ctb.Q0("drawableBotWebView", ysbVar);
                tf0.t(Q02, (((int) rectF.right) - gl.M(3.0f)) - Q02.getIntrinsicWidth(), rectF.top + gl.M(3.0f));
                Q02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable Q03 = i96.q(tL_inlineButtonTypeUrl.url) ? ctb.Q0("drawableBotWebView", ysbVar) : this.l ? ctb.Q0("drawable_botInvite", ysbVar) : ctb.Q0("drawableBotLink", ysbVar);
                tf0.t(Q03, (((int) rectF.right) - gl.M(3.0f)) - Q03.getIntrinsicWidth(), rectF.top + gl.M(3.0f));
                Q03.draw(canvas);
            } else if (gmb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || gmb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable Q04 = ctb.Q0("drawableBotInline", ysbVar);
                tf0.t(Q04, (((int) rectF.right) - gl.M(3.0f)) - Q04.getIntrinsicWidth(), rectF.top + gl.M(3.0f));
                Q04.draw(canvas);
            } else if (gmb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                tf0.t(ctb.w4, (((int) rectF.right) - gl.M(5.0f)) - ctb.w4.getIntrinsicWidth(), rectF.top + gl.M(4.0f));
                ctb.w4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (gl.M(20.0f) / 2.0f));
        int i2 = (int) z5;
        this.u.setBounds(i2, centerY2, gl.M(20.0f) + i2, gl.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : nr7.d4);
        this.u.draw(canvas);
        z5 += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - gl.M(15.0f)) - M4);
        this.h.f(canvas, z5, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) gmb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / gl.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return of4.A(1.0f, this.w, 0.04f, 0.96f);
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
                m00.o(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
