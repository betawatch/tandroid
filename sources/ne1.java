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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ne1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public eod G0;
    public final Paint H;
    public eod H0;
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
    public final b6b O;
    public int O0;
    public final ka6 P;
    public final go P0;
    public je1 Q;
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
    public krd a;
    public to0 a0;
    public final FrameLayout b;
    public int b0;
    public final lxb c;
    public boolean c0;
    public final lxb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final he1 f;
    public int f0;
    public final fe1 g0;
    public final Drawable h;
    public boolean h0;
    public final p71 i0;
    public ObjectAnimator j0;
    public go0 k0;
    public eo0 l0;
    public qhe m0;
    public final kr2 n;
    public qhe n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final fe1 q0;
    public final ke1 r;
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

    public ne1(Context context, FrameLayout frameLayout, b6b b6bVar, FrameLayout frameLayout2, krd krdVar, po0 po0Var) {
        super(context);
        lxb lxbVar = new lxb();
        this.c = lxbVar;
        lxb lxbVar2 = new lxb();
        this.d = lxbVar2;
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
        this.b0 = mfe.w0;
        this.g0 = new fe1(this, b);
        this.i0 = new p71(this, 1.0f, 3.0f);
        this.q0 = new fe1(this, (byte) 1);
        d93 d93Var = d93.h;
        this.y0 = new go(this, 0L, 300L, d93Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new go(500L, this, d93Var);
        this.a = krdVar;
        this.N = frameLayout;
        this.O = b6bVar;
        this.b = frameLayout2;
        this.S = po0Var;
        this.V = new to0(po0Var, this, 0, !g());
        this.W = new to0(po0Var, this, 8, false);
        this.U = new to0(po0Var, this, 9, false);
        lxbVar.l = true;
        int i = ord.X5;
        float f = 0.0f;
        lxbVar.a = new ge1(krdVar, i, f, b);
        lxbVar.a();
        lxbVar.g.setColor(0);
        lxbVar.invalidateSelf();
        lxbVar2.l = true;
        lxbVar2.a = new ge1(krdVar, i, f, (byte) 1);
        lxbVar2.a();
        lxbVar2.g.setColor(0);
        lxbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.P = new ka6(frameLayout, false, new yi2(this, (byte) 10));
        he1 he1Var = new he1(this, context, b6bVar, getEditTextStyle(), new ua3(), krdVar, po0Var);
        this.f = he1Var;
        he1Var.d0 = true;
        he1Var.getEditText().addTextChangedListener(new ak());
        he1Var.setFocusable(true);
        he1Var.setFocusableInTouchMode(true);
        he1Var.getEditText().u0 = true;
        he1Var.getEditText().w0 = new d(this, (byte) 22);
        he1Var.getEditText().setSupportRtlHint(true);
        this.T = new to0(po0Var, he1Var.getEditText(), g() ? 1 : 2, false);
        he1Var.getEditText().setHintColor(-1);
        he1Var.getEditText().s(qo6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        he1Var.getEditText().setTranslationX(an.M(-26.0f));
        boolean z = this instanceof is8;
        if (z) {
            he1Var.getEditText().setGravity(48);
        }
        he1Var.getEmojiButton().setAlpha(0.0f);
        he1Var.getEmojiButton().setTranslationY(an.M(z ? 1.0f : -1.0f));
        he1Var.setTranslationY(an.M(z ? 1.0f : -1.0f));
        he1Var.getEditText().addTextChangedListener(new ie1(this));
        he1Var.getEditText().setLinkTextColor(-1);
        addView(he1Var, tzg.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        ke1 ke1Var = new ke1(context);
        this.r = ke1Var;
        m6h.b(ke1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        qsd.x(this, mutate, ord.O5, null, PorterDuff.Mode.SRC_IN);
        kr2 kr2Var = new kr2(ord.I(an.M(18.0f), ord.u0(ord.ig, krdVar)), mutate, 0, an.M(1.0f));
        this.n = kr2Var;
        int M = an.M(36.0f);
        int M2 = an.M(36.0f);
        kr2Var.h = M;
        kr2Var.n = M2;
        ke1Var.setImageDrawable(kr2Var);
        ke1Var.setScaleType(ImageView.ScaleType.CENTER);
        ke1Var.setContentDescription(qo6.M0(2131751277, null));
        ke1Var.setAlpha(0.0f);
        ke1Var.setVisibility(8);
        ke1Var.setOnClickListener(new t91(this, (byte) 5));
        addView(ke1Var, tzg.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        ip ipVar = new ip(context, false, true, true);
        this.w = ipVar;
        ipVar.setGravity(17);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTextColor(-1);
        ipVar.b(0.4f, 320L, d93Var);
        ipVar.setTypeface(an.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(an.M(2.0f));
        frameLayout3.addView(ipVar, tzg.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, tzg.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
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
        ne1 ne1Var;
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
        he1 he1Var = this.f;
        int height = he1Var.getHeight();
        int M = this.N0 ? an.M(44.0f) : this.s0 ? Math.max(an.M(44.0f), height) : Math.min(an.M(82.0f), height);
        if (!this.N0 && this.F0) {
            M += an.M(50.0f);
        }
        float f7 = M;
        int f8 = (int) this.y0.f(false, f7);
        if (f8 != this.z0) {
            r(f8);
            qhe qheVar = this.m0;
            if (qheVar != null) {
                qheVar.a(Integer.valueOf(f8));
            }
            this.z0 = M;
        }
        y();
        int M2 = an.M(7.0f);
        int M3 = an.M(8.0f);
        boolean z = this instanceof is8;
        RectF rectF4 = this.E0;
        RectF rectF5 = this.D0;
        if (z) {
            if (!this.N0) {
                float V1 = an.V1(an.O(-1.0f), an.O(1.0f), this.r0);
                o04 editText = he1Var.getEditText();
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
                o04 editText2 = he1Var.getEditText();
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
                c.q(r1g.i(this.a));
                c.r(an.M(5.0f));
                c.s(an.M(22.0f));
                this.l0 = c;
            }
            Rect rect = an.Q;
            rectF5.round(rect);
            rect.inset(-an.Y1(this.r0, an.M(1.0f), an.M(5.0f)), -an.M(5.0f));
            this.l0.setBounds(rect);
            this.l0.draw(canvas2);
            ne1Var = this;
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
                ne1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = Y1;
                paint2.setAlpha(an.Y1(ne1Var.r0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                ne1Var = this;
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
        go goVar = ne1Var.P0;
        float f11 = goVar.c;
        float e = goVar.e(ne1Var.N0);
        if (Math.abs(f11 - e) <= 0.001f) {
        }
        ne1Var.n();
        if (e > 0.0f) {
            canvas2.saveLayerAlpha(rectF, e38.d4, 31);
        }
        if (!ne1Var.F0 || (to0Var = ne1Var.W) == null || (to0Var2 = ne1Var.U) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (ne1Var.N0) {
                float max = rectF.bottom - (ne1Var.s0 ? Math.max(an.M(46.0f), he1Var.getHeight()) : Math.min(an.M(f), he1Var.getHeight()));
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
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, e38.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = ne1Var.I0;
            if (path == null) {
                ne1Var.I0 = new Path();
            } else {
                path.rewind();
            }
            float Y12 = an.Y1(ne1Var.r0, an.M(f3), 0);
            Path path2 = ne1Var.I0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, Y12, Y12, direction);
            canvas2.clipPath(ne1Var.I0);
            eod eodVar = ne1Var.G0;
            if (eodVar != null) {
                eodVar.p = (int) (rectF2.width() - an.M(40.0f));
                eodVar.c(rectF2.left + an.M(20.0f), f12 + an.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = ne1Var.K0;
            if (path3 == null) {
                ne1Var.K0 = new Path();
                float[] fArr = new float[8];
                ne1Var.L0 = fArr;
                float M4 = an.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = ne1Var.L0;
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
            ne1Var.K0.addRoundRect(rectF3, ne1Var.L0, direction);
            if (ne1Var.J0 == null) {
                Paint paint5 = new Paint();
                ne1Var.J0 = paint5;
                paint5.setColor(-1);
            }
            ne1Var.J0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(ne1Var.K0, ne1Var.J0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            eod eodVar2 = ne1Var.H0;
            if (eodVar2 != null) {
                eodVar2.p = (int) (rectF2.width() - an.M(40.0f));
                eodVar2.c(rectF2.left + an.M(20.0f), f12 + an.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (e > 0.0f) {
            int i4 = ne1Var.O0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - an.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + an.M(20.0f) : i4;
            float M7 = rectF2.bottom - an.M(20.0f);
            float max2 = Math.max(Math.max(w0h.a(rectF2.left, rectF2.top, M6, M7), w0h.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(w0h.a(rectF2.right, rectF2.top, M6, M7), w0h.a(rectF2.right, rectF2.bottom, M6, M7))) * e;
            if (ne1Var.Q0 == null) {
                Paint paint6 = new Paint(i2);
                ne1Var.Q0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                ne1Var.R0 = radialGradient;
                ne1Var.Q0.setShader(radialGradient);
                ne1Var.U0 = new Matrix();
                Paint paint7 = new Paint(1);
                ne1Var.S0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                ne1Var.T0 = radialGradient2;
                ne1Var.S0.setShader(radialGradient2);
            }
            ne1Var.U0.reset();
            ne1Var.U0.postTranslate(M6, M7);
            ne1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            ne1Var.R0.setLocalMatrix(ne1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, ne1Var.Q0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, e38.d4, 31);
            ne1Var.j(canvas2, rectF2);
            ne1Var.U0.reset();
            ne1Var.U0.postTranslate(M6, M7);
            ne1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            ne1Var.T0.setLocalMatrix(ne1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, ne1Var.S0);
            canvas2.restore();
            canvas2.restore();
            if (!(ne1Var instanceof cvb)) {
                ne1Var.k(canvas2, rectF2, e);
            }
        }
        canvas2.restore();
        if (ne1Var.k0 == null) {
            ne1Var.M0.rewind();
            ne1Var.M0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(ne1Var.M0);
            lxb lxbVar = ne1Var.c;
            lxbVar.m = f2;
            lxbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            lxbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                p71 p71Var = this.i0;
                if (action != 0 || this.s0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        p71Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof xe1) && ((xe1) this).R1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    he1 he1Var = this.f;
                    if (i >= childCount) {
                        this.P.b(false);
                        he1Var.getEditText().setForceCursorEnd(true);
                        he1Var.getEditText().requestFocus();
                        v04 v04Var = he1Var.a;
                        v04Var.requestFocus();
                        a14 a14Var = he1Var.T;
                        if (a14Var != null) {
                            ((t42) ((mgf) a14Var).b).v(v04Var);
                        } else {
                            an.J3(v04Var);
                        }
                        he1Var.getEditText().setScrollY(0);
                        p71Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && he1Var != childAt) {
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
        if (this instanceof is8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.r0) * Math.max(0, (r1.getHeight() - an.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), e38.d4, 31);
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
        return mfe.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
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
        he1 he1Var = this.f;
        if (he1Var != null && he1Var.getEditText() != null) {
            try {
                return he1Var.getEditText().getSelectionEnd() - he1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                mk4.g(e, true);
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
        he1 he1Var = this.f;
        he1Var.getEditText().invalidate();
        he1Var.getEmojiButton().invalidate();
        je1 je1Var = this.Q;
        if (je1Var != null) {
            je1Var.invalidate();
        }
        if (he1Var.getEmojiView() == null || !g()) {
            return;
        }
        he1Var.getEmojiView().invalidate();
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
            String M0 = qo6.M0(2131754447, null);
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
        he1 he1Var = this.f;
        boolean z = he1Var.y;
        ka6 ka6Var = this.P;
        if (z && he1Var.getEmojiView() != null) {
            if (ka6Var.c()) {
                he1Var.getEmojiView().y();
                return true;
            }
            w04 w04Var = he1Var.d;
            if (w04Var != null) {
                w04Var.y();
                he1Var.d.r(false);
            }
            return true;
        }
        if (he1Var.e) {
            he1Var.m(true);
            return true;
        }
        if ((!he1Var.w && !ka6Var.c()) || ka6Var.d) {
            return false;
        }
        he1Var.l();
        he1Var.m(true);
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
        je1 je1Var = this.Q;
        if (je1Var != null) {
            je1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(qhe qheVar) {
        this.m0 = qheVar;
    }

    public void setOnKeyboardOpen(qhe qheVar) {
        this.n0 = qheVar;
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
        this.G0 = new eod(charSequence2, 14.0f, an.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new eod(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof xe1;
    }

    public void x(int i) {
        b6b b6bVar = this.O;
        if (b6bVar != null) {
            b6bVar.K();
        }
        he1 he1Var = this.f;
        if (he1Var.e) {
            i = Math.max(0, he1Var.getEmojiPadding() + a());
        } else if (he1Var.Q) {
            i = Math.max(0, he1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (b6bVar == null ? 0 : b6bVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof is8)) {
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
                objectAnimator2.setInterpolator(d93.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        this.p0 = max > an.M(20.0f);
        fe1 fe1Var = this.q0;
        an.r(fe1Var);
        an.h3(fe1Var);
        if (max < an.M(20.0f)) {
            he1Var.getEditText().clearFocus();
            he1Var.m(true);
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

    public void setUiBlurBitmap(she sheVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
