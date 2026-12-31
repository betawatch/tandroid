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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class qc1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public ore G0;
    public final Paint H;
    public ore H0;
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
    public final cqa O;
    public int O0;
    public final d16 P;
    public final un P0;
    public mc1 Q;
    public Paint Q0;
    public int R;
    public RadialGradient R0;
    public final nn0 S;
    public Paint S0;
    public final rn0 T;
    public RadialGradient T0;
    public final rn0 U;
    public Matrix U0;
    public final rn0 V;
    public final rn0 W;
    public wue a;
    public rn0 a0;
    public final FrameLayout b;
    public int b0;
    public final ogb c;
    public boolean c0;
    public final ogb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final lc1 f;
    public int f0;
    public final jc1 g0;
    public final Drawable h;
    public boolean h0;
    public final a61 i0;
    public ObjectAnimator j0;
    public en0 k0;
    public cn0 l0;
    public yjf m0;
    public final in2 n;
    public yjf n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final jc1 q0;
    public final nc1 r;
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

    public qc1(Context context, FrameLayout frameLayout, cqa cqaVar, FrameLayout frameLayout2, wue wueVar, nn0 nn0Var) {
        super(context);
        ogb ogbVar = new ogb();
        this.c = ogbVar;
        ogb ogbVar2 = new ogb();
        this.d = ogbVar2;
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
        this.b0 = zhf.w0;
        this.g0 = new jc1(this, b);
        this.i0 = new a61(this, 1.0f, 3.0f);
        this.q0 = new jc1(this, (byte) 1);
        t43 t43Var = t43.h;
        this.y0 = new un(this, 0L, 300L, t43Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new un(500L, this, t43Var);
        this.a = wueVar;
        this.N = frameLayout;
        this.O = cqaVar;
        this.b = frameLayout2;
        this.S = nn0Var;
        this.V = new rn0(nn0Var, this, 0, !g());
        this.W = new rn0(nn0Var, this, 8, false);
        this.U = new rn0(nn0Var, this, 9, false);
        ogbVar.l = true;
        int i = ave.X5;
        float f = 0.0f;
        ogbVar.a = new kc1(wueVar, i, f, b);
        ogbVar.a();
        ogbVar.g.setColor(0);
        ogbVar.invalidateSelf();
        ogbVar2.l = true;
        ogbVar2.a = new kc1(wueVar, i, f, (byte) 1);
        ogbVar2.a();
        ogbVar2.g.setColor(0);
        ogbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.P = new d16(frameLayout, false, new af2(this, (byte) 10));
        lc1 lc1Var = new lc1(this, context, cqaVar, getEditTextStyle(), new j63(), wueVar, nn0Var);
        this.f = lc1Var;
        lc1Var.d0 = true;
        lc1Var.getEditText().addTextChangedListener(new tj());
        lc1Var.setFocusable(true);
        lc1Var.setFocusableInTouchMode(true);
        lc1Var.getEditText().u0 = true;
        lc1Var.getEditText().w0 = new d(this, (byte) 22);
        lc1Var.getEditText().setSupportRtlHint(true);
        this.T = new rn0(nn0Var, lc1Var.getEditText(), g() ? 1 : 2, false);
        lc1Var.getEditText().setHintColor(-1);
        lc1Var.getEditText().s(rf6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        lc1Var.getEditText().setTranslationX(pm.M(-26.0f));
        boolean z = this instanceof wg8;
        if (z) {
            lc1Var.getEditText().setGravity(48);
        }
        lc1Var.getEmojiButton().setAlpha(0.0f);
        lc1Var.getEmojiButton().setTranslationY(pm.M(z ? 1.0f : -1.0f));
        lc1Var.setTranslationY(pm.M(z ? 1.0f : -1.0f));
        lc1Var.getEditText().addTextChangedListener(new tj((ViewGroup) this, (byte) 1));
        lc1Var.getEditText().setLinkTextColor(-1);
        addView(lc1Var, g2i.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        nc1 nc1Var = new nc1(context);
        this.r = nc1Var;
        u8i.b(nc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        bwe.x(this, mutate, ave.O5, null, PorterDuff.Mode.SRC_IN);
        in2 in2Var = new in2(ave.I(pm.M(18.0f), ave.u0(ave.ig, wueVar)), mutate, 0, pm.M(1.0f));
        this.n = in2Var;
        int M = pm.M(36.0f);
        int M2 = pm.M(36.0f);
        in2Var.h = M;
        in2Var.n = M2;
        nc1Var.setImageDrawable(in2Var);
        nc1Var.setScaleType(ImageView.ScaleType.CENTER);
        nc1Var.setContentDescription(rf6.M0(2131751277, null));
        nc1Var.setAlpha(0.0f);
        nc1Var.setVisibility(8);
        nc1Var.setOnClickListener(new d81(this, (byte) 5));
        addView(nc1Var, g2i.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        xo xoVar = new xo(context, false, true, true);
        this.w = xoVar;
        xoVar.setGravity(17);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTextColor(-1);
        xoVar.b(0.4f, 320L, t43Var);
        xoVar.setTypeface(pm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(pm.M(2.0f));
        frameLayout3.addView(xoVar, g2i.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, g2i.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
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
        qc1 qc1Var;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        RectF rectF2;
        rn0 rn0Var;
        rn0 rn0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.B0) {
            return;
        }
        lc1 lc1Var = this.f;
        int height = lc1Var.getHeight();
        int M = this.N0 ? pm.M(44.0f) : this.s0 ? Math.max(pm.M(44.0f), height) : Math.min(pm.M(82.0f), height);
        if (!this.N0 && this.F0) {
            M += pm.M(50.0f);
        }
        float f7 = M;
        int f8 = (int) this.y0.f(false, f7);
        if (f8 != this.z0) {
            r(f8);
            yjf yjfVar = this.m0;
            if (yjfVar != null) {
                yjfVar.a(Integer.valueOf(f8));
            }
            this.z0 = M;
        }
        y();
        int M2 = pm.M(7.0f);
        int M3 = pm.M(8.0f);
        boolean z = this instanceof wg8;
        RectF rectF4 = this.E0;
        RectF rectF5 = this.D0;
        if (z) {
            if (!this.N0) {
                float V1 = pm.V1(pm.O(-1.0f), pm.O(1.0f), this.r0);
                xv3 editText = lc1Var.getEditText();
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
                xv3 editText2 = lc1Var.getEditText();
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
        en0 en0Var = this.k0;
        if (en0Var != null) {
            if (this.l0 == null) {
                cn0 c = en0Var.c(this, null, false);
                c.q(u3h.i(this.a));
                c.r(pm.M(5.0f));
                c.s(pm.M(22.0f));
                this.l0 = c;
            }
            Rect rect = pm.Q;
            rectF5.round(rect);
            rect.inset(-pm.Y1(this.r0, pm.M(1.0f), pm.M(5.0f)), -pm.M(5.0f));
            this.l0.setBounds(rect);
            this.l0.draw(canvas2);
            qc1Var = this;
            rectF = rectF5;
            f2 = Y1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            rn0 rn0Var3 = this.V;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(rn0Var3, canvas, rectF5, Y1, false, 0.0f, 0.0f, true);
                qc1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = Y1;
                paint2.setAlpha(pm.Y1(qc1Var.r0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                qc1Var = this;
                rectF = rectF5;
                f2 = Y1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = rn0Var3.d();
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
        un unVar = qc1Var.P0;
        float f11 = unVar.c;
        float e = unVar.e(qc1Var.N0);
        if (Math.abs(f11 - e) <= 0.001f) {
        }
        qc1Var.n();
        if (e > 0.0f) {
            canvas2.saveLayerAlpha(rectF, ws7.d4, 31);
        }
        if (!qc1Var.F0 || (rn0Var = qc1Var.W) == null || (rn0Var2 = qc1Var.U) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (qc1Var.N0) {
                float max = rectF.bottom - (qc1Var.s0 ? Math.max(pm.M(46.0f), lc1Var.getHeight()) : Math.min(pm.M(f), lc1Var.getHeight()));
                f5 = max - pm.M(f4);
                f6 = 1.0f - unVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f12 = f5;
            Paint c2 = rn0Var.c(f6);
            Paint c3 = rn0Var2.c(f6);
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
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, ws7.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = qc1Var.I0;
            if (path == null) {
                qc1Var.I0 = new Path();
            } else {
                path.rewind();
            }
            float Y12 = pm.Y1(qc1Var.r0, pm.M(f3), 0);
            Path path2 = qc1Var.I0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, Y12, Y12, direction);
            canvas2.clipPath(qc1Var.I0);
            ore oreVar = qc1Var.G0;
            if (oreVar != null) {
                oreVar.p = (int) (rectF2.width() - pm.M(40.0f));
                oreVar.c(rectF2.left + pm.M(20.0f), f12 + pm.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = qc1Var.K0;
            if (path3 == null) {
                qc1Var.K0 = new Path();
                float[] fArr = new float[8];
                qc1Var.L0 = fArr;
                float M4 = pm.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = qc1Var.L0;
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
            qc1Var.K0.addRoundRect(rectF3, qc1Var.L0, direction);
            if (qc1Var.J0 == null) {
                Paint paint5 = new Paint();
                qc1Var.J0 = paint5;
                paint5.setColor(-1);
            }
            qc1Var.J0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(qc1Var.K0, qc1Var.J0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            ore oreVar2 = qc1Var.H0;
            if (oreVar2 != null) {
                oreVar2.p = (int) (rectF2.width() - pm.M(40.0f));
                oreVar2.c(rectF2.left + pm.M(20.0f), f12 + pm.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (e > 0.0f) {
            int i4 = qc1Var.O0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - pm.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + pm.M(20.0f) : i4;
            float M7 = rectF2.bottom - pm.M(20.0f);
            float max2 = Math.max(Math.max(n3i.a(rectF2.left, rectF2.top, M6, M7), n3i.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(n3i.a(rectF2.right, rectF2.top, M6, M7), n3i.a(rectF2.right, rectF2.bottom, M6, M7))) * e;
            if (qc1Var.Q0 == null) {
                Paint paint6 = new Paint(i2);
                qc1Var.Q0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                qc1Var.R0 = radialGradient;
                qc1Var.Q0.setShader(radialGradient);
                qc1Var.U0 = new Matrix();
                Paint paint7 = new Paint(1);
                qc1Var.S0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                qc1Var.T0 = radialGradient2;
                qc1Var.S0.setShader(radialGradient2);
            }
            qc1Var.U0.reset();
            qc1Var.U0.postTranslate(M6, M7);
            qc1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            qc1Var.R0.setLocalMatrix(qc1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, qc1Var.Q0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, ws7.d4, 31);
            qc1Var.j(canvas2, rectF2);
            qc1Var.U0.reset();
            qc1Var.U0.postTranslate(M6, M7);
            qc1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            qc1Var.T0.setLocalMatrix(qc1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, qc1Var.S0);
            canvas2.restore();
            canvas2.restore();
            if (!(qc1Var instanceof eeb)) {
                qc1Var.k(canvas2, rectF2, e);
            }
        }
        canvas2.restore();
        if (qc1Var.k0 == null) {
            qc1Var.M0.rewind();
            qc1Var.M0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(qc1Var.M0);
            ogb ogbVar = qc1Var.c;
            ogbVar.m = f2;
            ogbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            ogbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                a61 a61Var = this.i0;
                if (action != 0 || this.s0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        a61Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof ad1) && ((ad1) this).R1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    lc1 lc1Var = this.f;
                    if (i >= childCount) {
                        this.P.b(false);
                        lc1Var.getEditText().setForceCursorEnd(true);
                        lc1Var.getEditText().requestFocus();
                        dw3 dw3Var = lc1Var.a;
                        dw3Var.requestFocus();
                        iw3 iw3Var = lc1Var.T;
                        if (iw3Var != null) {
                            ((s12) ((jt2) iw3Var).b).v(dw3Var);
                        } else {
                            pm.J3(dw3Var);
                        }
                        lc1Var.getEditText().setScrollY(0);
                        a61Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && lc1Var != childAt) {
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
        if (this instanceof wg8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.r0) * Math.max(0, (r1.getHeight() - pm.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ws7.d4, 31);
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
        return zhf.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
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
        lc1 lc1Var = this.f;
        if (lc1Var != null && lc1Var.getEditText() != null) {
            try {
                return lc1Var.getEditText().getSelectionEnd() - lc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(rn0 rn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        lc1 lc1Var = this.f;
        lc1Var.getEditText().invalidate();
        lc1Var.getEmojiButton().invalidate();
        mc1 mc1Var = this.Q;
        if (mc1Var != null) {
            mc1Var.invalidate();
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
            Bitmap bitmap = this.K;
            if (bitmap != null) {
                bitmap.recycle();
                this.K = null;
            }
            TextPaint textPaint = this.L;
            textPaint.setColor(-16777216);
            textPaint.setTextSize(pm.M(16.0f));
            String M0 = rf6.M0(2131754447, null);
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
        lc1 lc1Var = this.f;
        boolean z = lc1Var.y;
        d16 d16Var = this.P;
        if (z && lc1Var.getEmojiView() != null) {
            if (d16Var.c()) {
                lc1Var.getEmojiView().y();
                return true;
            }
            ew3 ew3Var = lc1Var.d;
            if (ew3Var != null) {
                ew3Var.y();
                lc1Var.d.r(false);
            }
            return true;
        }
        if (lc1Var.e) {
            lc1Var.m(true);
            return true;
        }
        if ((!lc1Var.w && !d16Var.c()) || d16Var.d) {
            return false;
        }
        lc1Var.l();
        lc1Var.m(true);
        return true;
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(en0 en0Var) {
        this.k0 = en0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        mc1 mc1Var = this.Q;
        if (mc1Var != null) {
            mc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(yjf yjfVar) {
        this.m0 = yjfVar;
    }

    public void setOnKeyboardOpen(yjf yjfVar) {
        this.n0 = yjfVar;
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
        this.G0 = new ore(charSequence2, 14.0f, pm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new ore(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof ad1;
    }

    public void x(int i) {
        cqa cqaVar = this.O;
        if (cqaVar != null) {
            cqaVar.K();
        }
        lc1 lc1Var = this.f;
        if (lc1Var.e) {
            i = Math.max(0, lc1Var.getEmojiPadding() + a());
        } else if (lc1Var.Q) {
            i = Math.max(0, lc1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (cqaVar == null ? 0 : cqaVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof wg8)) {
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
                objectAnimator2.setInterpolator(t43.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        this.p0 = max > pm.M(20.0f);
        jc1 jc1Var = this.q0;
        pm.r(jc1Var);
        pm.h3(jc1Var);
        if (max < pm.M(20.0f)) {
            lc1Var.getEditText().clearFocus();
            lc1Var.m(true);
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

    public void setUiBlurBitmap(akf akfVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
