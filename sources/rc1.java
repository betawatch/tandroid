// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class rc1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public qnb D0;
    public final Paint E;
    public qnb E0;
    public final LinearGradient F;
    private Path F0;
    public final Matrix G;
    public Paint G0;
    public Bitmap H;
    private Path H0;
    public final TextPaint I;
    public float[] I0;
    public final Paint J;
    private final Path J0;
    public final FrameLayout K;
    public boolean K0;
    public final rpa L;
    public int L0;
    public final nz5 M;
    public final mn M0;
    public nc1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final tm0 P;
    public Paint P0;
    public final xm0 Q;
    public RadialGradient Q0;
    public final xm0 R;
    public Matrix R0;
    public final xm0 S;
    public final xm0 T;
    public xm0 U;
    public int V;
    public boolean W;
    public wqb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final tgb c;
    public int c0;
    public final tgb d;
    public final jc1 d0;
    public final Paint e;
    public boolean e0;
    public final lc1 f;
    public final v51 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public lm0 h0;
    public jm0 i0;
    public rfc j0;
    public rfc k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final go2 n;
    public final jc1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final oc1 r;
    public Bitmap r0;
    public final FrameLayout s;
    public BitmapShader s0;
    public Matrix t0;
    public Paint u0;
    public final mn v0;
    public final jo w;
    public int w0;
    public int x;
    public float x0;
    public long y;
    public boolean y0;
    public final RectF z0;

    public rc1(Context context, FrameLayout frameLayout, rpa rpaVar, FrameLayout frameLayout2, wqb wqbVar, tm0 tm0Var) {
        super(context);
        tgb tgbVar = new tgb();
        this.c = tgbVar;
        tgb tgbVar2 = new tgb();
        this.d = tgbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.E = paint2;
        byte b = 0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, hm.L(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        this.I = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.J = paint3;
        this.O = -4;
        this.V = aec.t0;
        this.d0 = new jc1(this, b);
        this.f0 = new v51(this, 1.0f, 3.0f);
        this.n0 = new jc1(this, (byte) 1);
        r53 r53Var = r53.h;
        this.v0 = new mn(this, 0L, 300L, r53Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new mn(500L, this, r53Var);
        this.a = wqbVar;
        this.K = frameLayout;
        this.L = rpaVar;
        this.b = frameLayout2;
        this.P = tm0Var;
        this.S = new xm0(tm0Var, this, 0, !g());
        this.T = new xm0(tm0Var, this, 8, false);
        this.R = new xm0(tm0Var, this, 9, false);
        tgbVar.l = true;
        int i = brb.d6;
        float f = 0.0f;
        tgbVar.a = new kc1(wqbVar, i, f, b);
        tgbVar.a();
        tgbVar.g.setColor(0);
        tgbVar.invalidateSelf();
        tgbVar2.l = true;
        tgbVar2.a = new kc1(wqbVar, i, f, (byte) 1);
        tgbVar2.a();
        tgbVar2.g.setColor(0);
        tgbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.M = new nz5(frameLayout, false, new zf2(this, (byte) 11));
        lc1 lc1Var = new lc1(this, context, rpaVar, getEditTextStyle(), new f73(), wqbVar, tm0Var);
        this.f = lc1Var;
        lc1Var.T = true;
        lc1Var.getEditText().addTextChangedListener(new gj());
        lc1Var.setFocusable(true);
        lc1Var.setFocusableInTouchMode(true);
        lc1Var.getEditText().r0 = true;
        lc1Var.getEditText().t0 = new c(this, (byte) 22);
        lc1Var.getEditText().setSupportRtlHint(true);
        this.Q = new xm0(tm0Var, lc1Var.getEditText(), g() ? 1 : 2, false);
        lc1Var.getEditText().setHintColor(-1);
        lc1Var.getEditText().r(nd6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        lc1Var.getEditText().setTranslationX(hm.L(-26.0f));
        boolean z = this instanceof zd8;
        if (z) {
            lc1Var.getEditText().setGravity(48);
        }
        lc1Var.getEmojiButton().setAlpha(0.0f);
        lc1Var.getEmojiButton().setTranslationY(hm.L(z ? 1.0f : -1.0f));
        lc1Var.setTranslationY(hm.L(z ? 1.0f : -1.0f));
        lc1Var.getEditText().addTextChangedListener(new mc1(this));
        lc1Var.getEditText().setLinkTextColor(-1);
        addView(lc1Var, dve.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        oc1 oc1Var = new oc1(context);
        this.r = oc1Var;
        s1f.b(oc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        asb.x(this, mutate, brb.U5, null, PorterDuff.Mode.SRC_IN);
        go2 go2Var = new go2(brb.K(hm.L(18.0f), brb.v0(brb.qg, wqbVar)), mutate, 0, hm.L(1.0f));
        this.n = go2Var;
        int L = hm.L(36.0f);
        int L2 = hm.L(36.0f);
        go2Var.h = L;
        go2Var.n = L2;
        oc1Var.setImageDrawable(go2Var);
        oc1Var.setScaleType(ImageView.ScaleType.CENTER);
        oc1Var.setContentDescription(nd6.M0(2131751287, null));
        oc1Var.setAlpha(0.0f);
        oc1Var.setVisibility(8);
        oc1Var.setOnClickListener(new l81(this, (byte) 4));
        addView(oc1Var, dve.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        jo joVar = new jo(context, false, true, true);
        this.w = joVar;
        joVar.setGravity(17);
        joVar.setTextSize(hm.L(15.0f));
        joVar.setTextColor(-1);
        joVar.b(0.4f, 320L, r53Var);
        joVar.setTypeface(hm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(hm.L(2.0f));
        frameLayout3.addView(joVar, dve.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, dve.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return hm.n;
    }

    public int b() {
        return 0;
    }

    public abstract void c(boolean z);

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f.clearFocus();
    }

    public abstract void d(boolean z);

    /* JADX WARN: Code restructure failed: missing block: B:37:0x021c, code lost:
    
        if ((r2 <= 0.0f ? r10 : 0) != (r11 <= 0.0f ? r10 : 0)) goto L64;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatchDraw(Canvas canvas) {
        float f;
        rc1 rc1Var;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        RectF rectF2;
        xm0 xm0Var;
        xm0 xm0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.y0) {
            return;
        }
        lc1 lc1Var = this.f;
        int height = lc1Var.getHeight();
        int L = this.K0 ? hm.L(44.0f) : this.p0 ? Math.max(hm.L(44.0f), height) : Math.min(hm.L(82.0f), height);
        if (!this.K0 && this.C0) {
            L += hm.L(50.0f);
        }
        float f7 = L;
        int e = (int) this.v0.e(false, f7);
        if (e != this.w0) {
            r(e);
            rfc rfcVar = this.j0;
            if (rfcVar != null) {
                rfcVar.a(Integer.valueOf(e));
            }
            this.w0 = L;
        }
        y();
        int L2 = hm.L(7.0f);
        int L3 = hm.L(8.0f);
        boolean z = this instanceof zd8;
        RectF rectF4 = this.B0;
        RectF rectF5 = this.A0;
        if (z) {
            if (!this.K0) {
                float R1 = hm.R1(hm.N(-1.0f), hm.N(1.0f), this.o0);
                gv3 editText = lc1Var.getEditText();
                this.x0 = R1;
                editText.setTranslationY(R1);
            }
            float f8 = L2;
            float f9 = L3;
            rectF5.set(f8, f9, getWidth() - L2, L3 + e);
            rectF4.set(f8, f9, getWidth() - L2, hm.L(24.0f) + r4);
            f = 82.0f;
        } else {
            f = 82.0f;
            float R12 = (hm.R1(hm.N(1.0f), hm.N(-1.0f), this.o0) + f7) - e;
            if (Math.abs(this.x0 - R12) >= 1.0f && !this.K0) {
                gv3 editText2 = lc1Var.getEditText();
                this.x0 = R12;
                editText2.setTranslationY(R12);
            }
            rectF5.set(L2, (getHeight() - L3) - e, getWidth() - L2, getHeight() - L3);
            rectF4.set(0.0f, (getHeight() - e) - hm.L(24.0f), getWidth(), getHeight());
        }
        canvas2.save();
        float a = this.f0.a(0.018f);
        canvas2.scale(a, a, rectF5.centerX(), rectF5.centerY());
        float U1 = hm.U1(this.o0 * 0.0f, hm.L(21.0f), 0);
        lm0 lm0Var = this.h0;
        if (lm0Var != null) {
            if (this.i0 == null) {
                jm0 c = lm0Var.c(this, null, false);
                c.q(swd.i(this.a));
                c.r(hm.L(5.0f));
                c.s(hm.L(22.0f));
                this.i0 = c;
            }
            Rect rect = hm.Q;
            rectF5.round(rect);
            rect.inset(-hm.U1(this.o0, hm.L(1.0f), hm.L(5.0f)), -hm.L(5.0f));
            this.i0.setBounds(rect);
            this.i0.draw(canvas2);
            rc1Var = this;
            rectF = rectF5;
            f2 = U1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            xm0 xm0Var3 = this.S;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(xm0Var3, canvas, rectF5, U1, false, 0.0f, 0.0f, true);
                rc1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = U1;
                paint2.setAlpha(hm.U1(rc1Var.o0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                rc1Var = this;
                rectF = rectF5;
                f2 = U1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = xm0Var3.d();
                if (d[1] == null) {
                    paint2.setAlpha(128);
                    canvas2.drawRoundRect(rectF, f2, f2, paint2);
                } else {
                    Paint paint3 = d[0];
                    if (paint3 != null) {
                        canvas2.drawRoundRect(rectF, f2, f2, paint3);
                    }
                    Paint paint4 = d[1];
                    if (paint4 != null) {
                        canvas2.drawRoundRect(rectF, f2, f2, paint4);
                    }
                    paint2.setAlpha(51);
                    canvas2.drawRoundRect(rectF, f2, f2, paint2);
                }
            }
        }
        mn mnVar = rc1Var.M0;
        float f10 = mnVar.c;
        float d2 = mnVar.d(rc1Var.K0);
        if (Math.abs(f10 - d2) <= 0.001f) {
        }
        rc1Var.n();
        if (d2 > 0.0f) {
            canvas2.saveLayerAlpha(rectF, op7.d4, 31);
        }
        if (!rc1Var.C0 || (xm0Var = rc1Var.T) == null || (xm0Var2 = rc1Var.R) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (rc1Var.K0) {
                float max = rectF.bottom - (rc1Var.p0 ? Math.max(hm.L(46.0f), lc1Var.getHeight()) : Math.min(hm.L(f), lc1Var.getHeight()));
                f5 = max - hm.L(f4);
                f6 = 1.0f - mnVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f11 = f5;
            Paint c2 = xm0Var.c(f6);
            Paint c3 = xm0Var2.c(f6);
            RectF rectF6 = hm.P;
            rectF6.set(rectF.left + hm.L(10.0f), f11 + hm.L(10.0f), rectF.right - hm.L(10.0f), f11 + hm.L(52.0f));
            if (c2 != null) {
                canvas2.drawRoundRect(rectF6, hm.L(5.0f), hm.L(5.0f), c2);
            }
            if (c3 != null) {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, op7.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = rc1Var.F0;
            if (path == null) {
                rc1Var.F0 = new Path();
            } else {
                path.rewind();
            }
            float U12 = hm.U1(rc1Var.o0, hm.L(f3), 0);
            Path path2 = rc1Var.F0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, U12, U12, direction);
            canvas2.clipPath(rc1Var.F0);
            qnb qnbVar = rc1Var.D0;
            if (qnbVar != null) {
                qnbVar.p = (int) (rectF2.width() - hm.L(40.0f));
                qnbVar.c(rectF2.left + hm.L(20.0f), f11 + hm.L(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = rc1Var.H0;
            if (path3 == null) {
                rc1Var.H0 = new Path();
                float[] fArr = new float[8];
                rc1Var.I0 = fArr;
                float L4 = hm.L(5.0f);
                fArr[i2] = L4;
                fArr[0] = L4;
                float[] fArr2 = rc1Var.I0;
                fArr2[i3] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[4] = 0.0f;
                float L5 = hm.L(5.0f);
                fArr2[7] = L5;
                fArr2[6] = L5;
            } else {
                path3.rewind();
            }
            float f12 = rectF3.left;
            rectF3.set(f12, rectF3.top, hm.L(3.0f) + f12, rectF3.bottom);
            rc1Var.H0.addRoundRect(rectF3, rc1Var.I0, direction);
            if (rc1Var.G0 == null) {
                Paint paint5 = new Paint();
                rc1Var.G0 = paint5;
                paint5.setColor(-1);
            }
            rc1Var.G0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(rc1Var.H0, rc1Var.G0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            qnb qnbVar2 = rc1Var.E0;
            if (qnbVar2 != null) {
                qnbVar2.p = (int) (rectF2.width() - hm.L(40.0f));
                qnbVar2.c(rectF2.left + hm.L(20.0f), f11 + hm.L(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (d2 > 0.0f) {
            int i4 = rc1Var.L0;
            float L6 = i4 == Integer.MAX_VALUE ? rectF2.right - hm.L(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + hm.L(20.0f) : i4;
            float L7 = rectF2.bottom - hm.L(20.0f);
            float max2 = Math.max(Math.max(nwe.a(rectF2.left, rectF2.top, L6, L7), nwe.a(rectF2.left, rectF2.bottom, L6, L7)), Math.max(nwe.a(rectF2.right, rectF2.top, L6, L7), nwe.a(rectF2.right, rectF2.bottom, L6, L7))) * d2;
            if (rc1Var.N0 == null) {
                Paint paint6 = new Paint(i2);
                rc1Var.N0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                rc1Var.O0 = radialGradient;
                rc1Var.N0.setShader(radialGradient);
                rc1Var.R0 = new Matrix();
                Paint paint7 = new Paint(1);
                rc1Var.P0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                rc1Var.Q0 = radialGradient2;
                rc1Var.P0.setShader(radialGradient2);
            }
            rc1Var.R0.reset();
            rc1Var.R0.postTranslate(L6, L7);
            rc1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            rc1Var.O0.setLocalMatrix(rc1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, rc1Var.N0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, op7.d4, 31);
            rc1Var.j(canvas2, rectF2);
            rc1Var.R0.reset();
            rc1Var.R0.postTranslate(L6, L7);
            rc1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            rc1Var.Q0.setLocalMatrix(rc1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, rc1Var.P0);
            canvas2.restore();
            canvas2.restore();
            if (!(rc1Var instanceof ieb)) {
                rc1Var.k(canvas2, rectF2, d2);
            }
        }
        canvas2.restore();
        if (rc1Var.h0 == null) {
            rc1Var.J0.rewind();
            rc1Var.J0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(rc1Var.J0);
            tgb tgbVar = rc1Var.c;
            tgbVar.m = f2;
            tgbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            tgbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                v51 v51Var = this.f0;
                if (action != 0 || this.p0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        v51Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof bd1) && ((bd1) this).O1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    lc1 lc1Var = this.f;
                    if (i >= childCount) {
                        this.M.b(false);
                        lc1Var.getEditText().setForceCursorEnd(true);
                        lc1Var.getEditText().requestFocus();
                        lv3 lv3Var = lc1Var.a;
                        lv3Var.requestFocus();
                        hm.E3(lv3Var);
                        lc1Var.getEditText().setScrollY(0);
                        v51Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && lc1Var != childAt) {
                        float x = childAt.getX();
                        float y = childAt.getY();
                        float x2 = childAt.getX() + childAt.getWidth();
                        float y2 = childAt.getY() + childAt.getHeight();
                        RectF rectF = this.z0;
                        rectF.set(x, y, x2, y2);
                        if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                            return super.dispatchTouchEvent(motionEvent);
                        }
                    }
                    i++;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float max;
        RectF rectF = this.A0;
        if (view != this.f) {
            if (!f(view)) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            canvas.clipRect(rectF);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (this instanceof zd8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.o0) * Math.max(0, (r1.getHeight() - hm.L(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), op7.d4, 31);
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, max);
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        canvas.save();
        Matrix matrix = this.G;
        matrix.reset();
        matrix.postTranslate(0.0f, rectF.top - 1.0f);
        LinearGradient linearGradient = this.F;
        linearGradient.setLocalMatrix(matrix);
        float f = rectF.left;
        float f2 = rectF.top;
        Paint paint = this.E;
        canvas.drawRect(f, f2, rectF.right, hm.L(10.0f) + f2, paint);
        matrix.reset();
        matrix.postRotate(180.0f);
        matrix.postTranslate(0.0f, rectF.bottom);
        linearGradient.setLocalMatrix(matrix);
        canvas.drawRect(rectF.left, rectF.bottom - hm.L(10.0f), rectF.right, rectF.bottom, paint);
        canvas.restore();
        canvas.restore();
        return drawChild2;
    }

    public abstract boolean e();

    public boolean f(View view) {
        return true;
    }

    public boolean g() {
        return true;
    }

    public RectF getBounds() {
        return this.A0;
    }

    public int getCaptionDefaultLimit() {
        return 0;
    }

    public int getCaptionLimit() {
        return aec.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    public int getCaptionPremiumLimit() {
        return 0;
    }

    public int getCodePointCount() {
        return this.x;
    }

    public int getEditTextHeight() {
        return (int) this.v0.c;
    }

    public int getEditTextHeightClosedKeyboard() {
        return Math.min(hm.L(82.0f), this.f.getHeight());
    }

    public int getEditTextLeft() {
        return 0;
    }

    public int getEditTextStyle() {
        return 2;
    }

    public float getOver2Alpha() {
        return this.M0.c;
    }

    public int getSelectionLength() {
        lc1 lc1Var = this.f;
        if (lc1Var != null && lc1Var.getEditText() != null) {
            try {
                return lc1Var.getEditText().getSelectionEnd() - lc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(xm0 xm0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        lc1 lc1Var = this.f;
        lc1Var.getEditText().invalidate();
        lc1Var.getEmojiButton().invalidate();
        nc1 nc1Var = this.N;
        if (nc1Var != null) {
            nc1Var.invalidate();
        }
        if (lc1Var.getEmojiView() == null || !g()) {
            return;
        }
        lc1Var.getEmojiView().invalidate();
    }

    public final boolean o() {
        return getCodePointCount() > getCaptionLimit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (g()) {
            Bitmap bitmap = this.H;
            if (bitmap != null) {
                bitmap.recycle();
                this.H = null;
            }
            TextPaint textPaint = this.I;
            textPaint.setColor(-16777216);
            textPaint.setTextSize(hm.L(16.0f));
            String M0 = nd6.M0(2131754447, null);
            this.H = Bitmap.createBitmap((int) Math.ceil(textPaint.measureText(M0)), (int) Math.ceil(textPaint.getFontMetrics().descent - textPaint.getFontMetrics().ascent), Bitmap.Config.ARGB_8888);
            new Canvas(this.H).drawText(M0, 0.0f, -((int) textPaint.getFontMetrics().ascent), textPaint);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.r0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.s0 = null;
        this.u0 = null;
        Bitmap bitmap2 = this.H;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.H = null;
        }
    }

    public final boolean p() {
        lc1 lc1Var = this.f;
        boolean z = lc1Var.y;
        nz5 nz5Var = this.M;
        if (z && lc1Var.getEmojiView() != null) {
            if (nz5Var.c()) {
                lc1Var.getEmojiView().y();
                return true;
            }
            mv3 mv3Var = lc1Var.d;
            if (mv3Var != null) {
                mv3Var.y();
                lc1Var.d.r(false);
            }
            return true;
        }
        if (lc1Var.e) {
            lc1Var.k(true);
            return true;
        }
        if ((!lc1Var.w && !nz5Var.c()) || nz5Var.d) {
            return false;
        }
        lc1Var.d();
        lc1Var.k(true);
        return true;
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(lm0 lm0Var) {
        this.h0 = lm0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        nc1 nc1Var = this.N;
        if (nc1Var != null) {
            nc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(rfc rfcVar) {
        this.j0 = rfcVar;
    }

    public void setOnKeyboardOpen(rfc rfcVar) {
        this.k0 = rfcVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.f0.c(z && !this.p0);
    }

    public void setText(CharSequence charSequence) {
        this.W = true;
        this.f.setText(charSequence);
    }

    public abstract void u(float f);

    public final void v(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence) {
        if (spannableStringBuilder == null && charSequence == null) {
            this.C0 = false;
            invalidate();
            return;
        }
        this.C0 = true;
        CharSequence charSequence2 = spannableStringBuilder;
        if (spannableStringBuilder == null) {
            charSequence2 = "";
        }
        this.D0 = new qnb(charSequence2, 14.0f, hm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new qnb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof bd1;
    }

    public void x(int i) {
        rpa rpaVar = this.L;
        if (rpaVar != null) {
            rpaVar.R();
        }
        lc1 lc1Var = this.f;
        if (lc1Var.e) {
            i = Math.max(0, lc1Var.getEmojiPadding() + a());
        } else if (lc1Var.O) {
            i = Math.max(0, lc1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (rpaVar == null ? 0 : rpaVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof zd8)) {
            ObjectAnimator objectAnimator = this.l0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.l0.cancel();
                this.l0 = null;
            }
            this.l0 = ObjectAnimator.ofFloat(view, (Property<View, Float>) FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int L = hm.L(20.0f);
            ObjectAnimator objectAnimator2 = this.l0;
            if (max > L) {
                objectAnimator2.setInterpolator(hb.w);
                this.l0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(r53.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        this.m0 = max > hm.L(20.0f);
        jc1 jc1Var = this.n0;
        hm.r(jc1Var);
        hm.c3(jc1Var);
        if (max < hm.L(20.0f)) {
            lc1Var.getEditText().clearFocus();
            lc1Var.k(true);
        }
    }

    public void y() {
        if (this.N != null) {
            float translationY = ((View) getParent()).getTranslationY() - this.v0.c;
            if (this.N.getY() != translationY) {
                this.N.setTranslationY(translationY);
                this.N.invalidate();
            }
        }
    }

    public void n() {
    }

    public void t() {
    }

    public void q(boolean z) {
    }

    public void r(int i) {
    }

    public void setUiBlurBitmap(tfc tfcVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
