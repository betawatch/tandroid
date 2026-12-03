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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class qc1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public nqb D0;
    public final Paint E;
    public nqb E0;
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
    public final psa L;
    public int L0;
    public final o16 M;
    public final um M0;
    public mc1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final rm0 P;
    public Paint P0;
    public final vm0 Q;
    public RadialGradient Q0;
    public final vm0 R;
    public Matrix R0;
    public final vm0 S;
    public final vm0 T;
    public vm0 U;
    public int V;
    public boolean W;
    public stb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final pjb c;
    public int c0;
    public final pjb d;
    public final ic1 d0;
    public final Paint e;
    public boolean e0;
    public final kc1 f;
    public final u51 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public jm0 h0;
    public hm0 i0;
    public qic j0;
    public qic k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final qo2 n;
    public final ic1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final nc1 r;
    public Bitmap r0;
    public final FrameLayout s;
    public BitmapShader s0;
    public Matrix t0;
    public Paint u0;
    public final um v0;
    public final vn w;
    public int w0;
    public int x;
    public float x0;
    public long y;
    public boolean y0;
    public final RectF z0;

    public qc1(Context context, FrameLayout frameLayout, psa psaVar, FrameLayout frameLayout2, stb stbVar, rm0 rm0Var) {
        super(context);
        pjb pjbVar = new pjb();
        this.c = pjbVar;
        pjb pjbVar2 = new pjb();
        this.d = pjbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.E = paint2;
        byte b = 0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        this.I = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.J = paint3;
        this.O = -4;
        this.V = ygc.t0;
        this.d0 = new ic1(this, b);
        this.f0 = new u51(this, 1.0f, 3.0f);
        this.n0 = new ic1(this, (byte) 1);
        k63 k63Var = k63.h;
        this.v0 = new um(this, 0L, 300L, k63Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new um(500L, this, k63Var);
        this.a = stbVar;
        this.K = frameLayout;
        this.L = psaVar;
        this.b = frameLayout2;
        this.P = rm0Var;
        this.S = new vm0(rm0Var, this, 0, !g());
        this.T = new vm0(rm0Var, this, 8, false);
        this.R = new vm0(rm0Var, this, 9, false);
        pjbVar.l = true;
        int i = wtb.d6;
        float f = 0.0f;
        pjbVar.a = new jc1(stbVar, i, f, b);
        pjbVar.a();
        pjbVar.g.setColor(0);
        pjbVar.invalidateSelf();
        pjbVar2.l = true;
        pjbVar2.a = new jc1(stbVar, i, f, (byte) 1);
        pjbVar2.a();
        pjbVar2.g.setColor(0);
        pjbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.M = new o16(frameLayout, false, new kg2(this, (byte) 11));
        kc1 kc1Var = new kc1(this, context, psaVar, getEditTextStyle(), new x73(), stbVar, rm0Var);
        this.f = kc1Var;
        kc1Var.a0 = true;
        kc1Var.getEditText().addTextChangedListener(new oi());
        kc1Var.setFocusable(true);
        kc1Var.setFocusableInTouchMode(true);
        kc1Var.getEditText().r0 = true;
        kc1Var.getEditText().t0 = new c(this, (byte) 22);
        kc1Var.getEditText().setSupportRtlHint(true);
        this.Q = new vm0(rm0Var, kc1Var.getEditText(), g() ? 1 : 2, false);
        kc1Var.getEditText().setHintColor(-1);
        kc1Var.getEditText().s(qf6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        kc1Var.getEditText().setTranslationX(pl.M(-26.0f));
        boolean z = this instanceof sg8;
        if (z) {
            kc1Var.getEditText().setGravity(48);
        }
        kc1Var.getEmojiButton().setAlpha(0.0f);
        kc1Var.getEmojiButton().setTranslationY(pl.M(z ? 1.0f : -1.0f));
        kc1Var.setTranslationY(pl.M(z ? 1.0f : -1.0f));
        kc1Var.getEditText().addTextChangedListener(new lc1(this));
        kc1Var.getEditText().setLinkTextColor(-1);
        addView(kc1Var, sye.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        nc1 nc1Var = new nc1(context);
        this.r = nc1Var;
        d5f.b(nc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        uub.x(this, mutate, wtb.U5, null, PorterDuff.Mode.SRC_IN);
        qo2 qo2Var = new qo2(wtb.K(pl.M(18.0f), wtb.v0(wtb.qg, stbVar)), mutate, 0, pl.M(1.0f));
        this.n = qo2Var;
        int M = pl.M(36.0f);
        int M2 = pl.M(36.0f);
        qo2Var.h = M;
        qo2Var.n = M2;
        nc1Var.setImageDrawable(qo2Var);
        nc1Var.setScaleType(ImageView.ScaleType.CENTER);
        nc1Var.setContentDescription(qf6.M0(2131751311, null));
        nc1Var.setAlpha(0.0f);
        nc1Var.setVisibility(8);
        nc1Var.setOnClickListener(new s91(this, (byte) 3));
        addView(nc1Var, sye.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        vn vnVar = new vn(context, false, true, true);
        this.w = vnVar;
        vnVar.setGravity(17);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTextColor(-1);
        vnVar.b(0.4f, 320L, k63Var);
        vnVar.setTypeface(pl.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(pl.M(2.0f));
        frameLayout3.addView(vnVar, sye.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, sye.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return pl.n;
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
        vm0 vm0Var;
        vm0 vm0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.y0) {
            return;
        }
        kc1 kc1Var = this.f;
        int height = kc1Var.getHeight();
        int M = this.K0 ? pl.M(44.0f) : this.p0 ? Math.max(pl.M(44.0f), height) : Math.min(pl.M(82.0f), height);
        if (!this.K0 && this.C0) {
            M += pl.M(50.0f);
        }
        float f7 = M;
        int e = (int) this.v0.e(false, f7);
        if (e != this.w0) {
            r(e);
            qic qicVar = this.j0;
            if (qicVar != null) {
                qicVar.a(Integer.valueOf(e));
            }
            this.w0 = M;
        }
        y();
        int M2 = pl.M(7.0f);
        int M3 = pl.M(8.0f);
        boolean z = this instanceof sg8;
        RectF rectF4 = this.B0;
        RectF rectF5 = this.A0;
        if (z) {
            if (!this.K0) {
                float T1 = pl.T1(pl.O(-1.0f), pl.O(1.0f), this.o0);
                aw3 editText = kc1Var.getEditText();
                this.x0 = T1;
                editText.setTranslationY(T1);
            }
            float f8 = M2;
            float f9 = M3;
            rectF5.set(f8, f9, getWidth() - M2, M3 + e);
            rectF4.set(f8, f9, getWidth() - M2, pl.M(24.0f) + r4);
            f = 82.0f;
        } else {
            f = 82.0f;
            float T12 = (pl.T1(pl.O(1.0f), pl.O(-1.0f), this.o0) + f7) - e;
            if (Math.abs(this.x0 - T12) >= 1.0f && !this.K0) {
                aw3 editText2 = kc1Var.getEditText();
                this.x0 = T12;
                editText2.setTranslationY(T12);
            }
            rectF5.set(M2, (getHeight() - M3) - e, getWidth() - M2, getHeight() - M3);
            rectF4.set(0.0f, (getHeight() - e) - pl.M(24.0f), getWidth(), getHeight());
        }
        canvas2.save();
        float a = this.f0.a(0.018f);
        canvas2.scale(a, a, rectF5.centerX(), rectF5.centerY());
        float W1 = pl.W1(this.o0 * 0.0f, pl.M(21.0f), 0);
        jm0 jm0Var = this.h0;
        if (jm0Var != null) {
            if (this.i0 == null) {
                hm0 c = jm0Var.c(this, null, false);
                c.q(h0e.i(this.a));
                c.r(pl.M(5.0f));
                c.s(pl.M(22.0f));
                this.i0 = c;
            }
            Rect rect = pl.Q;
            rectF5.round(rect);
            rect.inset(-pl.W1(this.o0, pl.M(1.0f), pl.M(5.0f)), -pl.M(5.0f));
            this.i0.setBounds(rect);
            this.i0.draw(canvas2);
            qc1Var = this;
            rectF = rectF5;
            f2 = W1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            vm0 vm0Var3 = this.S;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(vm0Var3, canvas, rectF5, W1, false, 0.0f, 0.0f, true);
                qc1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = W1;
                paint2.setAlpha(pl.W1(qc1Var.o0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                qc1Var = this;
                rectF = rectF5;
                f2 = W1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = vm0Var3.d();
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
        um umVar = qc1Var.M0;
        float f10 = umVar.c;
        float d2 = umVar.d(qc1Var.K0);
        if (Math.abs(f10 - d2) <= 0.001f) {
        }
        qc1Var.n();
        if (d2 > 0.0f) {
            canvas2.saveLayerAlpha(rectF, es7.d4, 31);
        }
        if (!qc1Var.C0 || (vm0Var = qc1Var.T) == null || (vm0Var2 = qc1Var.R) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (qc1Var.K0) {
                float max = rectF.bottom - (qc1Var.p0 ? Math.max(pl.M(46.0f), kc1Var.getHeight()) : Math.min(pl.M(f), kc1Var.getHeight()));
                f5 = max - pl.M(f4);
                f6 = 1.0f - umVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f11 = f5;
            Paint c2 = vm0Var.c(f6);
            Paint c3 = vm0Var2.c(f6);
            RectF rectF6 = pl.P;
            rectF6.set(rectF.left + pl.M(10.0f), f11 + pl.M(10.0f), rectF.right - pl.M(10.0f), f11 + pl.M(52.0f));
            if (c2 != null) {
                canvas2.drawRoundRect(rectF6, pl.M(5.0f), pl.M(5.0f), c2);
            }
            if (c3 != null) {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, es7.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = qc1Var.F0;
            if (path == null) {
                qc1Var.F0 = new Path();
            } else {
                path.rewind();
            }
            float W12 = pl.W1(qc1Var.o0, pl.M(f3), 0);
            Path path2 = qc1Var.F0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, W12, W12, direction);
            canvas2.clipPath(qc1Var.F0);
            nqb nqbVar = qc1Var.D0;
            if (nqbVar != null) {
                nqbVar.p = (int) (rectF2.width() - pl.M(40.0f));
                nqbVar.c(rectF2.left + pl.M(20.0f), f11 + pl.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = qc1Var.H0;
            if (path3 == null) {
                qc1Var.H0 = new Path();
                float[] fArr = new float[8];
                qc1Var.I0 = fArr;
                float M4 = pl.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = qc1Var.I0;
                fArr2[i3] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[4] = 0.0f;
                float M5 = pl.M(5.0f);
                fArr2[7] = M5;
                fArr2[6] = M5;
            } else {
                path3.rewind();
            }
            float f12 = rectF3.left;
            rectF3.set(f12, rectF3.top, pl.M(3.0f) + f12, rectF3.bottom);
            qc1Var.H0.addRoundRect(rectF3, qc1Var.I0, direction);
            if (qc1Var.G0 == null) {
                Paint paint5 = new Paint();
                qc1Var.G0 = paint5;
                paint5.setColor(-1);
            }
            qc1Var.G0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(qc1Var.H0, qc1Var.G0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            nqb nqbVar2 = qc1Var.E0;
            if (nqbVar2 != null) {
                nqbVar2.p = (int) (rectF2.width() - pl.M(40.0f));
                nqbVar2.c(rectF2.left + pl.M(20.0f), f11 + pl.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (d2 > 0.0f) {
            int i4 = qc1Var.L0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - pl.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + pl.M(20.0f) : i4;
            float M7 = rectF2.bottom - pl.M(20.0f);
            float max2 = Math.max(Math.max(xze.a(rectF2.left, rectF2.top, M6, M7), xze.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(xze.a(rectF2.right, rectF2.top, M6, M7), xze.a(rectF2.right, rectF2.bottom, M6, M7))) * d2;
            if (qc1Var.N0 == null) {
                Paint paint6 = new Paint(i2);
                qc1Var.N0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                qc1Var.O0 = radialGradient;
                qc1Var.N0.setShader(radialGradient);
                qc1Var.R0 = new Matrix();
                Paint paint7 = new Paint(1);
                qc1Var.P0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                qc1Var.Q0 = radialGradient2;
                qc1Var.P0.setShader(radialGradient2);
            }
            qc1Var.R0.reset();
            qc1Var.R0.postTranslate(M6, M7);
            qc1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            qc1Var.O0.setLocalMatrix(qc1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, qc1Var.N0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, es7.d4, 31);
            qc1Var.j(canvas2, rectF2);
            qc1Var.R0.reset();
            qc1Var.R0.postTranslate(M6, M7);
            qc1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            qc1Var.Q0.setLocalMatrix(qc1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, qc1Var.P0);
            canvas2.restore();
            canvas2.restore();
            if (!(qc1Var instanceof ehb)) {
                qc1Var.k(canvas2, rectF2, d2);
            }
        }
        canvas2.restore();
        if (qc1Var.h0 == null) {
            qc1Var.J0.rewind();
            qc1Var.J0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(qc1Var.J0);
            pjb pjbVar = qc1Var.c;
            pjbVar.m = f2;
            pjbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            pjbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                u51 u51Var = this.f0;
                if (action != 0 || this.p0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        u51Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof zc1) && ((zc1) this).O1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    kc1 kc1Var = this.f;
                    if (i >= childCount) {
                        this.M.b(false);
                        kc1Var.getEditText().setForceCursorEnd(true);
                        kc1Var.getEditText().requestFocus();
                        hw3 hw3Var = kc1Var.a;
                        hw3Var.requestFocus();
                        nw3 nw3Var = kc1Var.Q;
                        if (nw3Var != null) {
                            ((x22) ((rfd) nw3Var).a).v(hw3Var);
                        } else {
                            pl.G3(hw3Var);
                        }
                        kc1Var.getEditText().setScrollY(0);
                        u51Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && kc1Var != childAt) {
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
        if (this instanceof sg8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.o0) * Math.max(0, (r1.getHeight() - pl.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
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
        canvas.drawRect(f, f2, rectF.right, pl.M(10.0f) + f2, paint);
        matrix.reset();
        matrix.postRotate(180.0f);
        matrix.postTranslate(0.0f, rectF.bottom);
        linearGradient.setLocalMatrix(matrix);
        canvas.drawRect(rectF.left, rectF.bottom - pl.M(10.0f), rectF.right, rectF.bottom, paint);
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
        return ygc.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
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
        return Math.min(pl.M(82.0f), this.f.getHeight());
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
        kc1 kc1Var = this.f;
        if (kc1Var != null && kc1Var.getEditText() != null) {
            try {
                return kc1Var.getEditText().getSelectionEnd() - kc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(vm0 vm0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        kc1 kc1Var = this.f;
        kc1Var.getEditText().invalidate();
        kc1Var.getEmojiButton().invalidate();
        mc1 mc1Var = this.N;
        if (mc1Var != null) {
            mc1Var.invalidate();
        }
        if (kc1Var.getEmojiView() == null || !g()) {
            return;
        }
        kc1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(pl.M(16.0f));
            String M0 = qf6.M0(2131754447, null);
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
        kc1 kc1Var = this.f;
        boolean z = kc1Var.y;
        o16 o16Var = this.M;
        if (z && kc1Var.getEmojiView() != null) {
            if (o16Var.c()) {
                kc1Var.getEmojiView().y();
                return true;
            }
            iw3 iw3Var = kc1Var.d;
            if (iw3Var != null) {
                iw3Var.y();
                kc1Var.d.r(false);
            }
            return true;
        }
        if (kc1Var.e) {
            kc1Var.m(true);
            return true;
        }
        if ((!kc1Var.w && !o16Var.c()) || o16Var.d) {
            return false;
        }
        kc1Var.l();
        kc1Var.m(true);
        return true;
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(jm0 jm0Var) {
        this.h0 = jm0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        mc1 mc1Var = this.N;
        if (mc1Var != null) {
            mc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(qic qicVar) {
        this.j0 = qicVar;
    }

    public void setOnKeyboardOpen(qic qicVar) {
        this.k0 = qicVar;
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
        this.D0 = new nqb(charSequence2, 14.0f, pl.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new nqb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof zc1;
    }

    public void x(int i) {
        psa psaVar = this.L;
        if (psaVar != null) {
            psaVar.S();
        }
        kc1 kc1Var = this.f;
        if (kc1Var.e) {
            i = Math.max(0, kc1Var.getEmojiPadding() + a());
        } else if (kc1Var.N) {
            i = Math.max(0, kc1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (psaVar == null ? 0 : psaVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof sg8)) {
            ObjectAnimator objectAnimator = this.l0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.l0.cancel();
                this.l0 = null;
            }
            this.l0 = ObjectAnimator.ofFloat(view, (Property<View, Float>) FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = pl.M(20.0f);
            ObjectAnimator objectAnimator2 = this.l0;
            if (max > M) {
                objectAnimator2.setInterpolator(hb.w);
                this.l0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(k63.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        this.m0 = max > pl.M(20.0f);
        ic1 ic1Var = this.n0;
        pl.r(ic1Var);
        pl.e3(ic1Var);
        if (max < pl.M(20.0f)) {
            kc1Var.getEditText().clearFocus();
            kc1Var.m(true);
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

    public void q(boolean z) {
    }

    public void r(int i) {
    }

    public void setUiBlurBitmap(sic sicVar) {
    }

    public void t() {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
