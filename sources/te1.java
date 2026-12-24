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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class te1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public z4c G0;
    public final Paint H;
    public z4c H0;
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
    public final i6b O;
    public int O0;
    public final sa6 P;
    public final io P0;
    public pe1 Q;
    public Paint Q0;
    public int R;
    public RadialGradient R0;
    public final to0 S;
    public Paint S0;
    public final xo0 T;
    public RadialGradient T0;
    public final xo0 U;
    public Matrix U0;
    public final xo0 V;
    public final xo0 W;
    public h8c a;
    public xo0 a0;
    public final FrameLayout b;
    public int b0;
    public final sxb c;
    public boolean c0;
    public final sxb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final ne1 f;
    public int f0;
    public final le1 g0;
    public final Drawable h;
    public boolean h0;
    public final v71 i0;
    public ObjectAnimator j0;
    public ko0 k0;
    public io0 l0;
    public kyc m0;
    public final sr2 n;
    public kyc n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final le1 q0;
    public final qe1 r;
    public float r0;
    public final FrameLayout s;
    public boolean s0;
    public ValueAnimator t0;
    public Bitmap u0;
    public BitmapShader v0;
    public final kp w;
    public Matrix w0;
    public int x;
    public Paint x0;
    public long y;
    public final io y0;
    public int z0;

    public te1(Context context, FrameLayout frameLayout, i6b i6bVar, FrameLayout frameLayout2, h8c h8cVar, to0 to0Var) {
        super(context);
        sxb sxbVar = new sxb();
        this.c = sxbVar;
        sxb sxbVar2 = new sxb();
        this.d = sxbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        byte b = 0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        this.L = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.M = paint3;
        this.R = -4;
        this.b0 = hwc.w0;
        this.g0 = new le1(this, b);
        this.i0 = new v71(this, 1.0f, 3.0f);
        this.q0 = new le1(this, (byte) 1);
        m93 m93Var = m93.h;
        this.y0 = new io(this, 0L, 300L, m93Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new io(500L, this, m93Var);
        this.a = h8cVar;
        this.N = frameLayout;
        this.O = i6bVar;
        this.b = frameLayout2;
        this.S = to0Var;
        this.V = new xo0(to0Var, this, 0, !g());
        this.W = new xo0(to0Var, this, 8, false);
        this.U = new xo0(to0Var, this, 9, false);
        sxbVar.l = true;
        int i = l8c.X5;
        float f = 0.0f;
        sxbVar.a = new me1(h8cVar, i, f, b);
        sxbVar.a();
        sxbVar.g.setColor(0);
        sxbVar.invalidateSelf();
        sxbVar2.l = true;
        sxbVar2.a = new me1(h8cVar, i, f, (byte) 1);
        sxbVar2.a();
        sxbVar2.g.setColor(0);
        sxbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.P = new sa6(frameLayout, false, new hj2(this, (byte) 10));
        ne1 ne1Var = new ne1(this, context, i6bVar, getEditTextStyle(), new cb3(), h8cVar, to0Var);
        this.f = ne1Var;
        ne1Var.d0 = true;
        ne1Var.getEditText().addTextChangedListener(new bk());
        ne1Var.setFocusable(true);
        ne1Var.setFocusableInTouchMode(true);
        ne1Var.getEditText().u0 = true;
        ne1Var.getEditText().w0 = new c(this, (byte) 22);
        ne1Var.getEditText().setSupportRtlHint(true);
        this.T = new xo0(to0Var, ne1Var.getEditText(), g() ? 1 : 2, false);
        ne1Var.getEditText().setHintColor(-1);
        ne1Var.getEditText().s(xo6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        ne1Var.getEditText().setTranslationX(cn.M(-26.0f));
        boolean z = this instanceof ns8;
        if (z) {
            ne1Var.getEditText().setGravity(48);
        }
        ne1Var.getEmojiButton().setAlpha(0.0f);
        ne1Var.getEmojiButton().setTranslationY(cn.M(z ? 1.0f : -1.0f));
        ne1Var.setTranslationY(cn.M(z ? 1.0f : -1.0f));
        ne1Var.getEditText().addTextChangedListener(new oe1(this));
        ne1Var.getEditText().setLinkTextColor(-1);
        addView(ne1Var, mgf.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        qe1 qe1Var = new qe1(context);
        this.r = qe1Var;
        anf.b(qe1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        n9c.x(this, mutate, l8c.O5, null, PorterDuff.Mode.SRC_IN);
        sr2 sr2Var = new sr2(l8c.I(cn.M(18.0f), l8c.u0(l8c.ig, h8cVar)), mutate, 0, cn.M(1.0f));
        this.n = sr2Var;
        int M = cn.M(36.0f);
        int M2 = cn.M(36.0f);
        sr2Var.h = M;
        sr2Var.n = M2;
        qe1Var.setImageDrawable(sr2Var);
        qe1Var.setScaleType(ImageView.ScaleType.CENTER);
        qe1Var.setContentDescription(xo6.M0(2131751277, null));
        qe1Var.setAlpha(0.0f);
        qe1Var.setVisibility(8);
        qe1Var.setOnClickListener(new z91(this, (byte) 5));
        addView(qe1Var, mgf.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        kp kpVar = new kp(context, false, true, true);
        this.w = kpVar;
        kpVar.setGravity(17);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTextColor(-1);
        kpVar.b(0.4f, 320L, m93Var);
        kpVar.setTypeface(cn.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(cn.M(2.0f));
        frameLayout3.addView(kpVar, mgf.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, mgf.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return cn.n;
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
        te1 te1Var;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        RectF rectF2;
        xo0 xo0Var;
        xo0 xo0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.B0) {
            return;
        }
        ne1 ne1Var = this.f;
        int height = ne1Var.getHeight();
        int M = this.N0 ? cn.M(44.0f) : this.s0 ? Math.max(cn.M(44.0f), height) : Math.min(cn.M(82.0f), height);
        if (!this.N0 && this.F0) {
            M += cn.M(50.0f);
        }
        float f7 = M;
        int f8 = (int) this.y0.f(false, f7);
        if (f8 != this.z0) {
            r(f8);
            kyc kycVar = this.m0;
            if (kycVar != null) {
                kycVar.a(Integer.valueOf(f8));
            }
            this.z0 = M;
        }
        y();
        int M2 = cn.M(7.0f);
        int M3 = cn.M(8.0f);
        boolean z = this instanceof ns8;
        RectF rectF4 = this.E0;
        RectF rectF5 = this.D0;
        if (z) {
            if (!this.N0) {
                float V1 = cn.V1(cn.O(-1.0f), cn.O(1.0f), this.r0);
                t04 editText = ne1Var.getEditText();
                this.A0 = V1;
                editText.setTranslationY(V1);
            }
            float f9 = M2;
            float f10 = M3;
            rectF5.set(f9, f10, getWidth() - M2, M3 + f8);
            rectF4.set(f9, f10, getWidth() - M2, cn.M(24.0f) + r4);
            f = 82.0f;
        } else {
            f = 82.0f;
            float V12 = (cn.V1(cn.O(1.0f), cn.O(-1.0f), this.r0) + f7) - f8;
            if (Math.abs(this.A0 - V12) >= 1.0f && !this.N0) {
                t04 editText2 = ne1Var.getEditText();
                this.A0 = V12;
                editText2.setTranslationY(V12);
            }
            rectF5.set(M2, (getHeight() - M3) - f8, getWidth() - M2, getHeight() - M3);
            rectF4.set(0.0f, (getHeight() - f8) - cn.M(24.0f), getWidth(), getHeight());
        }
        canvas2.save();
        float a = this.i0.a(0.018f);
        canvas2.scale(a, a, rectF5.centerX(), rectF5.centerY());
        float Y1 = cn.Y1(this.r0 * 0.0f, cn.M(21.0f), 0);
        ko0 ko0Var = this.k0;
        if (ko0Var != null) {
            if (this.l0 == null) {
                io0 c = ko0Var.c(this, null, false);
                c.q(fie.i(this.a));
                c.r(cn.M(5.0f));
                c.s(cn.M(22.0f));
                this.l0 = c;
            }
            Rect rect = cn.Q;
            rectF5.round(rect);
            rect.inset(-cn.Y1(this.r0, cn.M(1.0f), cn.M(5.0f)), -cn.M(5.0f));
            this.l0.setBounds(rect);
            this.l0.draw(canvas2);
            te1Var = this;
            rectF = rectF5;
            f2 = Y1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            xo0 xo0Var3 = this.V;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(xo0Var3, canvas, rectF5, Y1, false, 0.0f, 0.0f, true);
                te1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = Y1;
                paint2.setAlpha(cn.Y1(te1Var.r0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                te1Var = this;
                rectF = rectF5;
                f2 = Y1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = xo0Var3.d();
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
        io ioVar = te1Var.P0;
        float f11 = ioVar.c;
        float e = ioVar.e(te1Var.N0);
        if (Math.abs(f11 - e) <= 0.001f) {
        }
        te1Var.n();
        if (e > 0.0f) {
            canvas2.saveLayerAlpha(rectF, j38.d4, 31);
        }
        if (!te1Var.F0 || (xo0Var = te1Var.W) == null || (xo0Var2 = te1Var.U) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (te1Var.N0) {
                float max = rectF.bottom - (te1Var.s0 ? Math.max(cn.M(46.0f), ne1Var.getHeight()) : Math.min(cn.M(f), ne1Var.getHeight()));
                f5 = max - cn.M(f4);
                f6 = 1.0f - ioVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f12 = f5;
            Paint c2 = xo0Var.c(f6);
            Paint c3 = xo0Var2.c(f6);
            RectF rectF6 = cn.P;
            rectF6.set(rectF.left + cn.M(10.0f), f12 + cn.M(10.0f), rectF.right - cn.M(10.0f), f12 + cn.M(52.0f));
            if (c2 != null) {
                canvas2.drawRoundRect(rectF6, cn.M(5.0f), cn.M(5.0f), c2);
            }
            if (c3 != null) {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, j38.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = te1Var.I0;
            if (path == null) {
                te1Var.I0 = new Path();
            } else {
                path.rewind();
            }
            float Y12 = cn.Y1(te1Var.r0, cn.M(f3), 0);
            Path path2 = te1Var.I0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, Y12, Y12, direction);
            canvas2.clipPath(te1Var.I0);
            z4c z4cVar = te1Var.G0;
            if (z4cVar != null) {
                z4cVar.p = (int) (rectF2.width() - cn.M(40.0f));
                z4cVar.c(rectF2.left + cn.M(20.0f), f12 + cn.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = te1Var.K0;
            if (path3 == null) {
                te1Var.K0 = new Path();
                float[] fArr = new float[8];
                te1Var.L0 = fArr;
                float M4 = cn.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = te1Var.L0;
                fArr2[i3] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[4] = 0.0f;
                float M5 = cn.M(5.0f);
                fArr2[7] = M5;
                fArr2[6] = M5;
            } else {
                path3.rewind();
            }
            float f13 = rectF3.left;
            rectF3.set(f13, rectF3.top, cn.M(3.0f) + f13, rectF3.bottom);
            te1Var.K0.addRoundRect(rectF3, te1Var.L0, direction);
            if (te1Var.J0 == null) {
                Paint paint5 = new Paint();
                te1Var.J0 = paint5;
                paint5.setColor(-1);
            }
            te1Var.J0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(te1Var.K0, te1Var.J0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            z4c z4cVar2 = te1Var.H0;
            if (z4cVar2 != null) {
                z4cVar2.p = (int) (rectF2.width() - cn.M(40.0f));
                z4cVar2.c(rectF2.left + cn.M(20.0f), f12 + cn.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (e > 0.0f) {
            int i4 = te1Var.O0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - cn.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + cn.M(20.0f) : i4;
            float M7 = rectF2.bottom - cn.M(20.0f);
            float max2 = Math.max(Math.max(phf.a(rectF2.left, rectF2.top, M6, M7), phf.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(phf.a(rectF2.right, rectF2.top, M6, M7), phf.a(rectF2.right, rectF2.bottom, M6, M7))) * e;
            if (te1Var.Q0 == null) {
                Paint paint6 = new Paint(i2);
                te1Var.Q0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                te1Var.R0 = radialGradient;
                te1Var.Q0.setShader(radialGradient);
                te1Var.U0 = new Matrix();
                Paint paint7 = new Paint(1);
                te1Var.S0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                te1Var.T0 = radialGradient2;
                te1Var.S0.setShader(radialGradient2);
            }
            te1Var.U0.reset();
            te1Var.U0.postTranslate(M6, M7);
            te1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            te1Var.R0.setLocalMatrix(te1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, te1Var.Q0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, j38.d4, 31);
            te1Var.j(canvas2, rectF2);
            te1Var.U0.reset();
            te1Var.U0.postTranslate(M6, M7);
            te1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            te1Var.T0.setLocalMatrix(te1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, te1Var.S0);
            canvas2.restore();
            canvas2.restore();
            if (!(te1Var instanceof jvb)) {
                te1Var.k(canvas2, rectF2, e);
            }
        }
        canvas2.restore();
        if (te1Var.k0 == null) {
            te1Var.M0.rewind();
            te1Var.M0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(te1Var.M0);
            sxb sxbVar = te1Var.c;
            sxbVar.m = f2;
            sxbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            sxbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                v71 v71Var = this.i0;
                if (action != 0 || this.s0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        v71Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof df1) && ((df1) this).R1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    ne1 ne1Var = this.f;
                    if (i >= childCount) {
                        this.P.b(false);
                        ne1Var.getEditText().setForceCursorEnd(true);
                        ne1Var.getEditText().requestFocus();
                        a14 a14Var = ne1Var.a;
                        a14Var.requestFocus();
                        f14 f14Var = ne1Var.T;
                        if (f14Var != null) {
                            ((a52) ((fxd) f14Var).b).v(a14Var);
                        } else {
                            cn.I3(a14Var);
                        }
                        ne1Var.getEditText().setScrollY(0);
                        v71Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && ne1Var != childAt) {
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
        if (this instanceof ns8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.r0) * Math.max(0, (r1.getHeight() - cn.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), j38.d4, 31);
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
        canvas.drawRect(f, f2, rectF.right, cn.M(10.0f) + f2, paint);
        matrix.reset();
        matrix.postRotate(180.0f);
        matrix.postTranslate(0.0f, rectF.bottom);
        linearGradient.setLocalMatrix(matrix);
        canvas.drawRect(rectF.left, rectF.bottom - cn.M(10.0f), rectF.right, rectF.bottom, paint);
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
        return hwc.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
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
        return Math.min(cn.M(82.0f), this.f.getHeight());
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
        ne1 ne1Var = this.f;
        if (ne1Var != null && ne1Var.getEditText() != null) {
            try {
                return ne1Var.getEditText().getSelectionEnd() - ne1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(xo0 xo0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        ne1 ne1Var = this.f;
        ne1Var.getEditText().invalidate();
        ne1Var.getEmojiButton().invalidate();
        pe1 pe1Var = this.Q;
        if (pe1Var != null) {
            pe1Var.invalidate();
        }
        if (ne1Var.getEmojiView() == null || !g()) {
            return;
        }
        ne1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(cn.M(16.0f));
            String M0 = xo6.M0(2131754447, null);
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
        ne1 ne1Var = this.f;
        boolean z = ne1Var.y;
        sa6 sa6Var = this.P;
        if (z && ne1Var.getEmojiView() != null) {
            if (sa6Var.c()) {
                ne1Var.getEmojiView().z();
                return true;
            }
            b14 b14Var = ne1Var.d;
            if (b14Var != null) {
                b14Var.z();
                ne1Var.d.r(false);
            }
            return true;
        }
        if (ne1Var.e) {
            ne1Var.m(true);
            return true;
        }
        if ((!ne1Var.w && !sa6Var.c()) || sa6Var.d) {
            return false;
        }
        ne1Var.l();
        ne1Var.m(true);
        return true;
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(ko0 ko0Var) {
        this.k0 = ko0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        pe1 pe1Var = this.Q;
        if (pe1Var != null) {
            pe1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(kyc kycVar) {
        this.m0 = kycVar;
    }

    public void setOnKeyboardOpen(kyc kycVar) {
        this.n0 = kycVar;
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
        this.G0 = new z4c(charSequence2, 14.0f, cn.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new z4c(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof df1;
    }

    public void x(int i) {
        i6b i6bVar = this.O;
        if (i6bVar != null) {
            i6bVar.K();
        }
        ne1 ne1Var = this.f;
        if (ne1Var.e) {
            i = Math.max(0, ne1Var.getEmojiPadding() + a());
        } else if (ne1Var.Q) {
            i = Math.max(0, ne1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (i6bVar == null ? 0 : i6bVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof ns8)) {
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.o0.cancel();
                this.o0 = null;
            }
            this.o0 = ObjectAnimator.ofFloat(view, (Property<View, Float>) FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = cn.M(20.0f);
            ObjectAnimator objectAnimator2 = this.o0;
            if (max > M) {
                objectAnimator2.setInterpolator(kb.w);
                this.o0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(m93.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        this.p0 = max > cn.M(20.0f);
        le1 le1Var = this.q0;
        cn.r(le1Var);
        cn.g3(le1Var);
        if (max < cn.M(20.0f)) {
            ne1Var.getEditText().clearFocus();
            ne1Var.m(true);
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

    public void setUiBlurBitmap(myc mycVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
