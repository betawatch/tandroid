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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tp0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public nqb h;
    public TL_keyboard.KeyboardInlineButton i;
    public fr0 j;
    public dr0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public ve6 r;
    public eg0 s;
    public Drawable t;
    public dm u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public tp0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, stb stbVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = ol.M(Math.min(6.75f, mka.T0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = ol.M(mka.T0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = ol.M(mka.T0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.n, xtb.U0("paintChatActionBackground", stbVar));
        dr0 dr0Var = this.k;
        boolean z4 = true;
        int a = dr0Var != null ? dr0Var.a() : 1;
        if (a != 1) {
            int F = op8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(xtb.p1(0.7f, xtb.v0(xtb.Ul, stbVar)));
            } else if (F == 2) {
                paint.setColor(xtb.p1(0.7f, xtb.v0(xtb.Wl, stbVar)));
            } else if (F == 3) {
                paint.setColor(xtb.p1(0.7f, xtb.v0(xtb.Vl, stbVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        if ((stbVar != null ? stbVar.h() : xtb.b1()) && (a == 1 || (stbVar != null && stbVar.b()))) {
            canvas.drawPath(this.n, xtb.h2);
        }
        canvas.save();
        canvas.clipPath(this.n);
        ve6 ve6Var = this.r;
        if (z) {
            if (ve6Var == null) {
                ve6 ve6Var2 = new ve6();
                this.r = ve6Var2;
                ve6Var2.j(5.5f);
                ve6 ve6Var3 = this.r;
                ve6Var3.D = true;
                ve6Var3.x.setStrokeWidth(ol.O(1.25f));
            } else if (ve6Var.c() || this.r.d()) {
                ve6 ve6Var4 = this.r;
                ve6Var4.b = -1L;
                ve6Var4.c = -1L;
            }
        } else if (ve6Var != null && !ve6Var.d() && !this.r.c()) {
            this.r.a();
        }
        ve6 ve6Var5 = this.r;
        if (ve6Var5 == null || !(z || ve6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(ol.O(0.625f), ol.O(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            int p1 = z3 ? xtb.p1(0.125f, xtb.v0(xtb.Ha, stbVar)) : xtb.v0(xtb.ed, stbVar);
            this.r.g(xtb.p1(1.0f, p1), xtb.p1(2.5f, p1), xtb.p1(3.0f, p1), xtb.p1(10.0f, p1));
            this.r.setAlpha(es7.d4);
            this.r.draw(canvas);
        }
        eg0 eg0Var = this.s;
        if (eg0Var != null) {
            eg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(es7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : ol.M(26.0f);
        float z5 = cq1.z(rectF.width() - (this.h.j() + (this.t != null ? ol.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (ol.M(24.0f) / 2.0f));
                int i = (int) z5;
                this.t.setBounds(i, centerY, ol.M(24.0f) + i, ol.M(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : es7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - ol.M(15.0f)) - M4);
            this.h.f(canvas, z5, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable Q0 = xtb.Q0("drawableBotLock", stbVar);
                    gg0.t(Q0, (((int) rectF.right) - ol.M(3.0f)) - Q0.getIntrinsicWidth(), rectF.top + ol.M(3.0f));
                    Q0.draw(canvas);
                }
            } else if (anb.b(this.i)) {
                Drawable Q02 = xtb.Q0("drawableBotWebView", stbVar);
                gg0.t(Q02, (((int) rectF.right) - ol.M(3.0f)) - Q02.getIntrinsicWidth(), rectF.top + ol.M(3.0f));
                Q02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable Q03 = ca6.q(tL_inlineButtonTypeUrl.url) ? xtb.Q0("drawableBotWebView", stbVar) : this.l ? xtb.Q0("drawable_botInvite", stbVar) : xtb.Q0("drawableBotLink", stbVar);
                gg0.t(Q03, (((int) rectF.right) - ol.M(3.0f)) - Q03.getIntrinsicWidth(), rectF.top + ol.M(3.0f));
                Q03.draw(canvas);
            } else if (anb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || anb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable Q04 = xtb.Q0("drawableBotInline", stbVar);
                gg0.t(Q04, (((int) rectF.right) - ol.M(3.0f)) - Q04.getIntrinsicWidth(), rectF.top + ol.M(3.0f));
                Q04.draw(canvas);
            } else if (anb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                gg0.t(xtb.w4, (((int) rectF.right) - ol.M(5.0f)) - xtb.w4.getIntrinsicWidth(), rectF.top + ol.M(4.0f));
                xtb.w4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (ol.M(20.0f) / 2.0f));
        int i2 = (int) z5;
        this.u.setBounds(i2, centerY2, ol.M(20.0f) + i2, ol.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : es7.d4);
        this.u.draw(canvas);
        z5 += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - ol.M(15.0f)) - M4);
        this.h.f(canvas, z5, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / ol.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return jg4.A(1.0f, this.w, 0.04f, 0.96f);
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
                z00.o(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
