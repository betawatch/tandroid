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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class sb1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public enb D0;
    public final Paint E;
    public enb E0;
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
    public final jpa L;
    public int L0;
    public final sy5 M;
    public final lm M0;
    public ob1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final tl0 P;
    public Paint P0;
    public final xl0 Q;
    public RadialGradient Q0;
    public final xl0 R;
    public Matrix R0;
    public final xl0 S;
    public final xl0 T;
    public xl0 U;
    public int V;
    public boolean W;
    public kqb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final jgb c;
    public int c0;
    public final jgb d;
    public final jb1 d0;
    public final Paint e;
    public boolean e0;
    public final mb1 f;
    public final w41 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public ll0 h0;
    public jl0 i0;
    public gfc j0;
    public gfc k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final in2 n;
    public final jb1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final pb1 r;
    public Bitmap r0;
    public final FrameLayout s;
    public BitmapShader s0;
    public Matrix t0;
    public Paint u0;
    public final lm v0;
    public final hn w;
    public int w0;
    public int x;
    public float x0;
    public long y;
    public boolean y0;
    public final RectF z0;

    public sb1(Context context, FrameLayout frameLayout, jpa jpaVar, FrameLayout frameLayout2, kqb kqbVar, tl0 tl0Var) {
        super(context);
        jgb jgbVar = new jgb();
        this.c = jgbVar;
        jgb jgbVar2 = new jgb();
        this.d = jgbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.E = paint2;
        byte b = 0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        this.I = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.J = paint3;
        this.O = -4;
        this.V = pdc.t0;
        this.d0 = new jb1(this, b);
        this.f0 = new w41(this, 1.0f, 3.0f);
        this.n0 = new jb1(this, (byte) 1);
        t43 t43Var = t43.h;
        this.v0 = new lm(this, 0L, 300L, t43Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new lm(500L, this, t43Var);
        this.a = kqbVar;
        this.K = frameLayout;
        this.L = jpaVar;
        this.b = frameLayout2;
        this.P = tl0Var;
        this.S = new xl0(tl0Var, this, 0, !g());
        this.T = new xl0(tl0Var, this, 8, false);
        this.R = new xl0(tl0Var, this, 9, false);
        jgbVar.l = true;
        int i = pqb.d6;
        float f = 0.0f;
        jgbVar.a = new kb1(kqbVar, i, f, b);
        jgbVar.a();
        jgbVar.g.setColor(0);
        jgbVar.invalidateSelf();
        jgbVar2.l = true;
        jgbVar2.a = new kb1(kqbVar, i, f, (byte) 1);
        jgbVar2.a();
        jgbVar2.g.setColor(0);
        jgbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.M = new sy5(frameLayout, false, new cf2(this, (byte) 11));
        mb1 mb1Var = new mb1(this, context, jpaVar, getEditTextStyle(), new g63(), kqbVar, tl0Var);
        this.f = mb1Var;
        mb1Var.T = true;
        mb1Var.getEditText().addTextChangedListener(new fi());
        mb1Var.setFocusable(true);
        mb1Var.setFocusableInTouchMode(true);
        mb1Var.getEditText().r0 = true;
        mb1Var.getEditText().t0 = new c(this, (byte) 22);
        mb1Var.getEditText().setSupportRtlHint(true);
        this.Q = new xl0(tl0Var, mb1Var.getEditText(), g() ? 1 : 2, false);
        mb1Var.getEditText().setHintColor(-1);
        mb1Var.getEditText().r(sc6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        mb1Var.getEditText().setTranslationX(gl.M(-26.0f));
        boolean z = this instanceof pd8;
        if (z) {
            mb1Var.getEditText().setGravity(48);
        }
        mb1Var.getEmojiButton().setAlpha(0.0f);
        mb1Var.getEmojiButton().setTranslationY(gl.M(z ? 1.0f : -1.0f));
        mb1Var.setTranslationY(gl.M(z ? 1.0f : -1.0f));
        mb1Var.getEditText().addTextChangedListener(new nb1(this));
        mb1Var.getEditText().setLinkTextColor(-1);
        addView(mb1Var, que.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        pb1 pb1Var = new pb1(context);
        this.r = pb1Var;
        g1f.b(pb1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        nrb.x(this, mutate, pqb.U5, null, PorterDuff.Mode.SRC_IN);
        in2 in2Var = new in2(pqb.K(gl.M(18.0f), pqb.v0(pqb.qg, kqbVar)), mutate, 0, gl.M(1.0f));
        this.n = in2Var;
        int M = gl.M(36.0f);
        int M2 = gl.M(36.0f);
        in2Var.h = M;
        in2Var.n = M2;
        pb1Var.setImageDrawable(in2Var);
        pb1Var.setScaleType(ImageView.ScaleType.CENTER);
        pb1Var.setContentDescription(sc6.M0(2131751311, null));
        pb1Var.setAlpha(0.0f);
        pb1Var.setVisibility(8);
        pb1Var.setOnClickListener(new t81(this, (byte) 3));
        addView(pb1Var, que.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        hn hnVar = new hn(context, false, true, true);
        this.w = hnVar;
        hnVar.setGravity(17);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTextColor(-1);
        hnVar.b(0.4f, 320L, t43Var);
        hnVar.setTypeface(gl.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(gl.M(2.0f));
        frameLayout3.addView(hnVar, que.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, que.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return gl.n;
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
        sb1 sb1Var;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        RectF rectF2;
        xl0 xl0Var;
        xl0 xl0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.y0) {
            return;
        }
        mb1 mb1Var = this.f;
        int height = mb1Var.getHeight();
        int M = this.K0 ? gl.M(44.0f) : this.p0 ? Math.max(gl.M(44.0f), height) : Math.min(gl.M(82.0f), height);
        if (!this.K0 && this.C0) {
            M += gl.M(50.0f);
        }
        float f7 = M;
        int e = (int) this.v0.e(false, f7);
        if (e != this.w0) {
            r(e);
            gfc gfcVar = this.j0;
            if (gfcVar != null) {
                gfcVar.a(Integer.valueOf(e));
            }
            this.w0 = M;
        }
        y();
        int M2 = gl.M(7.0f);
        int M3 = gl.M(8.0f);
        boolean z = this instanceof pd8;
        RectF rectF4 = this.B0;
        RectF rectF5 = this.A0;
        if (z) {
            if (!this.K0) {
                float S1 = gl.S1(gl.O(-1.0f), gl.O(1.0f), this.o0);
                hu3 editText = mb1Var.getEditText();
                this.x0 = S1;
                editText.setTranslationY(S1);
            }
            float f8 = M2;
            float f9 = M3;
            rectF5.set(f8, f9, getWidth() - M2, M3 + e);
            rectF4.set(f8, f9, getWidth() - M2, gl.M(24.0f) + r4);
            f = 82.0f;
        } else {
            f = 82.0f;
            float S12 = (gl.S1(gl.O(1.0f), gl.O(-1.0f), this.o0) + f7) - e;
            if (Math.abs(this.x0 - S12) >= 1.0f && !this.K0) {
                hu3 editText2 = mb1Var.getEditText();
                this.x0 = S12;
                editText2.setTranslationY(S12);
            }
            rectF5.set(M2, (getHeight() - M3) - e, getWidth() - M2, getHeight() - M3);
            rectF4.set(0.0f, (getHeight() - e) - gl.M(24.0f), getWidth(), getHeight());
        }
        canvas2.save();
        float a = this.f0.a(0.018f);
        canvas2.scale(a, a, rectF5.centerX(), rectF5.centerY());
        float V1 = gl.V1(this.o0 * 0.0f, gl.M(21.0f), 0);
        ll0 ll0Var = this.h0;
        if (ll0Var != null) {
            if (this.i0 == null) {
                jl0 c = ll0Var.c(this, null, false);
                c.q(awd.i(this.a));
                c.r(gl.M(5.0f));
                c.s(gl.M(22.0f));
                this.i0 = c;
            }
            Rect rect = gl.Q;
            rectF5.round(rect);
            rect.inset(-gl.V1(this.o0, gl.M(1.0f), gl.M(5.0f)), -gl.M(5.0f));
            this.i0.setBounds(rect);
            this.i0.draw(canvas2);
            sb1Var = this;
            rectF = rectF5;
            f2 = V1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            xl0 xl0Var3 = this.S;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(xl0Var3, canvas, rectF5, V1, false, 0.0f, 0.0f, true);
                sb1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = V1;
                paint2.setAlpha(gl.V1(sb1Var.o0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                sb1Var = this;
                rectF = rectF5;
                f2 = V1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = xl0Var3.d();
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
        lm lmVar = sb1Var.M0;
        float f10 = lmVar.c;
        float d2 = lmVar.d(sb1Var.K0);
        if (Math.abs(f10 - d2) <= 0.001f) {
        }
        sb1Var.n();
        if (d2 > 0.0f) {
            canvas2.saveLayerAlpha(rectF, ep7.d4, 31);
        }
        if (!sb1Var.C0 || (xl0Var = sb1Var.T) == null || (xl0Var2 = sb1Var.R) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (sb1Var.K0) {
                float max = rectF.bottom - (sb1Var.p0 ? Math.max(gl.M(46.0f), mb1Var.getHeight()) : Math.min(gl.M(f), mb1Var.getHeight()));
                f5 = max - gl.M(f4);
                f6 = 1.0f - lmVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f11 = f5;
            Paint c2 = xl0Var.c(f6);
            Paint c3 = xl0Var2.c(f6);
            RectF rectF6 = gl.P;
            rectF6.set(rectF.left + gl.M(10.0f), f11 + gl.M(10.0f), rectF.right - gl.M(10.0f), f11 + gl.M(52.0f));
            if (c2 != null) {
                canvas2.drawRoundRect(rectF6, gl.M(5.0f), gl.M(5.0f), c2);
            }
            if (c3 != null) {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, ep7.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = sb1Var.F0;
            if (path == null) {
                sb1Var.F0 = new Path();
            } else {
                path.rewind();
            }
            float V12 = gl.V1(sb1Var.o0, gl.M(f3), 0);
            Path path2 = sb1Var.F0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, V12, V12, direction);
            canvas2.clipPath(sb1Var.F0);
            enb enbVar = sb1Var.D0;
            if (enbVar != null) {
                enbVar.p = (int) (rectF2.width() - gl.M(40.0f));
                enbVar.c(rectF2.left + gl.M(20.0f), f11 + gl.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = sb1Var.H0;
            if (path3 == null) {
                sb1Var.H0 = new Path();
                float[] fArr = new float[8];
                sb1Var.I0 = fArr;
                float M4 = gl.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = sb1Var.I0;
                fArr2[i3] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[4] = 0.0f;
                float M5 = gl.M(5.0f);
                fArr2[7] = M5;
                fArr2[6] = M5;
            } else {
                path3.rewind();
            }
            float f12 = rectF3.left;
            rectF3.set(f12, rectF3.top, gl.M(3.0f) + f12, rectF3.bottom);
            sb1Var.H0.addRoundRect(rectF3, sb1Var.I0, direction);
            if (sb1Var.G0 == null) {
                Paint paint5 = new Paint();
                sb1Var.G0 = paint5;
                paint5.setColor(-1);
            }
            sb1Var.G0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(sb1Var.H0, sb1Var.G0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            enb enbVar2 = sb1Var.E0;
            if (enbVar2 != null) {
                enbVar2.p = (int) (rectF2.width() - gl.M(40.0f));
                enbVar2.c(rectF2.left + gl.M(20.0f), f11 + gl.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (d2 > 0.0f) {
            int i4 = sb1Var.L0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - gl.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + gl.M(20.0f) : i4;
            float M7 = rectF2.bottom - gl.M(20.0f);
            float max2 = Math.max(Math.max(awe.a(rectF2.left, rectF2.top, M6, M7), awe.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(awe.a(rectF2.right, rectF2.top, M6, M7), awe.a(rectF2.right, rectF2.bottom, M6, M7))) * d2;
            if (sb1Var.N0 == null) {
                Paint paint6 = new Paint(i2);
                sb1Var.N0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                sb1Var.O0 = radialGradient;
                sb1Var.N0.setShader(radialGradient);
                sb1Var.R0 = new Matrix();
                Paint paint7 = new Paint(1);
                sb1Var.P0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                sb1Var.Q0 = radialGradient2;
                sb1Var.P0.setShader(radialGradient2);
            }
            sb1Var.R0.reset();
            sb1Var.R0.postTranslate(M6, M7);
            sb1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            sb1Var.O0.setLocalMatrix(sb1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, sb1Var.N0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, ep7.d4, 31);
            sb1Var.j(canvas2, rectF2);
            sb1Var.R0.reset();
            sb1Var.R0.postTranslate(M6, M7);
            sb1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            sb1Var.Q0.setLocalMatrix(sb1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, sb1Var.P0);
            canvas2.restore();
            canvas2.restore();
            if (!(sb1Var instanceof zdb)) {
                sb1Var.k(canvas2, rectF2, d2);
            }
        }
        canvas2.restore();
        if (sb1Var.h0 == null) {
            sb1Var.J0.rewind();
            sb1Var.J0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(sb1Var.J0);
            jgb jgbVar = sb1Var.c;
            jgbVar.m = f2;
            jgbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            jgbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                w41 w41Var = this.f0;
                if (action != 0 || this.p0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        w41Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof bc1) && ((bc1) this).O1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    mb1 mb1Var = this.f;
                    if (i >= childCount) {
                        this.M.b(false);
                        mb1Var.getEditText().setForceCursorEnd(true);
                        mb1Var.getEditText().requestFocus();
                        mu3 mu3Var = mb1Var.a;
                        mu3Var.requestFocus();
                        gl.F3(mu3Var);
                        mb1Var.getEditText().setScrollY(0);
                        w41Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && mb1Var != childAt) {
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
        if (this instanceof pd8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.o0) * Math.max(0, (r1.getHeight() - gl.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ep7.d4, 31);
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
        canvas.drawRect(f, f2, rectF.right, gl.M(10.0f) + f2, paint);
        matrix.reset();
        matrix.postRotate(180.0f);
        matrix.postTranslate(0.0f, rectF.bottom);
        linearGradient.setLocalMatrix(matrix);
        canvas.drawRect(rectF.left, rectF.bottom - gl.M(10.0f), rectF.right, rectF.bottom, paint);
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
        return pdc.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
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
        return Math.min(gl.M(82.0f), this.f.getHeight());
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
        mb1 mb1Var = this.f;
        if (mb1Var != null && mb1Var.getEditText() != null) {
            try {
                return mb1Var.getEditText().getSelectionEnd() - mb1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(xl0 xl0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        mb1 mb1Var = this.f;
        mb1Var.getEditText().invalidate();
        mb1Var.getEmojiButton().invalidate();
        ob1 ob1Var = this.N;
        if (ob1Var != null) {
            ob1Var.invalidate();
        }
        if (mb1Var.getEmojiView() == null || !g()) {
            return;
        }
        mb1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(gl.M(16.0f));
            String M0 = sc6.M0(2131754447, null);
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
        mb1 mb1Var = this.f;
        boolean z = mb1Var.y;
        sy5 sy5Var = this.M;
        if (z && mb1Var.getEmojiView() != null) {
            if (sy5Var.c()) {
                mb1Var.getEmojiView().z();
                return true;
            }
            nu3 nu3Var = mb1Var.d;
            if (nu3Var != null) {
                nu3Var.z();
                mb1Var.d.r(false);
            }
            return true;
        }
        if (mb1Var.e) {
            mb1Var.k(true);
            return true;
        }
        if ((!mb1Var.w && !sy5Var.c()) || sy5Var.d) {
            return false;
        }
        mb1Var.d();
        mb1Var.k(true);
        return true;
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(ll0 ll0Var) {
        this.h0 = ll0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        ob1 ob1Var = this.N;
        if (ob1Var != null) {
            ob1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(gfc gfcVar) {
        this.j0 = gfcVar;
    }

    public void setOnKeyboardOpen(gfc gfcVar) {
        this.k0 = gfcVar;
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
        this.D0 = new enb(charSequence2, 14.0f, gl.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new enb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof bc1;
    }

    public void x(int i) {
        jpa jpaVar = this.L;
        if (jpaVar != null) {
            jpaVar.R();
        }
        mb1 mb1Var = this.f;
        if (mb1Var.e) {
            i = Math.max(0, mb1Var.getEmojiPadding() + a());
        } else if (mb1Var.O) {
            i = Math.max(0, mb1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (jpaVar == null ? 0 : jpaVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof pd8)) {
            ObjectAnimator objectAnimator = this.l0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.l0.cancel();
                this.l0 = null;
            }
            this.l0 = ObjectAnimator.ofFloat(view, (Property<View, Float>) FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = gl.M(20.0f);
            ObjectAnimator objectAnimator2 = this.l0;
            if (max > M) {
                objectAnimator2.setInterpolator(gb.w);
                this.l0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(t43.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        this.m0 = max > gl.M(20.0f);
        jb1 jb1Var = this.n0;
        gl.r(jb1Var);
        gl.d3(jb1Var);
        if (max < gl.M(20.0f)) {
            mb1Var.getEditText().clearFocus();
            mb1Var.k(true);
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

    public void setUiBlurBitmap(ifc ifcVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
