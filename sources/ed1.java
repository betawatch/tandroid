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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ed1 extends FrameLayout {
    public float A0;
    public boolean B0;
    public final RectF C0;
    public final RectF D0;
    public final RectF E0;
    public boolean F0;
    public qfe G0;
    public final Paint H;
    public qfe H0;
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
    public final zua O;
    public int O0;
    public final n46 P;
    public final sn P0;
    public ad1 Q;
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
    public wie a;
    public xn0 a0;
    public final FrameLayout b;
    public int b0;
    public final xlb c;
    public boolean c0;
    public final xlb d;
    public boolean d0;
    public final Paint e;
    public int e0;
    public final zc1 f;
    public int f0;
    public final xc1 g0;
    public final Drawable h;
    public boolean h0;
    public final l61 i0;
    public ObjectAnimator j0;
    public kn0 k0;
    public in0 l0;
    public d8f m0;
    public final vo2 n;
    public d8f n0;
    public ObjectAnimator o0;
    public boolean p0;
    public final xc1 q0;
    public final bd1 r;
    public float r0;
    public final FrameLayout s;
    public boolean s0;
    public ValueAnimator t0;
    public Bitmap u0;
    public BitmapShader v0;
    public final vo w;
    public Matrix w0;
    public int x;
    public Paint x0;
    public long y;
    public final sn y0;
    public int z0;

    public ed1(Context context, FrameLayout frameLayout, zua zuaVar, FrameLayout frameLayout2, wie wieVar, tn0 tn0Var) {
        super(context);
        xlb xlbVar = new xlb();
        this.c = xlbVar;
        xlb xlbVar2 = new xlb();
        this.d = xlbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.H = paint2;
        byte b = 0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = linearGradient;
        this.J = new Matrix();
        this.L = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.M = paint3;
        this.R = -4;
        this.b0 = b6f.w0;
        this.g0 = new xc1(this, b);
        this.i0 = new l61(this, 1.0f, 3.0f);
        this.q0 = new xc1(this, (byte) 1);
        h63 h63Var = h63.h;
        this.y0 = new sn(this, 0L, 300L, h63Var);
        this.B0 = false;
        this.C0 = new RectF();
        this.D0 = new RectF();
        this.E0 = new RectF();
        this.M0 = new Path();
        this.P0 = new sn(500L, this, h63Var);
        this.a = wieVar;
        this.N = frameLayout;
        this.O = zuaVar;
        this.b = frameLayout2;
        this.S = tn0Var;
        this.V = new xn0(tn0Var, this, 0, !g());
        this.W = new xn0(tn0Var, this, 8, false);
        this.U = new xn0(tn0Var, this, 9, false);
        xlbVar.l = true;
        int i = aje.X5;
        float f = 0.0f;
        xlbVar.a = new yc1(wieVar, i, f, b);
        xlbVar.a();
        xlbVar.g.setColor(0);
        xlbVar.invalidateSelf();
        xlbVar2.l = true;
        xlbVar2.a = new yc1(wieVar, i, f, (byte) 1);
        xlbVar2.a();
        xlbVar2.g.setColor(0);
        xlbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.P = new n46(frameLayout, false, new mg2(this, (byte) 10));
        zc1 zc1Var = new zc1(this, context, zuaVar, getEditTextStyle(), new x73(), wieVar, tn0Var);
        this.f = zc1Var;
        zc1Var.d0 = true;
        zc1Var.getEditText().addTextChangedListener(new rj());
        zc1Var.setFocusable(true);
        zc1Var.setFocusableInTouchMode(true);
        zc1Var.getEditText().u0 = true;
        zc1Var.getEditText().w0 = new d(this, (byte) 22);
        zc1Var.getEditText().setSupportRtlHint(true);
        this.T = new xn0(tn0Var, zc1Var.getEditText(), g() ? 1 : 2, false);
        zc1Var.getEditText().setHintColor(-1);
        zc1Var.getEditText().s(ki6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        zc1Var.getEditText().setTranslationX(nm.M(-26.0f));
        boolean z = this instanceof zj8;
        if (z) {
            zc1Var.getEditText().setGravity(48);
        }
        zc1Var.getEmojiButton().setAlpha(0.0f);
        zc1Var.getEmojiButton().setTranslationY(nm.M(z ? 1.0f : -1.0f));
        zc1Var.setTranslationY(nm.M(z ? 1.0f : -1.0f));
        zc1Var.getEditText().addTextChangedListener(new rj((ViewGroup) this, (byte) 1));
        zc1Var.getEditText().setLinkTextColor(-1);
        addView(zc1Var, nqh.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        bd1 bd1Var = new bd1(context);
        this.r = bd1Var;
        cxh.b(bd1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        cke.x(this, mutate, aje.O5, null, PorterDuff.Mode.SRC_IN);
        vo2 vo2Var = new vo2(aje.I(nm.M(18.0f), aje.u0(aje.ig, wieVar)), mutate, 0, nm.M(1.0f));
        this.n = vo2Var;
        int M = nm.M(36.0f);
        int M2 = nm.M(36.0f);
        vo2Var.h = M;
        vo2Var.n = M2;
        bd1Var.setImageDrawable(vo2Var);
        bd1Var.setScaleType(ImageView.ScaleType.CENTER);
        bd1Var.setContentDescription(ki6.M0(2131751277, null));
        bd1Var.setAlpha(0.0f);
        bd1Var.setVisibility(8);
        bd1Var.setOnClickListener(new o81(this, (byte) 5));
        addView(bd1Var, nqh.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        vo voVar = new vo(context, false, true, true);
        this.w = voVar;
        voVar.setGravity(17);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTextColor(-1);
        voVar.b(0.4f, 320L, h63Var);
        voVar.setTypeface(nm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(nm.M(2.0f));
        frameLayout3.addView(voVar, nqh.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, nqh.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return nm.n;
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
        ed1 ed1Var;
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
        zc1 zc1Var = this.f;
        int height = zc1Var.getHeight();
        int M = this.N0 ? nm.M(44.0f) : this.s0 ? Math.max(nm.M(44.0f), height) : Math.min(nm.M(82.0f), height);
        if (!this.N0 && this.F0) {
            M += nm.M(50.0f);
        }
        float f7 = M;
        int f8 = (int) this.y0.f(false, f7);
        if (f8 != this.z0) {
            r(f8);
            d8f d8fVar = this.m0;
            if (d8fVar != null) {
                d8fVar.a(Integer.valueOf(f8));
            }
            this.z0 = M;
        }
        y();
        int M2 = nm.M(7.0f);
        int M3 = nm.M(8.0f);
        boolean z = this instanceof zj8;
        RectF rectF4 = this.E0;
        RectF rectF5 = this.D0;
        if (z) {
            if (!this.N0) {
                float V1 = nm.V1(nm.O(-1.0f), nm.O(1.0f), this.r0);
                nx3 editText = zc1Var.getEditText();
                this.A0 = V1;
                editText.setTranslationY(V1);
            }
            float f9 = M2;
            float f10 = M3;
            rectF5.set(f9, f10, getWidth() - M2, M3 + f8);
            rectF4.set(f9, f10, getWidth() - M2, nm.M(24.0f) + r4);
            f = 82.0f;
        } else {
            f = 82.0f;
            float V12 = (nm.V1(nm.O(1.0f), nm.O(-1.0f), this.r0) + f7) - f8;
            if (Math.abs(this.A0 - V12) >= 1.0f && !this.N0) {
                nx3 editText2 = zc1Var.getEditText();
                this.A0 = V12;
                editText2.setTranslationY(V12);
            }
            rectF5.set(M2, (getHeight() - M3) - f8, getWidth() - M2, getHeight() - M3);
            rectF4.set(0.0f, (getHeight() - f8) - nm.M(24.0f), getWidth(), getHeight());
        }
        canvas2.save();
        float a = this.i0.a(0.018f);
        canvas2.scale(a, a, rectF5.centerX(), rectF5.centerY());
        float Y1 = nm.Y1(this.r0 * 0.0f, nm.M(21.0f), 0);
        kn0 kn0Var = this.k0;
        if (kn0Var != null) {
            if (this.l0 == null) {
                in0 c = kn0Var.c(this, null, false);
                c.q(ksg.i(this.a));
                c.r(nm.M(5.0f));
                c.s(nm.M(22.0f));
                this.l0 = c;
            }
            Rect rect = nm.Q;
            rectF5.round(rect);
            rect.inset(-nm.Y1(this.r0, nm.M(1.0f), nm.M(5.0f)), -nm.M(5.0f));
            this.l0.setBounds(rect);
            this.l0.draw(canvas2);
            ed1Var = this;
            rectF = rectF5;
            f2 = Y1;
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
                h(xn0Var3, canvas, rectF5, Y1, false, 0.0f, 0.0f, true);
                ed1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = Y1;
                paint2.setAlpha(nm.Y1(ed1Var.r0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                ed1Var = this;
                rectF = rectF5;
                f2 = Y1;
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
        sn snVar = ed1Var.P0;
        float f11 = snVar.c;
        float e = snVar.e(ed1Var.N0);
        if (Math.abs(f11 - e) <= 0.001f) {
        }
        ed1Var.n();
        if (e > 0.0f) {
            canvas2.saveLayerAlpha(rectF, yv7.d4, 31);
        }
        if (!ed1Var.F0 || (xn0Var = ed1Var.W) == null || (xn0Var2 = ed1Var.U) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (ed1Var.N0) {
                float max = rectF.bottom - (ed1Var.s0 ? Math.max(nm.M(46.0f), zc1Var.getHeight()) : Math.min(nm.M(f), zc1Var.getHeight()));
                f5 = max - nm.M(f4);
                f6 = 1.0f - snVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f12 = f5;
            Paint c2 = xn0Var.c(f6);
            Paint c3 = xn0Var2.c(f6);
            RectF rectF6 = nm.P;
            rectF6.set(rectF.left + nm.M(10.0f), f12 + nm.M(10.0f), rectF.right - nm.M(10.0f), f12 + nm.M(52.0f));
            if (c2 != null) {
                canvas2.drawRoundRect(rectF6, nm.M(5.0f), nm.M(5.0f), c2);
            }
            if (c3 != null) {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, yv7.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = ed1Var.I0;
            if (path == null) {
                ed1Var.I0 = new Path();
            } else {
                path.rewind();
            }
            float Y12 = nm.Y1(ed1Var.r0, nm.M(f3), 0);
            Path path2 = ed1Var.I0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, Y12, Y12, direction);
            canvas2.clipPath(ed1Var.I0);
            qfe qfeVar = ed1Var.G0;
            if (qfeVar != null) {
                qfeVar.p = (int) (rectF2.width() - nm.M(40.0f));
                qfeVar.c(rectF2.left + nm.M(20.0f), f12 + nm.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = ed1Var.K0;
            if (path3 == null) {
                ed1Var.K0 = new Path();
                float[] fArr = new float[8];
                ed1Var.L0 = fArr;
                float M4 = nm.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = ed1Var.L0;
                fArr2[i3] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[4] = 0.0f;
                float M5 = nm.M(5.0f);
                fArr2[7] = M5;
                fArr2[6] = M5;
            } else {
                path3.rewind();
            }
            float f13 = rectF3.left;
            rectF3.set(f13, rectF3.top, nm.M(3.0f) + f13, rectF3.bottom);
            ed1Var.K0.addRoundRect(rectF3, ed1Var.L0, direction);
            if (ed1Var.J0 == null) {
                Paint paint5 = new Paint();
                ed1Var.J0 = paint5;
                paint5.setColor(-1);
            }
            ed1Var.J0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(ed1Var.K0, ed1Var.J0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            qfe qfeVar2 = ed1Var.H0;
            if (qfeVar2 != null) {
                qfeVar2.p = (int) (rectF2.width() - nm.M(40.0f));
                qfeVar2.c(rectF2.left + nm.M(20.0f), f12 + nm.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (e > 0.0f) {
            int i4 = ed1Var.O0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - nm.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + nm.M(20.0f) : i4;
            float M7 = rectF2.bottom - nm.M(20.0f);
            float max2 = Math.max(Math.max(srh.a(rectF2.left, rectF2.top, M6, M7), srh.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(srh.a(rectF2.right, rectF2.top, M6, M7), srh.a(rectF2.right, rectF2.bottom, M6, M7))) * e;
            if (ed1Var.Q0 == null) {
                Paint paint6 = new Paint(i2);
                ed1Var.Q0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                ed1Var.R0 = radialGradient;
                ed1Var.Q0.setShader(radialGradient);
                ed1Var.U0 = new Matrix();
                Paint paint7 = new Paint(1);
                ed1Var.S0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                ed1Var.T0 = radialGradient2;
                ed1Var.S0.setShader(radialGradient2);
            }
            ed1Var.U0.reset();
            ed1Var.U0.postTranslate(M6, M7);
            ed1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            ed1Var.R0.setLocalMatrix(ed1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, ed1Var.Q0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, yv7.d4, 31);
            ed1Var.j(canvas2, rectF2);
            ed1Var.U0.reset();
            ed1Var.U0.postTranslate(M6, M7);
            ed1Var.U0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            ed1Var.T0.setLocalMatrix(ed1Var.U0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, ed1Var.S0);
            canvas2.restore();
            canvas2.restore();
            if (!(ed1Var instanceof njb)) {
                ed1Var.k(canvas2, rectF2, e);
            }
        }
        canvas2.restore();
        if (ed1Var.k0 == null) {
            ed1Var.M0.rewind();
            ed1Var.M0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(ed1Var.M0);
            xlb xlbVar = ed1Var.c;
            xlbVar.m = f2;
            xlbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            xlbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.E0.contains(motionEvent.getX(), motionEvent.getY()) || this.s0) {
                int action = motionEvent.getAction();
                l61 l61Var = this.i0;
                if (action != 0 || this.s0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        l61Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof od1) && ((od1) this).R1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    zc1 zc1Var = this.f;
                    if (i >= childCount) {
                        this.P.b(false);
                        zc1Var.getEditText().setForceCursorEnd(true);
                        zc1Var.getEditText().requestFocus();
                        tx3 tx3Var = zc1Var.a;
                        tx3Var.requestFocus();
                        yx3 yx3Var = zc1Var.T;
                        if (yx3Var != null) {
                            ((v22) ((pp6) yx3Var).b).v(tx3Var);
                        } else {
                            nm.J3(tx3Var);
                        }
                        zc1Var.getEditText().setScrollY(0);
                        l61Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && zc1Var != childAt) {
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
        if (this instanceof zj8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.r0) * Math.max(0, (r1.getHeight() - nm.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yv7.d4, 31);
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
        canvas.drawRect(f, f2, rectF.right, nm.M(10.0f) + f2, paint);
        matrix.reset();
        matrix.postRotate(180.0f);
        matrix.postTranslate(0.0f, rectF.bottom);
        linearGradient.setLocalMatrix(matrix);
        canvas.drawRect(rectF.left, rectF.bottom - nm.M(10.0f), rectF.right, rectF.bottom, paint);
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
        return b6f.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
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
        return Math.min(nm.M(82.0f), this.f.getHeight());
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
        zc1 zc1Var = this.f;
        if (zc1Var != null && zc1Var.getEditText() != null) {
            try {
                return zc1Var.getEditText().getSelectionEnd() - zc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                tg4.g(e, true);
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
        zc1 zc1Var = this.f;
        zc1Var.getEditText().invalidate();
        zc1Var.getEmojiButton().invalidate();
        ad1 ad1Var = this.Q;
        if (ad1Var != null) {
            ad1Var.invalidate();
        }
        if (zc1Var.getEmojiView() == null || !g()) {
            return;
        }
        zc1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(nm.M(16.0f));
            String M0 = ki6.M0(2131754447, null);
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
        zc1 zc1Var = this.f;
        boolean z = zc1Var.y;
        n46 n46Var = this.P;
        if (z && zc1Var.getEmojiView() != null) {
            if (n46Var.c()) {
                zc1Var.getEmojiView().y();
                return true;
            }
            ux3 ux3Var = zc1Var.d;
            if (ux3Var != null) {
                ux3Var.y();
                zc1Var.d.r(false);
            }
            return true;
        }
        if (zc1Var.e) {
            zc1Var.m(true);
            return true;
        }
        if ((!zc1Var.w && !n46Var.c()) || n46Var.d) {
            return false;
        }
        zc1Var.l();
        zc1Var.m(true);
        return true;
    }

    public void setAccount(int i) {
        this.b0 = i;
    }

    public void setBlurredBackgroundDrawableForMentions(kn0 kn0Var) {
        this.k0 = kn0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        ad1 ad1Var = this.Q;
        if (ad1Var != null) {
            ad1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(d8f d8fVar) {
        this.m0 = d8fVar;
    }

    public void setOnKeyboardOpen(d8f d8fVar) {
        this.n0 = d8fVar;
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
        this.G0 = new qfe(charSequence2, 14.0f, nm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.H0 = new qfe(charSequence, 14.0f, null);
    }

    public void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        this.Q.getAdapter().q0 = this instanceof od1;
    }

    public void x(int i) {
        zua zuaVar = this.O;
        if (zuaVar != null) {
            zuaVar.K();
        }
        zc1 zc1Var = this.f;
        if (zc1Var.e) {
            i = Math.max(0, zc1Var.getEmojiPadding() + a());
        } else if (zc1Var.Q) {
            i = Math.max(0, zc1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (zuaVar == null ? 0 : zuaVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof zj8)) {
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.o0.cancel();
                this.o0 = null;
            }
            this.o0 = ObjectAnimator.ofFloat(view, (Property<View, Float>) FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = nm.M(20.0f);
            ObjectAnimator objectAnimator2 = this.o0;
            if (max > M) {
                objectAnimator2.setInterpolator(ib.w);
                this.o0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(h63.h);
                this.o0.setDuration(640L);
            }
            this.o0.start();
        }
        this.p0 = max > nm.M(20.0f);
        xc1 xc1Var = this.q0;
        nm.r(xc1Var);
        nm.h3(xc1Var);
        if (max < nm.M(20.0f)) {
            zc1Var.getEditText().clearFocus();
            zc1Var.m(true);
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

    public void setUiBlurBitmap(f8f f8fVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
