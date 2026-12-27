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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class me1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public vmd G0;
    public final Paint H;
    public vmd H0;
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
    public final c5b O;
    public int O0;
    public final ia6 P;
    public final go P0;
    public ie1 Q;
    public Paint Q0;
    public int R;
    public RadialGradient R0;
    public final po0 S;
    public Paint S0;
    public final to0 T;
    public RadialGradient T0;
    public final to0 U;
    public Matrix U0;
    public final to0 V;
    public final to0 W;
    public bqd a;
    public to0 a0;
    public final FrameLayout b;
    public int b0;
    public final nwb c;
    public boolean c0;
    public final nwb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final ge1 f;
    public int f0;
    public final ee1 g0;
    public final Drawable h;
    public boolean h0;
    public final o71 i0;
    public ObjectAnimator j0;
    public go0 k0;
    public eo0 l0;
    public ege m0;
    public final jr2 n;
    public ege n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final ee1 q0;
    public final je1 r;
    public float r0;
    public final FrameLayout s;
    public boolean s0;
    public ValueAnimator t0;
    public Bitmap u0;
    public BitmapShader v0;
    public final ip w;
    public Matrix w0;
    public int x;
    public Paint x0;
    public long y;
    public final go y0;
    public int z0;

    public me1(Context context, FrameLayout frameLayout, c5b c5bVar, FrameLayout frameLayout2, bqd bqdVar, po0 po0Var) {
        super(context);
        nwb nwbVar = new nwb();
        this.c = nwbVar;
        nwb nwbVar2 = new nwb();
        this.d = nwbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        byte b = 0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        this.L = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.M = paint3;
        this.R = -4;
        this.b0 = aee.w0;
        this.g0 = new ee1(this, b);
        this.i0 = new o71(this, 1.0f, 3.0f);
        this.q0 = new ee1(this, (byte) 1);
        c93 c93Var = c93.h;
        this.y0 = new go(this, 0L, 300L, c93Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new go(500L, this, c93Var);
        this.a = bqdVar;
        this.N = frameLayout;
        this.O = c5bVar;
        this.b = frameLayout2;
        this.S = po0Var;
        this.V = new to0(po0Var, this, 0, !g());
        this.W = new to0(po0Var, this, 8, false);
        this.U = new to0(po0Var, this, 9, false);
        nwbVar.l = true;
        int i = fqd.X5;
        float f = 0.0f;
        nwbVar.a = new fe1(bqdVar, i, f, b);
        nwbVar.a();
        nwbVar.g.setColor(0);
        nwbVar.invalidateSelf();
        nwbVar2.l = true;
        nwbVar2.a = new fe1(bqdVar, i, f, (byte) 1);
        nwbVar2.a();
        nwbVar2.g.setColor(0);
        nwbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.P = new ia6(frameLayout, false, new xi2(this, (byte) 10));
        ge1 ge1Var = new ge1(this, context, c5bVar, getEditTextStyle(), new ta3(), bqdVar, po0Var);
        this.f = ge1Var;
        ge1Var.d0 = true;
        ge1Var.getEditText().addTextChangedListener(new ak());
        ge1Var.setFocusable(true);
        ge1Var.setFocusableInTouchMode(true);
        ge1Var.getEditText().u0 = true;
        ge1Var.getEditText().w0 = new d(this, (byte) 22);
        ge1Var.getEditText().setSupportRtlHint(true);
        this.T = new to0(po0Var, ge1Var.getEditText(), g() ? 1 : 2, false);
        ge1Var.getEditText().setHintColor(-1);
        ge1Var.getEditText().s(oo6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        ge1Var.getEditText().setTranslationX(an.M(-26.0f));
        boolean z = this instanceof ir8;
        if (z) {
            ge1Var.getEditText().setGravity(48);
        }
        ge1Var.getEmojiButton().setAlpha(0.0f);
        ge1Var.getEmojiButton().setTranslationY(an.M(z ? 1.0f : -1.0f));
        ge1Var.setTranslationY(an.M(z ? 1.0f : -1.0f));
        ge1Var.getEditText().addTextChangedListener(new he1(this));
        ge1Var.getEditText().setLinkTextColor(-1);
        addView(ge1Var, hyg.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        je1 je1Var = new je1(context);
        this.r = je1Var;
        y4h.b(je1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        hrd.x(this, mutate, fqd.O5, null, PorterDuff.Mode.SRC_IN);
        jr2 jr2Var = new jr2(fqd.I(an.M(18.0f), fqd.u0(fqd.ig, bqdVar)), mutate, 0, an.M(1.0f));
        this.n = jr2Var;
        int M = an.M(36.0f);
        int M2 = an.M(36.0f);
        jr2Var.h = M;
        jr2Var.n = M2;
        je1Var.setImageDrawable(jr2Var);
        je1Var.setScaleType(ImageView.ScaleType.CENTER);
        je1Var.setContentDescription(oo6.M0(2131751277, null));
        je1Var.setAlpha(0.0f);
        je1Var.setVisibility(8);
        je1Var.setOnClickListener(new s91(this, (byte) 5));
        addView(je1Var, hyg.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        ip ipVar = new ip(context, false, true, true);
        this.w = ipVar;
        ipVar.setGravity(17);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTextColor(-1);
        ipVar.b(0.4f, 320L, c93Var);
        ipVar.setTypeface(an.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(an.M(2.0f));
        frameLayout3.addView(ipVar, hyg.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, hyg.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return an.n;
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
        me1 me1Var;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        RectF rectF2;
        to0 to0Var;
        to0 to0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.B0) {
            return;
        }
        ge1 ge1Var = this.f;
        int height = ge1Var.getHeight();
        int M = this.N0 ? an.M(44.0f) : this.s0 ? Math.max(an.M(44.0f), height) : Math.min(an.M(82.0f), height);
        if (!this.N0 && this.F0) {
            M += an.M(50.0f);
        }
        float f7 = M;
        int f8 = (int) this.y0.f(false, f7);
        if (f8 != this.z0) {
            r(f8);
            ege egeVar = this.m0;
            if (egeVar != null) {
                egeVar.a(Integer.valueOf(f8));
            }
            this.z0 = M;
        }
        y();
        int M2 = an.M(7.0f);
        int M3 = an.M(8.0f);
        boolean z = this instanceof ir8;
        RectF rectF4 = this.E0;
        RectF rectF5 = this.D0;
        if (z) {
            if (!this.N0) {
                float V1 = an.V1(an.O(-1.0f), an.O(1.0f), this.r0);
                n04 editText = ge1Var.getEditText();
                this.A0 = V1;
                editText.setTranslationY(V1);
            }
            float f9 = M2;
            float f10 = M3;
            rectF5.set(f9, f10, getWidth() - M2, M3 + f8);
            rectF4.set(f9, f10, getWidth() - M2, an.M(24.0f) + r4);
            f = 82.0f;
        } else {
            f = 82.0f;
            float V12 = (an.V1(an.O(1.0f), an.O(-1.0f), this.r0) + f7) - f8;
            if (Math.abs(this.A0 - V12) >= 1.0f && !this.N0) {
                n04 editText2 = ge1Var.getEditText();
                this.A0 = V12;
                editText2.setTranslationY(V12);
            }
            rectF5.set(M2, (getHeight() - M3) - f8, getWidth() - M2, getHeight() - M3);
            rectF4.set(0.0f, (getHeight() - f8) - an.M(24.0f), getWidth(), getHeight());
        }
        canvas2.save();
        float a = this.i0.a(0.018f);
        canvas2.scale(a, a, rectF5.centerX(), rectF5.centerY());
        float Y1 = an.Y1(this.r0 * 0.0f, an.M(21.0f), 0);
        go0 go0Var = this.k0;
        if (go0Var != null) {
            if (this.l0 == null) {
                eo0 c = go0Var.c(this, null, false);
                c.q(d0g.i(this.a));
                c.r(an.M(5.0f));
                c.s(an.M(22.0f));
                this.l0 = c;
            }
            Rect rect = an.Q;
            rectF5.round(rect);
            rect.inset(-an.Y1(this.r0, an.M(1.0f), an.M(5.0f)), -an.M(5.0f));
            this.l0.setBounds(rect);
            this.l0.draw(canvas2);
            me1Var = this;
            rectF = rectF5;
            f2 = Y1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            to0 to0Var3 = this.V;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(to0Var3, canvas, rectF5, Y1, false, 0.0f, 0.0f, true);
                me1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = Y1;
                paint2.setAlpha(an.Y1(me1Var.r0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                me1Var = this;
                rectF = rectF5;
                f2 = Y1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = to0Var3.d();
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
        go goVar = me1Var.P0;
        float f11 = goVar.c;
        float e = goVar.e(me1Var.N0);
        if (Math.abs(f11 - e) <= 0.001f) {
        }
        me1Var.n();
        if (e > 0.0f) {
            canvas2.saveLayerAlpha(rectF, q28.d4, 31);
        }
        if (!me1Var.F0 || (to0Var = me1Var.W) == null || (to0Var2 = me1Var.U) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (me1Var.N0) {
                float max = rectF.bottom - (me1Var.s0 ? Math.max(an.M(46.0f), ge1Var.getHeight()) : Math.min(an.M(f), ge1Var.getHeight()));
                f5 = max - an.M(f4);
                f6 = 1.0f - goVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f12 = f5;
            Paint c2 = to0Var.c(f6);
            Paint c3 = to0Var2.c(f6);
            RectF rectF6 = an.P;
            rectF6.set(rectF.left + an.M(10.0f), f12 + an.M(10.0f), rectF.right - an.M(10.0f), f12 + an.M(52.0f));
            if (c2 != null) {
                canvas2.drawRoundRect(rectF6, an.M(5.0f), an.M(5.0f), c2);
            }
            if (c3 != null) {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, q28.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = me1Var.I0;
            if (path == null) {
                me1Var.I0 = new Path();
            } else {
                path.rewind();
            }
            float Y12 = an.Y1(me1Var.r0, an.M(f3), 0);
            Path path2 = me1Var.I0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, Y12, Y12, direction);
            canvas2.clipPath(me1Var.I0);
            vmd vmdVar = me1Var.G0;
            if (vmdVar != null) {
                vmdVar.p = (int) (rectF2.width() - an.M(40.0f));
                vmdVar.c(rectF2.left + an.M(20.0f), f12 + an.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = me1Var.K0;
            if (path3 == null) {
                me1Var.K0 = new Path();
                float[] fArr = new float[8];
                me1Var.L0 = fArr;
                float M4 = an.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = me1Var.L0;
                fArr2[i3] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[4] = 0.0f;
                float M5 = an.M(5.0f);
                fArr2[7] = M5;
                fArr2[6] = M5;
            } else {
                path3.rewind();
            }
            float f13 = rectF3.left;
            rectF3.set(f13, rectF3.top, an.M(3.0f) + f13, rectF3.bottom);
            me1Var.K0.addRoundRect(rectF3, me1Var.L0, direction);
            if (me1Var.J0 == null) {
                Paint paint5 = new Paint();
                me1Var.J0 = paint5;
                paint5.setColor(-1);
            }
            me1Var.J0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(me1Var.K0, me1Var.J0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            vmd vmdVar2 = me1Var.H0;
            if (vmdVar2 != null) {
                vmdVar2.p = (int) (rectF2.width() - an.M(40.0f));
                vmdVar2.c(rectF2.left + an.M(20.0f), f12 + an.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (e > 0.0f) {
            int i4 = me1Var.O0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - an.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + an.M(20.0f) : i4;
            float M7 = rectF2.bottom - an.M(20.0f);
            float max2 = Math.max(Math.max(izg.a(rectF2.left, rectF2.top, M6, M7), izg.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(izg.a(rectF2.right, rectF2.top, M6, M7), izg.a(rectF2.right, rectF2.bottom, M6, M7))) * e;
            if (me1Var.Q0 == null) {
                Paint paint6 = new Paint(i2);
                me1Var.Q0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                me1Var.R0 = radialGradient;
                me1Var.Q0.setShader(radialGradient);
                me1Var.U0 = new Matrix();
                Paint paint7 = new Paint(1);
                me1Var.S0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                me1Var.T0 = radialGradient2;
                me1Var.S0.setShader(radialGradient2);
            }
            me1Var.U0.reset();
            me1Var.U0.postTranslate(M6, M7);
            me1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            me1Var.R0.setLocalMatrix(me1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, me1Var.Q0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, q28.d4, 31);
            me1Var.j(canvas2, rectF2);
            me1Var.U0.reset();
            me1Var.U0.postTranslate(M6, M7);
            me1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            me1Var.T0.setLocalMatrix(me1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, me1Var.S0);
            canvas2.restore();
            canvas2.restore();
            if (!(me1Var instanceof dub)) {
                me1Var.k(canvas2, rectF2, e);
            }
        }
        canvas2.restore();
        if (me1Var.k0 == null) {
            me1Var.M0.rewind();
            me1Var.M0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(me1Var.M0);
            nwb nwbVar = me1Var.c;
            nwbVar.m = f2;
            nwbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            nwbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                o71 o71Var = this.i0;
                if (action != 0 || this.s0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        o71Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof we1) && ((we1) this).R1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    ge1 ge1Var = this.f;
                    if (i >= childCount) {
                        this.P.b(false);
                        ge1Var.getEditText().setForceCursorEnd(true);
                        ge1Var.getEditText().requestFocus();
                        u04 u04Var = ge1Var.a;
                        u04Var.requestFocus();
                        z04 z04Var = ge1Var.T;
                        if (z04Var != null) {
                            ((s42) ((xef) z04Var).b).v(u04Var);
                        } else {
                            an.J3(u04Var);
                        }
                        ge1Var.getEditText().setScrollY(0);
                        o71Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && ge1Var != childAt) {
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
        if (this instanceof ir8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.r0) * Math.max(0, (r1.getHeight() - an.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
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
        canvas.drawRect(f, f2, rectF.right, an.M(10.0f) + f2, paint);
        matrix.reset();
        matrix.postRotate(180.0f);
        matrix.postTranslate(0.0f, rectF.bottom);
        linearGradient.setLocalMatrix(matrix);
        canvas.drawRect(rectF.left, rectF.bottom - an.M(10.0f), rectF.right, rectF.bottom, paint);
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
        return aee.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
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
        return Math.min(an.M(82.0f), this.f.getHeight());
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
        ge1 ge1Var = this.f;
        if (ge1Var != null && ge1Var.getEditText() != null) {
            try {
                return ge1Var.getEditText().getSelectionEnd() - ge1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(to0 to0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        ge1 ge1Var = this.f;
        ge1Var.getEditText().invalidate();
        ge1Var.getEmojiButton().invalidate();
        ie1 ie1Var = this.Q;
        if (ie1Var != null) {
            ie1Var.invalidate();
        }
        if (ge1Var.getEmojiView() == null || !g()) {
            return;
        }
        ge1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(an.M(16.0f));
            String M0 = oo6.M0(2131754447, null);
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
        ge1 ge1Var = this.f;
        boolean z = ge1Var.y;
        ia6 ia6Var = this.P;
        if (z && ge1Var.getEmojiView() != null) {
            if (ia6Var.c()) {
                ge1Var.getEmojiView().y();
                return true;
            }
            v04 v04Var = ge1Var.d;
            if (v04Var != null) {
                v04Var.y();
                ge1Var.d.r(false);
            }
            return true;
        }
        if (ge1Var.e) {
            ge1Var.m(true);
            return true;
        }
        if ((!ge1Var.w && !ia6Var.c()) || ia6Var.d) {
            return false;
        }
        ge1Var.l();
        ge1Var.m(true);
        return true;
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(go0 go0Var) {
        this.k0 = go0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        ie1 ie1Var = this.Q;
        if (ie1Var != null) {
            ie1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(ege egeVar) {
        this.m0 = egeVar;
    }

    public void setOnKeyboardOpen(ege egeVar) {
        this.n0 = egeVar;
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
        this.G0 = new vmd(charSequence2, 14.0f, an.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new vmd(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof we1;
    }

    public void x(int i) {
        c5b c5bVar = this.O;
        if (c5bVar != null) {
            c5bVar.K();
        }
        ge1 ge1Var = this.f;
        if (ge1Var.e) {
            i = Math.max(0, ge1Var.getEmojiPadding() + a());
        } else if (ge1Var.Q) {
            i = Math.max(0, ge1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (c5bVar == null ? 0 : c5bVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof ir8)) {
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.o0.cancel();
                this.o0 = null;
            }
            this.o0 = ObjectAnimator.ofFloat(view, (Property<View, Float>) FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = an.M(20.0f);
            ObjectAnimator objectAnimator2 = this.o0;
            if (max > M) {
                objectAnimator2.setInterpolator(kb.w);
                this.o0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(c93.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        this.p0 = max > an.M(20.0f);
        ee1 ee1Var = this.q0;
        an.r(ee1Var);
        an.h3(ee1Var);
        if (max < an.M(20.0f)) {
            ge1Var.getEditText().clearFocus();
            ge1Var.m(true);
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

    public void setUiBlurBitmap(gge ggeVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
