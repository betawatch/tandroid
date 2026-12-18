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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class ud1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public y2c G0;
    public final Paint H;
    public y2c H0;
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
    public final l4b O;
    public int O0;
    public final k96 P;
    public final hn P0;
    public qd1 Q;
    public Paint Q0;
    public int R;
    public RadialGradient R0;
    public final tn0 S;
    public Paint S0;
    public final xn0 T;
    public RadialGradient T0;
    public final xn0 U;
    public Matrix U0;
    public final xn0 V;
    public final xn0 W;
    public f6c a;
    public xn0 a0;
    public final FrameLayout b;
    public int b0;
    public final rvb c;
    public boolean c0;
    public final rvb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final od1 f;
    public int f0;
    public final md1 g0;
    public final Drawable h;
    public boolean h0;
    public final v61 i0;
    public ObjectAnimator j0;
    public jn0 k0;
    public hn0 l0;
    public yvc m0;
    public final pq2 n;
    public yvc n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final md1 q0;
    public final rd1 r;
    public float r0;
    public final FrameLayout s;
    public boolean s0;
    public ValueAnimator t0;
    public Bitmap u0;
    public BitmapShader v0;
    public final ko w;
    public Matrix w0;
    public int x;
    public Paint x0;
    public long y;
    public final hn y0;
    public int z0;

    public ud1(Context context, FrameLayout frameLayout, l4b l4bVar, FrameLayout frameLayout2, f6c f6cVar, tn0 tn0Var) {
        super(context);
        rvb rvbVar = new rvb();
        this.c = rvbVar;
        rvb rvbVar2 = new rvb();
        this.d = rvbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        byte b = 0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        this.L = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.M = paint3;
        this.R = -4;
        this.b0 = ztc.w0;
        this.g0 = new md1(this, b);
        this.i0 = new v61(this, 1.0f, 3.0f);
        this.q0 = new md1(this, (byte) 1);
        i83 i83Var = i83.h;
        this.y0 = new hn(this, 0L, 300L, i83Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new hn(500L, this, i83Var);
        this.a = f6cVar;
        this.N = frameLayout;
        this.O = l4bVar;
        this.b = frameLayout2;
        this.S = tn0Var;
        this.V = new xn0(tn0Var, this, 0, !g());
        this.W = new xn0(tn0Var, this, 8, false);
        this.U = new xn0(tn0Var, this, 9, false);
        rvbVar.l = true;
        int i = j6c.X5;
        float f = 0.0f;
        rvbVar.a = new nd1(f6cVar, i, f, b);
        rvbVar.a();
        rvbVar.g.setColor(0);
        rvbVar.invalidateSelf();
        rvbVar2.l = true;
        rvbVar2.a = new nd1(f6cVar, i, f, (byte) 1);
        rvbVar2.a();
        rvbVar2.g.setColor(0);
        rvbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.P = new k96(frameLayout, false, new di2(this, (byte) 10));
        od1 od1Var = new od1(this, context, l4bVar, getEditTextStyle(), new y93(), f6cVar, tn0Var);
        this.f = od1Var;
        od1Var.d0 = true;
        od1Var.getEditText().addTextChangedListener(new bj());
        od1Var.setFocusable(true);
        od1Var.setFocusableInTouchMode(true);
        od1Var.getEditText().u0 = true;
        od1Var.getEditText().w0 = new c(this, (byte) 22);
        od1Var.getEditText().setSupportRtlHint(true);
        this.T = new xn0(tn0Var, od1Var.getEditText(), g() ? 1 : 2, false);
        od1Var.getEditText().setHintColor(-1);
        od1Var.getEditText().s(on6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        od1Var.getEditText().setTranslationX(cm.M(-26.0f));
        boolean z = this instanceof zq8;
        if (z) {
            od1Var.getEditText().setGravity(48);
        }
        od1Var.getEmojiButton().setAlpha(0.0f);
        od1Var.getEmojiButton().setTranslationY(cm.M(z ? 1.0f : -1.0f));
        od1Var.setTranslationY(cm.M(z ? 1.0f : -1.0f));
        od1Var.getEditText().addTextChangedListener(new pd1(this));
        od1Var.getEditText().setLinkTextColor(-1);
        addView(od1Var, zdf.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        rd1 rd1Var = new rd1(context);
        this.r = rd1Var;
        nkf.b(rd1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        m7c.x(this, mutate, j6c.O5, null, PorterDuff.Mode.SRC_IN);
        pq2 pq2Var = new pq2(j6c.H(cm.M(18.0f), j6c.u0(j6c.ig, f6cVar)), mutate, 0, cm.M(1.0f));
        this.n = pq2Var;
        int M = cm.M(36.0f);
        int M2 = cm.M(36.0f);
        pq2Var.h = M;
        pq2Var.n = M2;
        rd1Var.setImageDrawable(pq2Var);
        rd1Var.setScaleType(ImageView.ScaleType.CENTER);
        rd1Var.setContentDescription(on6.M0(2131751313, null));
        rd1Var.setAlpha(0.0f);
        rd1Var.setVisibility(8);
        rd1Var.setOnClickListener(new o91(this, (byte) 4));
        addView(rd1Var, zdf.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        ko koVar = new ko(context, false, true, true);
        this.w = koVar;
        koVar.setGravity(17);
        koVar.setTextSize(cm.M(15.0f));
        koVar.setTextColor(-1);
        koVar.b(0.4f, 320L, i83Var);
        koVar.setTypeface(cm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(cm.M(2.0f));
        frameLayout3.addView(koVar, zdf.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, zdf.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return cm.n;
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
        ud1 ud1Var;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        RectF rectF2;
        xn0 xn0Var;
        xn0 xn0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.B0) {
            return;
        }
        od1 od1Var = this.f;
        int height = od1Var.getHeight();
        int M = this.N0 ? cm.M(44.0f) : this.s0 ? Math.max(cm.M(44.0f), height) : Math.min(cm.M(82.0f), height);
        if (!this.N0 && this.F0) {
            M += cm.M(50.0f);
        }
        float f7 = M;
        int e = (int) this.y0.e(false, f7);
        if (e != this.z0) {
            r(e);
            yvc yvcVar = this.m0;
            if (yvcVar != null) {
                yvcVar.a(Integer.valueOf(e));
            }
            this.z0 = M;
        }
        y();
        int M2 = cm.M(7.0f);
        int M3 = cm.M(8.0f);
        boolean z = this instanceof zq8;
        RectF rectF4 = this.E0;
        RectF rectF5 = this.D0;
        if (z) {
            if (!this.N0) {
                float U1 = cm.U1(cm.O(-1.0f), cm.O(1.0f), this.r0);
                lz3 editText = od1Var.getEditText();
                this.A0 = U1;
                editText.setTranslationY(U1);
            }
            float f8 = M2;
            float f9 = M3;
            rectF5.set(f8, f9, getWidth() - M2, M3 + e);
            rectF4.set(f8, f9, getWidth() - M2, cm.M(24.0f) + r4);
            f = 82.0f;
        } else {
            f = 82.0f;
            float U12 = (cm.U1(cm.O(1.0f), cm.O(-1.0f), this.r0) + f7) - e;
            if (Math.abs(this.A0 - U12) >= 1.0f && !this.N0) {
                lz3 editText2 = od1Var.getEditText();
                this.A0 = U12;
                editText2.setTranslationY(U12);
            }
            rectF5.set(M2, (getHeight() - M3) - e, getWidth() - M2, getHeight() - M3);
            rectF4.set(0.0f, (getHeight() - e) - cm.M(24.0f), getWidth(), getHeight());
        }
        canvas2.save();
        float a = this.i0.a(0.018f);
        canvas2.scale(a, a, rectF5.centerX(), rectF5.centerY());
        float X1 = cm.X1(this.r0 * 0.0f, cm.M(21.0f), 0);
        jn0 jn0Var = this.k0;
        if (jn0Var != null) {
            if (this.l0 == null) {
                hn0 c = jn0Var.c(this, null, false);
                c.q(pfe.i(this.a));
                c.r(cm.M(5.0f));
                c.s(cm.M(22.0f));
                this.l0 = c;
            }
            Rect rect = cm.Q;
            rectF5.round(rect);
            rect.inset(-cm.X1(this.r0, cm.M(1.0f), cm.M(5.0f)), -cm.M(5.0f));
            this.l0.setBounds(rect);
            this.l0.draw(canvas2);
            ud1Var = this;
            rectF = rectF5;
            f2 = X1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            xn0 xn0Var3 = this.V;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(xn0Var3, canvas, rectF5, X1, false, 0.0f, 0.0f, true);
                ud1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = X1;
                paint2.setAlpha(cm.X1(ud1Var.r0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                ud1Var = this;
                rectF = rectF5;
                f2 = X1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = xn0Var3.d();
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
        hn hnVar = ud1Var.P0;
        float f10 = hnVar.c;
        float d2 = hnVar.d(ud1Var.N0);
        if (Math.abs(f10 - d2) <= 0.001f) {
        }
        ud1Var.n();
        if (d2 > 0.0f) {
            canvas2.saveLayerAlpha(rectF, v18.d4, 31);
        }
        if (!ud1Var.F0 || (xn0Var = ud1Var.W) == null || (xn0Var2 = ud1Var.U) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (ud1Var.N0) {
                float max = rectF.bottom - (ud1Var.s0 ? Math.max(cm.M(46.0f), od1Var.getHeight()) : Math.min(cm.M(f), od1Var.getHeight()));
                f5 = max - cm.M(f4);
                f6 = 1.0f - hnVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f11 = f5;
            Paint c2 = xn0Var.c(f6);
            Paint c3 = xn0Var2.c(f6);
            RectF rectF6 = cm.P;
            rectF6.set(rectF.left + cm.M(10.0f), f11 + cm.M(10.0f), rectF.right - cm.M(10.0f), f11 + cm.M(52.0f));
            if (c2 != null) {
                canvas2.drawRoundRect(rectF6, cm.M(5.0f), cm.M(5.0f), c2);
            }
            if (c3 != null) {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, v18.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = ud1Var.I0;
            if (path == null) {
                ud1Var.I0 = new Path();
            } else {
                path.rewind();
            }
            float X12 = cm.X1(ud1Var.r0, cm.M(f3), 0);
            Path path2 = ud1Var.I0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, X12, X12, direction);
            canvas2.clipPath(ud1Var.I0);
            y2c y2cVar = ud1Var.G0;
            if (y2cVar != null) {
                y2cVar.p = (int) (rectF2.width() - cm.M(40.0f));
                y2cVar.c(rectF2.left + cm.M(20.0f), f11 + cm.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = ud1Var.K0;
            if (path3 == null) {
                ud1Var.K0 = new Path();
                float[] fArr = new float[8];
                ud1Var.L0 = fArr;
                float M4 = cm.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = ud1Var.L0;
                fArr2[i3] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[4] = 0.0f;
                float M5 = cm.M(5.0f);
                fArr2[7] = M5;
                fArr2[6] = M5;
            } else {
                path3.rewind();
            }
            float f12 = rectF3.left;
            rectF3.set(f12, rectF3.top, cm.M(3.0f) + f12, rectF3.bottom);
            ud1Var.K0.addRoundRect(rectF3, ud1Var.L0, direction);
            if (ud1Var.J0 == null) {
                Paint paint5 = new Paint();
                ud1Var.J0 = paint5;
                paint5.setColor(-1);
            }
            ud1Var.J0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(ud1Var.K0, ud1Var.J0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            y2c y2cVar2 = ud1Var.H0;
            if (y2cVar2 != null) {
                y2cVar2.p = (int) (rectF2.width() - cm.M(40.0f));
                y2cVar2.c(rectF2.left + cm.M(20.0f), f11 + cm.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (d2 > 0.0f) {
            int i4 = ud1Var.O0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - cm.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + cm.M(20.0f) : i4;
            float M7 = rectF2.bottom - cm.M(20.0f);
            float max2 = Math.max(Math.max(cff.a(rectF2.left, rectF2.top, M6, M7), cff.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(cff.a(rectF2.right, rectF2.top, M6, M7), cff.a(rectF2.right, rectF2.bottom, M6, M7))) * d2;
            if (ud1Var.Q0 == null) {
                Paint paint6 = new Paint(i2);
                ud1Var.Q0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                ud1Var.R0 = radialGradient;
                ud1Var.Q0.setShader(radialGradient);
                ud1Var.U0 = new Matrix();
                Paint paint7 = new Paint(1);
                ud1Var.S0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                ud1Var.T0 = radialGradient2;
                ud1Var.S0.setShader(radialGradient2);
            }
            ud1Var.U0.reset();
            ud1Var.U0.postTranslate(M6, M7);
            ud1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            ud1Var.R0.setLocalMatrix(ud1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, ud1Var.Q0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, v18.d4, 31);
            ud1Var.j(canvas2, rectF2);
            ud1Var.U0.reset();
            ud1Var.U0.postTranslate(M6, M7);
            ud1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            ud1Var.T0.setLocalMatrix(ud1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, ud1Var.S0);
            canvas2.restore();
            canvas2.restore();
            if (!(ud1Var instanceof htb)) {
                ud1Var.k(canvas2, rectF2, d2);
            }
        }
        canvas2.restore();
        if (ud1Var.k0 == null) {
            ud1Var.M0.rewind();
            ud1Var.M0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(ud1Var.M0);
            rvb rvbVar = ud1Var.c;
            rvbVar.m = f2;
            rvbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            rvbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                v61 v61Var = this.i0;
                if (action != 0 || this.s0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        v61Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof de1) && ((de1) this).R1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    od1 od1Var = this.f;
                    if (i >= childCount) {
                        this.P.b(false);
                        od1Var.getEditText().setForceCursorEnd(true);
                        od1Var.getEditText().requestFocus();
                        sz3 sz3Var = od1Var.a;
                        sz3Var.requestFocus();
                        xz3 xz3Var = od1Var.T;
                        if (xz3Var != null) {
                            ((d42) ((sud) xz3Var).b).v(sz3Var);
                        } else {
                            cm.H3(sz3Var);
                        }
                        od1Var.getEditText().setScrollY(0);
                        v61Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && od1Var != childAt) {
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
        if (this instanceof zq8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.r0) * Math.max(0, (r1.getHeight() - cm.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v18.d4, 31);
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
        canvas.drawRect(f, f2, rectF.right, cm.M(10.0f) + f2, paint);
        matrix.reset();
        matrix.postRotate(180.0f);
        matrix.postTranslate(0.0f, rectF.bottom);
        linearGradient.setLocalMatrix(matrix);
        canvas.drawRect(rectF.left, rectF.bottom - cm.M(10.0f), rectF.right, rectF.bottom, paint);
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
        return ztc.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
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
        return Math.min(cm.M(82.0f), this.f.getHeight());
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
        od1 od1Var = this.f;
        if (od1Var != null && od1Var.getEditText() != null) {
            try {
                return od1Var.getEditText().getSelectionEnd() - od1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(xn0 xn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        od1 od1Var = this.f;
        od1Var.getEditText().invalidate();
        od1Var.getEmojiButton().invalidate();
        qd1 qd1Var = this.Q;
        if (qd1Var != null) {
            qd1Var.invalidate();
        }
        if (od1Var.getEmojiView() == null || !g()) {
            return;
        }
        od1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(cm.M(16.0f));
            String M0 = on6.M0(2131754447, null);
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
        od1 od1Var = this.f;
        boolean z = od1Var.y;
        k96 k96Var = this.P;
        if (z && od1Var.getEmojiView() != null) {
            if (k96Var.c()) {
                od1Var.getEmojiView().y();
                return true;
            }
            tz3 tz3Var = od1Var.d;
            if (tz3Var != null) {
                tz3Var.y();
                od1Var.d.r(false);
            }
            return true;
        }
        if (od1Var.e) {
            od1Var.m(true);
            return true;
        }
        if ((!od1Var.w && !k96Var.c()) || k96Var.d) {
            return false;
        }
        od1Var.l();
        od1Var.m(true);
        return true;
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(jn0 jn0Var) {
        this.k0 = jn0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        qd1 qd1Var = this.Q;
        if (qd1Var != null) {
            qd1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(yvc yvcVar) {
        this.m0 = yvcVar;
    }

    public void setOnKeyboardOpen(yvc yvcVar) {
        this.n0 = yvcVar;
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
        this.G0 = new y2c(charSequence2, 14.0f, cm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new y2c(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof de1;
    }

    public void x(int i) {
        l4b l4bVar = this.O;
        if (l4bVar != null) {
            l4bVar.K();
        }
        od1 od1Var = this.f;
        if (od1Var.e) {
            i = Math.max(0, od1Var.getEmojiPadding() + a());
        } else if (od1Var.Q) {
            i = Math.max(0, od1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (l4bVar == null ? 0 : l4bVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof zq8)) {
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.o0.cancel();
                this.o0 = null;
            }
            this.o0 = ObjectAnimator.ofFloat(view, (Property<View, Float>) FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = cm.M(20.0f);
            ObjectAnimator objectAnimator2 = this.o0;
            if (max > M) {
                objectAnimator2.setInterpolator(kb.w);
                this.o0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(i83.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        this.p0 = max > cm.M(20.0f);
        md1 md1Var = this.q0;
        cm.r(md1Var);
        cm.f3(md1Var);
        if (max < cm.M(20.0f)) {
            od1Var.getEditText().clearFocus();
            od1Var.m(true);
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

    public void setUiBlurBitmap(awc awcVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
