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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eq0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public dtb h;
    public TL_keyboard.KeyboardInlineButton i;
    public qr0 j;
    public or0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public qg6 r;
    public pg0 s;
    public Drawable t;
    public qm u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public eq0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, iwb iwbVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = bm.M(Math.min(6.75f, bna.T0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = bm.M(bna.T0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = bm.M(bna.T0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.n, nwb.V0("paintChatActionBackground", iwbVar));
        or0 or0Var = this.k;
        boolean z4 = true;
        int a = or0Var != null ? or0Var.a() : 1;
        if (a != 1) {
            int F = js8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(nwb.r1(0.7f, nwb.w0(nwb.Sl, iwbVar)));
            } else if (F == 2) {
                paint.setColor(nwb.r1(0.7f, nwb.w0(nwb.Ul, iwbVar)));
            } else if (F == 3) {
                paint.setColor(nwb.r1(0.7f, nwb.w0(nwb.Tl, iwbVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        if ((iwbVar != null ? iwbVar.h() : nwb.d1()) && (a == 1 || (iwbVar != null && iwbVar.b()))) {
            canvas.drawPath(this.n, nwb.h2);
        }
        canvas.save();
        canvas.clipPath(this.n);
        qg6 qg6Var = this.r;
        if (z) {
            if (qg6Var == null) {
                qg6 qg6Var2 = new qg6();
                this.r = qg6Var2;
                qg6Var2.j(5.5f);
                qg6 qg6Var3 = this.r;
                qg6Var3.D = true;
                qg6Var3.x.setStrokeWidth(bm.O(1.25f));
            } else if (qg6Var.c() || this.r.d()) {
                qg6 qg6Var4 = this.r;
                qg6Var4.b = -1L;
                qg6Var4.c = -1L;
            }
        } else if (qg6Var != null && !qg6Var.d() && !this.r.c()) {
            this.r.a();
        }
        qg6 qg6Var5 = this.r;
        if (qg6Var5 == null || !(z || qg6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(bm.O(0.625f), bm.O(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            int r1 = z3 ? nwb.r1(0.125f, nwb.w0(nwb.Ha, iwbVar)) : nwb.w0(nwb.ed, iwbVar);
            this.r.g(nwb.r1(1.0f, r1), nwb.r1(2.5f, r1), nwb.r1(3.0f, r1), nwb.r1(10.0f, r1));
            this.r.setAlpha(dv7.d4);
            this.r.draw(canvas);
        }
        pg0 pg0Var = this.s;
        if (pg0Var != null) {
            pg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(dv7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : bm.M(26.0f);
        float y = nq1.y(rectF.width() - (this.h.j() + (this.t != null ? bm.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (bm.M(24.0f) / 2.0f));
                int i = (int) y;
                this.t.setBounds(i, centerY, bm.M(24.0f) + i, bm.M(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : dv7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - bm.M(15.0f)) - M4);
            this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rpb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable R0 = nwb.R0("drawableBotLock", iwbVar);
                    rg0.s(R0, (((int) rectF.right) - bm.M(3.0f)) - R0.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                    R0.draw(canvas);
                }
            } else if (rpb.b(this.i)) {
                Drawable R02 = nwb.R0("drawableBotWebView", iwbVar);
                rg0.s(R02, (((int) rectF.right) - bm.M(3.0f)) - R02.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                R02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable R03 = xb6.q(tL_inlineButtonTypeUrl.url) ? nwb.R0("drawableBotWebView", iwbVar) : this.l ? nwb.R0("drawable_botInvite", iwbVar) : nwb.R0("drawableBotLink", iwbVar);
                rg0.s(R03, (((int) rectF.right) - bm.M(3.0f)) - R03.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                R03.draw(canvas);
            } else if (rpb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rpb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable R04 = nwb.R0("drawableBotInline", iwbVar);
                rg0.s(R04, (((int) rectF.right) - bm.M(3.0f)) - R04.getIntrinsicWidth(), rectF.top + bm.M(3.0f));
                R04.draw(canvas);
            } else if (rpb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                rg0.s(nwb.w4, (((int) rectF.right) - bm.M(5.0f)) - nwb.w4.getIntrinsicWidth(), rectF.top + bm.M(4.0f));
                nwb.w4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (bm.M(20.0f) / 2.0f));
        int i2 = (int) y;
        this.u.setBounds(i2, centerY2, bm.M(20.0f) + i2, bm.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : dv7.d4);
        this.u.draw(canvas);
        y += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - bm.M(15.0f)) - M4);
        this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) rpb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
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
        return bh4.A(1.0f, this.w, 0.04f, 0.96f);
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
                ofFloat.addUpdateListener(new g0(this, (byte) 18));
                this.x.addListener(new h0(this, (byte) 24));
                k10.o(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
