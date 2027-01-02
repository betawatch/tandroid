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
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class kc1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public tre G0;
    public final Paint H;
    public tre H0;
    public final LinearGradient I;
    private Path I0;
    public final Matrix J;
    public Paint J0;
    public Bitmap K;
    private Path K0;
    public final TextPaint L;
    public float[] L0;
    public final Paint M;
    private final Path M0;
    public final FrameLayout N;
    public boolean N0;
    public final gla O;
    public int O0;
    public final bz5 P;
    public final un P0;
    public gc1 Q;
    public Paint Q0;
    public int R;
    public RadialGradient R0;
    public final kn0 S;
    public Paint S0;
    public final on0 T;
    public RadialGradient T0;
    public final on0 U;
    public Matrix U0;
    public final on0 V;
    public final on0 W;
    public ave a;
    public on0 a0;
    public final FrameLayout b;
    public int b0;
    public final gbb c;
    public boolean c0;
    public final gbb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final fc1 f;
    public int f0;
    public final dc1 g0;
    public final Drawable h;
    public boolean h0;
    public final u51 i0;
    public ObjectAnimator j0;
    public bn0 k0;
    public zm0 l0;
    public xjf m0;
    public final mm2 n;
    public xjf n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final dc1 q0;
    public final hc1 r;
    public float r0;
    public final FrameLayout s;
    public boolean s0;
    public ValueAnimator t0;
    public Bitmap u0;
    public BitmapShader v0;
    public final xo w;
    public Matrix w0;
    public int x;
    public Paint x0;
    public long y;
    public final un y0;
    public int z0;

    public kc1(Context context, FrameLayout frameLayout, gla glaVar, FrameLayout frameLayout2, ave aveVar, kn0 kn0Var) {
        super(context);
        gbb gbbVar = new gbb();
        this.c = gbbVar;
        gbb gbbVar2 = new gbb();
        this.d = gbbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        byte b = 0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        this.L = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.M = paint3;
        this.R = -4;
        this.b0 = yhf.w0;
        this.g0 = new dc1(this, b);
        this.i0 = new u51(this, 1.0f, 3.0f);
        this.q0 = new dc1(this, (byte) 1);
        q33 q33Var = q33.h;
        this.y0 = new un(this, 0L, 300L, q33Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new un(500L, this, q33Var);
        this.a = aveVar;
        this.N = frameLayout;
        this.O = glaVar;
        this.b = frameLayout2;
        this.S = kn0Var;
        this.V = new on0(kn0Var, this, 0, !g());
        this.W = new on0(kn0Var, this, 8, false);
        this.U = new on0(kn0Var, this, 9, false);
        gbbVar.l = true;
        int i = eve.X5;
        float f = 0.0f;
        gbbVar.a = new ec1(aveVar, i, f, b);
        gbbVar.a();
        gbbVar.g.setColor(0);
        gbbVar.invalidateSelf();
        gbbVar2.l = true;
        gbbVar2.a = new ec1(aveVar, i, f, (byte) 1);
        gbbVar2.a();
        gbbVar2.g.setColor(0);
        gbbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.P = new bz5(frameLayout, false, new fe2(this, (byte) 10));
        fc1 fc1Var = new fc1(this, context, glaVar, getEditTextStyle(), new e53(), aveVar, kn0Var);
        this.f = fc1Var;
        fc1Var.d0 = true;
        fc1Var.getEditText().addTextChangedListener(new tj());
        fc1Var.setFocusable(true);
        fc1Var.setFocusableInTouchMode(true);
        fc1Var.getEditText().u0 = true;
        fc1Var.getEditText().w0 = new d(this, (byte) 22);
        fc1Var.getEditText().setSupportRtlHint(true);
        this.T = new on0(kn0Var, fc1Var.getEditText(), g() ? 1 : 2, false);
        fc1Var.getEditText().setHintColor(-1);
        fc1Var.getEditText().s(md6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        fc1Var.getEditText().setTranslationX(pm.M(-26.0f));
        boolean z = this instanceof ce8;
        if (z) {
            fc1Var.getEditText().setGravity(48);
        }
        fc1Var.getEmojiButton().setAlpha(0.0f);
        fc1Var.getEmojiButton().setTranslationY(pm.M(z ? 1.0f : -1.0f));
        fc1Var.setTranslationY(pm.M(z ? 1.0f : -1.0f));
        fc1Var.getEditText().addTextChangedListener(new tj((ViewGroup) this, (byte) 1));
        fc1Var.getEditText().setLinkTextColor(-1);
        addView(fc1Var, f2i.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        hc1 hc1Var = new hc1(context);
        this.r = hc1Var;
        bai.b(hc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        fwe.x(this, mutate, eve.O5, null, PorterDuff.Mode.SRC_IN);
        mm2 mm2Var = new mm2(eve.I(pm.M(18.0f), eve.u0(eve.ig, aveVar)), mutate, 0, pm.M(1.0f));
        this.n = mm2Var;
        int M = pm.M(36.0f);
        int M2 = pm.M(36.0f);
        mm2Var.h = M;
        mm2Var.n = M2;
        hc1Var.setImageDrawable(mm2Var);
        hc1Var.setScaleType(ImageView.ScaleType.CENTER);
        hc1Var.setContentDescription(md6.M0(2131751277, null));
        hc1Var.setAlpha(0.0f);
        hc1Var.setVisibility(8);
        hc1Var.setOnClickListener(new x71(this, (byte) 5));
        addView(hc1Var, f2i.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        xo xoVar = new xo(context, false, true, true);
        this.w = xoVar;
        xoVar.setGravity(17);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTextColor(-1);
        xoVar.b(0.4f, 320L, q33Var);
        xoVar.setTypeface(pm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(pm.M(2.0f));
        frameLayout3.addView(xoVar, f2i.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, f2i.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return pm.n;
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
        kc1 kc1Var;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        RectF rectF2;
        on0 on0Var;
        on0 on0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.B0) {
            return;
        }
        fc1 fc1Var = this.f;
        int height = fc1Var.getHeight();
        int M = this.N0 ? pm.M(44.0f) : this.s0 ? Math.max(pm.M(44.0f), height) : Math.min(pm.M(82.0f), height);
        if (!this.N0 && this.F0) {
            M += pm.M(50.0f);
        }
        float f7 = M;
        int f8 = (int) this.y0.f(false, f7);
        if (f8 != this.z0) {
            r(f8);
            xjf xjfVar = this.m0;
            if (xjfVar != null) {
                xjfVar.a(Integer.valueOf(f8));
            }
            this.z0 = M;
        }
        y();
        int M2 = pm.M(7.0f);
        int M3 = pm.M(8.0f);
        boolean z = this instanceof ce8;
        RectF rectF4 = this.E0;
        RectF rectF5 = this.D0;
        if (z) {
            if (!this.N0) {
                float V1 = pm.V1(pm.O(-1.0f), pm.O(1.0f), this.r0);
                ou3 editText = fc1Var.getEditText();
                this.A0 = V1;
                editText.setTranslationY(V1);
            }
            float f9 = M2;
            float f10 = M3;
            rectF5.set(f9, f10, getWidth() - M2, M3 + f8);
            rectF4.set(f9, f10, getWidth() - M2, pm.M(24.0f) + r4);
            f = 82.0f;
        } else {
            f = 82.0f;
            float V12 = (pm.V1(pm.O(1.0f), pm.O(-1.0f), this.r0) + f7) - f8;
            if (Math.abs(this.A0 - V12) >= 1.0f && !this.N0) {
                ou3 editText2 = fc1Var.getEditText();
                this.A0 = V12;
                editText2.setTranslationY(V12);
            }
            rectF5.set(M2, (getHeight() - M3) - f8, getWidth() - M2, getHeight() - M3);
            rectF4.set(0.0f, (getHeight() - f8) - pm.M(24.0f), getWidth(), getHeight());
        }
        canvas2.save();
        float a = this.i0.a(0.018f);
        canvas2.scale(a, a, rectF5.centerX(), rectF5.centerY());
        float Y1 = pm.Y1(this.r0 * 0.0f, pm.M(21.0f), 0);
        bn0 bn0Var = this.k0;
        if (bn0Var != null) {
            if (this.l0 == null) {
                zm0 c = bn0Var.c(this, null, false);
                c.q(n3h.i(this.a));
                c.r(pm.M(5.0f));
                c.s(pm.M(22.0f));
                this.l0 = c;
            }
            Rect rect = pm.Q;
            rectF5.round(rect);
            rect.inset(-pm.Y1(this.r0, pm.M(1.0f), pm.M(5.0f)), -pm.M(5.0f));
            this.l0.setBounds(rect);
            this.l0.draw(canvas2);
            kc1Var = this;
            rectF = rectF5;
            f2 = Y1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            on0 on0Var3 = this.V;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(on0Var3, canvas, rectF5, Y1, false, 0.0f, 0.0f, true);
                kc1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = Y1;
                paint2.setAlpha(pm.Y1(kc1Var.r0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                kc1Var = this;
                rectF = rectF5;
                f2 = Y1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = on0Var3.d();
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
        un unVar = kc1Var.P0;
        float f11 = unVar.c;
        float e = unVar.e(kc1Var.N0);
        if (Math.abs(f11 - e) <= 0.001f) {
        }
        kc1Var.n();
        if (e > 0.0f) {
            canvas2.saveLayerAlpha(rectF, jq7.d4, 31);
        }
        if (!kc1Var.F0 || (on0Var = kc1Var.W) == null || (on0Var2 = kc1Var.U) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (kc1Var.N0) {
                float max = rectF.bottom - (kc1Var.s0 ? Math.max(pm.M(46.0f), fc1Var.getHeight()) : Math.min(pm.M(f), fc1Var.getHeight()));
                f5 = max - pm.M(f4);
                f6 = 1.0f - unVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f12 = f5;
            Paint c2 = on0Var.c(f6);
            Paint c3 = on0Var2.c(f6);
            RectF rectF6 = pm.P;
            rectF6.set(rectF.left + pm.M(10.0f), f12 + pm.M(10.0f), rectF.right - pm.M(10.0f), f12 + pm.M(52.0f));
            if (c2 != null) {
                canvas2.drawRoundRect(rectF6, pm.M(5.0f), pm.M(5.0f), c2);
            }
            if (c3 != null) {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, jq7.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = kc1Var.I0;
            if (path == null) {
                kc1Var.I0 = new Path();
            } else {
                path.rewind();
            }
            float Y12 = pm.Y1(kc1Var.r0, pm.M(f3), 0);
            Path path2 = kc1Var.I0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, Y12, Y12, direction);
            canvas2.clipPath(kc1Var.I0);
            tre treVar = kc1Var.G0;
            if (treVar != null) {
                treVar.p = (int) (rectF2.width() - pm.M(40.0f));
                treVar.c(rectF2.left + pm.M(20.0f), f12 + pm.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = kc1Var.K0;
            if (path3 == null) {
                kc1Var.K0 = new Path();
                float[] fArr = new float[8];
                kc1Var.L0 = fArr;
                float M4 = pm.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = kc1Var.L0;
                fArr2[i3] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[4] = 0.0f;
                float M5 = pm.M(5.0f);
                fArr2[7] = M5;
                fArr2[6] = M5;
            } else {
                path3.rewind();
            }
            float f13 = rectF3.left;
            rectF3.set(f13, rectF3.top, pm.M(3.0f) + f13, rectF3.bottom);
            kc1Var.K0.addRoundRect(rectF3, kc1Var.L0, direction);
            if (kc1Var.J0 == null) {
                Paint paint5 = new Paint();
                kc1Var.J0 = paint5;
                paint5.setColor(-1);
            }
            kc1Var.J0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(kc1Var.K0, kc1Var.J0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            tre treVar2 = kc1Var.H0;
            if (treVar2 != null) {
                treVar2.p = (int) (rectF2.width() - pm.M(40.0f));
                treVar2.c(rectF2.left + pm.M(20.0f), f12 + pm.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (e > 0.0f) {
            int i4 = kc1Var.O0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - pm.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + pm.M(20.0f) : i4;
            float M7 = rectF2.bottom - pm.M(20.0f);
            float max2 = Math.max(Math.max(o3i.a(rectF2.left, rectF2.top, M6, M7), o3i.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(o3i.a(rectF2.right, rectF2.top, M6, M7), o3i.a(rectF2.right, rectF2.bottom, M6, M7))) * e;
            if (kc1Var.Q0 == null) {
                Paint paint6 = new Paint(i2);
                kc1Var.Q0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                kc1Var.R0 = radialGradient;
                kc1Var.Q0.setShader(radialGradient);
                kc1Var.U0 = new Matrix();
                Paint paint7 = new Paint(1);
                kc1Var.S0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                kc1Var.T0 = radialGradient2;
                kc1Var.S0.setShader(radialGradient2);
            }
            kc1Var.U0.reset();
            kc1Var.U0.postTranslate(M6, M7);
            kc1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            kc1Var.R0.setLocalMatrix(kc1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, kc1Var.Q0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, jq7.d4, 31);
            kc1Var.j(canvas2, rectF2);
            kc1Var.U0.reset();
            kc1Var.U0.postTranslate(M6, M7);
            kc1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            kc1Var.T0.setLocalMatrix(kc1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, kc1Var.S0);
            canvas2.restore();
            canvas2.restore();
            if (!(kc1Var instanceof v8b)) {
                kc1Var.k(canvas2, rectF2, e);
            }
        }
        canvas2.restore();
        if (kc1Var.k0 == null) {
            kc1Var.M0.rewind();
            kc1Var.M0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(kc1Var.M0);
            gbb gbbVar = kc1Var.c;
            gbbVar.m = f2;
            gbbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            gbbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                u51 u51Var = this.i0;
                if (action != 0 || this.s0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        u51Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof uc1) && ((uc1) this).R1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    fc1 fc1Var = this.f;
                    if (i >= childCount) {
                        this.P.b(false);
                        fc1Var.getEditText().setForceCursorEnd(true);
                        fc1Var.getEditText().requestFocus();
                        uu3 uu3Var = fc1Var.a;
                        uu3Var.requestFocus();
                        yu3 yu3Var = fc1Var.T;
                        if (yu3Var != null) {
                            ((f12) ((mm9) yu3Var).b).v(uu3Var);
                        } else {
                            pm.J3(uu3Var);
                        }
                        fc1Var.getEditText().setScrollY(0);
                        u51Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && fc1Var != childAt) {
                        float x = childAt.getX();
                        float y = childAt.getY();
                        float x2 = childAt.getX() + childAt.getWidth();
                        float y2 = childAt.getY() + childAt.getHeight();
                        RectF rectF = this.C0;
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
        RectF rectF = this.D0;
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
        if (this instanceof ce8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.r0) * Math.max(0, (r1.getHeight() - pm.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, max);
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        canvas.save();
        Matrix matrix = this.J;
        matrix.reset();
        matrix.postTranslate(0.0f, rectF.top - 1.0f);
        LinearGradient linearGradient = this.I;
        linearGradient.setLocalMatrix(matrix);
        float f = rectF.left;
        float f2 = rectF.top;
        Paint paint = this.H;
        canvas.drawRect(f, f2, rectF.right, pm.M(10.0f) + f2, paint);
        matrix.reset();
        matrix.postRotate(180.0f);
        matrix.postTranslate(0.0f, rectF.bottom);
        linearGradient.setLocalMatrix(matrix);
        canvas.drawRect(rectF.left, rectF.bottom - pm.M(10.0f), rectF.right, rectF.bottom, paint);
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
        return this.D0;
    }

    public int getCaptionDefaultLimit() {
        return 0;
    }

    public int getCaptionLimit() {
        return yhf.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    public int getCaptionPremiumLimit() {
        return 0;
    }

    public int getCodePointCount() {
        return this.x;
    }

    public int getEditTextHeight() {
        return (int) this.y0.c;
    }

    public int getEditTextHeightClosedKeyboard() {
        return Math.min(pm.M(82.0f), this.f.getHeight());
    }

    public int getEditTextLeft() {
        return 0;
    }

    public int getEditTextStyle() {
        return 2;
    }

    public float getOver2Alpha() {
        return this.P0.c;
    }

    public int getSelectionLength() {
        fc1 fc1Var = this.f;
        if (fc1Var != null && fc1Var.getEditText() != null) {
            try {
                return fc1Var.getEditText().getSelectionEnd() - fc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(on0 on0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        fc1 fc1Var = this.f;
        fc1Var.getEditText().invalidate();
        fc1Var.getEmojiButton().invalidate();
        gc1 gc1Var = this.Q;
        if (gc1Var != null) {
            gc1Var.invalidate();
        }
        if (fc1Var.getEmojiView() == null || !g()) {
            return;
        }
        fc1Var.getEmojiView().invalidate();
    }

    public final boolean o() {
        return getCodePointCount() > getCaptionLimit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (g()) {
            Bitmap bitmap = this.K;
            if (bitmap != null) {
                bitmap.recycle();
                this.K = null;
            }
            TextPaint textPaint = this.L;
            textPaint.setColor(-16777216);
            textPaint.setTextSize(pm.M(16.0f));
            String M0 = md6.M0(2131754447, null);
            this.K = Bitmap.createBitmap((int) Math.ceil(textPaint.measureText(M0)), (int) Math.ceil(textPaint.getFontMetrics().descent - textPaint.getFontMetrics().ascent), Bitmap.Config.ARGB_8888);
            new Canvas(this.K).drawText(M0, 0.0f, -((int) textPaint.getFontMetrics().ascent), textPaint);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.u0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.v0 = null;
        this.x0 = null;
        Bitmap bitmap2 = this.K;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.K = null;
        }
    }

    public final boolean p() {
        fc1 fc1Var = this.f;
        boolean z = fc1Var.y;
        bz5 bz5Var = this.P;
        if (z && fc1Var.getEmojiView() != null) {
            if (bz5Var.c()) {
                fc1Var.getEmojiView().y();
                return true;
            }
            vu3 vu3Var = fc1Var.d;
            if (vu3Var != null) {
                vu3Var.y();
                fc1Var.d.r(false);
            }
            return true;
        }
        if (fc1Var.e) {
            fc1Var.m(true);
            return true;
        }
        if ((!fc1Var.w && !bz5Var.c()) || bz5Var.d) {
            return false;
        }
        fc1Var.l();
        fc1Var.m(true);
        return true;
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(bn0 bn0Var) {
        this.k0 = bn0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        gc1 gc1Var = this.Q;
        if (gc1Var != null) {
            gc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(xjf xjfVar) {
        this.m0 = xjfVar;
    }

    public void setOnKeyboardOpen(xjf xjfVar) {
        this.n0 = xjfVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.i0.c(z && !this.s0);
    }

    public void setText(CharSequence charSequence) {
        this.c0 = true;
        this.f.setText(charSequence);
    }

    public abstract void u(float f);

    public final void v(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence) {
        if (spannableStringBuilder == null && charSequence == null) {
            this.F0 = false;
            invalidate();
            return;
        }
        this.F0 = true;
        CharSequence charSequence2 = spannableStringBuilder;
        if (spannableStringBuilder == null) {
            charSequence2 = "";
        }
        this.G0 = new tre(charSequence2, 14.0f, pm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new tre(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof uc1;
    }

    public void x(int i) {
        gla glaVar = this.O;
        if (glaVar != null) {
            glaVar.K();
        }
        fc1 fc1Var = this.f;
        if (fc1Var.e) {
            i = Math.max(0, fc1Var.getEmojiPadding() + a());
        } else if (fc1Var.Q) {
            i = Math.max(0, fc1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (glaVar == null ? 0 : glaVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof ce8)) {
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.o0.cancel();
                this.o0 = null;
            }
            this.o0 = ObjectAnimator.ofFloat(view, (Property<View, Float>) FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = pm.M(20.0f);
            ObjectAnimator objectAnimator2 = this.o0;
            if (max > M) {
                objectAnimator2.setInterpolator(kb.w);
                this.o0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(q33.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        this.p0 = max > pm.M(20.0f);
        dc1 dc1Var = this.q0;
        pm.r(dc1Var);
        pm.h3(dc1Var);
        if (max < pm.M(20.0f)) {
            fc1Var.getEditText().clearFocus();
            fc1Var.m(true);
        }
    }

    public void y() {
        if (this.Q != null) {
            float translationY = ((View) getParent()).getTranslationY() - this.y0.c;
            if (this.Q.getY() != translationY) {
                this.Q.setTranslationY(translationY);
                this.Q.invalidate();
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

    public void setUiBlurBitmap(zjf zjfVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
