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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class ad1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public dxb D0;
    public final Paint E;
    public dxb E0;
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
    public final oya L;
    public int L0;
    public final r46 M;
    public final gn M0;
    public wc1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final an0 P;
    public Paint P0;
    public final en0 Q;
    public RadialGradient Q0;
    public final en0 R;
    public Matrix R0;
    public final en0 S;
    public final en0 T;
    public en0 U;
    public int V;
    public boolean W;
    public k0c a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final ypb c;
    public int c0;
    public final ypb d;
    public final sc1 d0;
    public final Paint e;
    public boolean e0;
    public final uc1 f;
    public final b61 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public sm0 h0;
    public qm0 i0;
    public cqc j0;
    public cqc k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final jp2 n;
    public final sc1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final xc1 r;
    public Bitmap r0;
    public final FrameLayout s;
    public BitmapShader s0;
    public Matrix t0;
    public Paint u0;
    public final gn v0;
    public final jo w;
    public int w0;
    public int x;
    public float x0;
    public long y;
    public boolean y0;
    public final RectF z0;

    public ad1(Context context, FrameLayout frameLayout, oya oyaVar, FrameLayout frameLayout2, k0c k0cVar, an0 an0Var) {
        super(context);
        ypb ypbVar = new ypb();
        this.c = ypbVar;
        ypb ypbVar2 = new ypb();
        this.d = ypbVar2;
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.E = paint2;
        byte b = 0;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(10.0f), new int[]{-65536, 0}, new float[]{0.05f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = linearGradient;
        this.G = new Matrix();
        this.I = new TextPaint(3);
        Paint paint3 = new Paint(3);
        this.J = paint3;
        this.O = -4;
        this.V = znc.t0;
        this.d0 = new sc1(this, b);
        this.f0 = new b61(this, 1.0f, 3.0f);
        this.n0 = new sc1(this, (byte) 1);
        a73 a73Var = a73.h;
        this.v0 = new gn(this, 0L, 300L, a73Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new gn(500L, this, a73Var);
        this.a = k0cVar;
        this.K = frameLayout;
        this.L = oyaVar;
        this.b = frameLayout2;
        this.P = an0Var;
        this.S = new en0(an0Var, this, 0, !g());
        this.T = new en0(an0Var, this, 8, false);
        this.R = new en0(an0Var, this, 9, false);
        ypbVar.l = true;
        int i = p0c.X5;
        float f = 0.0f;
        ypbVar.a = new tc1(k0cVar, i, f, b);
        ypbVar.a();
        ypbVar.g.setColor(0);
        ypbVar.invalidateSelf();
        ypbVar2.l = true;
        ypbVar2.a = new tc1(k0cVar, i, f, (byte) 1);
        ypbVar2.a();
        ypbVar2.g.setColor(0);
        ypbVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.M = new r46(frameLayout, false, new ah2(this, (byte) 11));
        uc1 uc1Var = new uc1(this, context, oyaVar, getEditTextStyle(), new n83(), k0cVar, an0Var);
        this.f = uc1Var;
        uc1Var.a0 = true;
        uc1Var.getEditText().addTextChangedListener(new aj());
        uc1Var.setFocusable(true);
        uc1Var.setFocusableInTouchMode(true);
        uc1Var.getEditText().r0 = true;
        uc1Var.getEditText().t0 = new c(this, (byte) 22);
        uc1Var.getEditText().setSupportRtlHint(true);
        this.Q = new en0(an0Var, uc1Var.getEditText(), g() ? 1 : 2, false);
        uc1Var.getEditText().setHintColor(-1);
        uc1Var.getEditText().s(wi6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        uc1Var.getEditText().setTranslationX(bm.M(-26.0f));
        boolean z = this instanceof zl8;
        if (z) {
            uc1Var.getEditText().setGravity(48);
        }
        uc1Var.getEmojiButton().setAlpha(0.0f);
        uc1Var.getEmojiButton().setTranslationY(bm.M(z ? 1.0f : -1.0f));
        uc1Var.setTranslationY(bm.M(z ? 1.0f : -1.0f));
        uc1Var.getEditText().addTextChangedListener(new vc1(this));
        uc1Var.getEditText().setLinkTextColor(-1);
        addView(uc1Var, o6f.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        xc1 xc1Var = new xc1(context);
        this.r = xc1Var;
        cdf.b(xc1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        r1c.x(this, mutate, p0c.O5, null, PorterDuff.Mode.SRC_IN);
        jp2 jp2Var = new jp2(p0c.I(bm.M(18.0f), p0c.u0(p0c.ig, k0cVar)), mutate, 0, bm.M(1.0f));
        this.n = jp2Var;
        int M = bm.M(36.0f);
        int M2 = bm.M(36.0f);
        jp2Var.h = M;
        jp2Var.n = M2;
        xc1Var.setImageDrawable(jp2Var);
        xc1Var.setScaleType(ImageView.ScaleType.CENTER);
        xc1Var.setContentDescription(wi6.M0(2131751310, null));
        xc1Var.setAlpha(0.0f);
        xc1Var.setVisibility(8);
        xc1Var.setOnClickListener(new u81(this, (byte) 4));
        addView(xc1Var, o6f.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        jo joVar = new jo(context, false, true, true);
        this.w = joVar;
        joVar.setGravity(17);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTextColor(-1);
        joVar.b(0.4f, 320L, a73Var);
        joVar.setTypeface(bm.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(bm.M(2.0f));
        frameLayout3.addView(joVar, o6f.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, o6f.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
        paint2.setShader(linearGradient);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public int a() {
        return bm.n;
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
        ad1 ad1Var;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        RectF rectF2;
        en0 en0Var;
        en0 en0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.y0) {
            return;
        }
        uc1 uc1Var = this.f;
        int height = uc1Var.getHeight();
        int M = this.K0 ? bm.M(44.0f) : this.p0 ? Math.max(bm.M(44.0f), height) : Math.min(bm.M(82.0f), height);
        if (!this.K0 && this.C0) {
            M += bm.M(50.0f);
        }
        float f7 = M;
        int f8 = (int) this.v0.f(false, f7);
        if (f8 != this.w0) {
            r(f8);
            cqc cqcVar = this.j0;
            if (cqcVar != null) {
                cqcVar.a(Integer.valueOf(f8));
            }
            this.w0 = M;
        }
        y();
        int M2 = bm.M(7.0f);
        int M3 = bm.M(8.0f);
        boolean z = this instanceof zl8;
        RectF rectF4 = this.B0;
        RectF rectF5 = this.A0;
        if (z) {
            if (!this.K0) {
                float V1 = bm.V1(bm.O(-1.0f), bm.O(1.0f), this.o0);
                zw3 editText = uc1Var.getEditText();
                this.x0 = V1;
                editText.setTranslationY(V1);
            }
            float f9 = M2;
            float f10 = M3;
            rectF5.set(f9, f10, getWidth() - M2, M3 + f8);
            rectF4.set(f9, f10, getWidth() - M2, bm.M(24.0f) + r4);
            f = 82.0f;
        } else {
            f = 82.0f;
            float V12 = (bm.V1(bm.O(1.0f), bm.O(-1.0f), this.o0) + f7) - f8;
            if (Math.abs(this.x0 - V12) >= 1.0f && !this.K0) {
                zw3 editText2 = uc1Var.getEditText();
                this.x0 = V12;
                editText2.setTranslationY(V12);
            }
            rectF5.set(M2, (getHeight() - M3) - f8, getWidth() - M2, getHeight() - M3);
            rectF4.set(0.0f, (getHeight() - f8) - bm.M(24.0f), getWidth(), getHeight());
        }
        canvas2.save();
        float a = this.f0.a(0.018f);
        canvas2.scale(a, a, rectF5.centerX(), rectF5.centerY());
        float Y1 = bm.Y1(this.o0 * 0.0f, bm.M(21.0f), 0);
        sm0 sm0Var = this.h0;
        if (sm0Var != null) {
            if (this.i0 == null) {
                qm0 c = sm0Var.c(this, null, false);
                c.q(v7e.i(this.a));
                c.r(bm.M(5.0f));
                c.s(bm.M(22.0f));
                this.i0 = c;
            }
            Rect rect = bm.Q;
            rectF5.round(rect);
            rect.inset(-bm.Y1(this.o0, bm.M(1.0f), bm.M(5.0f)), -bm.M(5.0f));
            this.i0.setBounds(rect);
            this.i0.draw(canvas2);
            ad1Var = this;
            rectF = rectF5;
            f2 = Y1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            en0 en0Var3 = this.S;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(en0Var3, canvas, rectF5, Y1, false, 0.0f, 0.0f, true);
                ad1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = Y1;
                paint2.setAlpha(bm.Y1(ad1Var.o0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                ad1Var = this;
                rectF = rectF5;
                f2 = Y1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = en0Var3.d();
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
        gn gnVar = ad1Var.M0;
        float f11 = gnVar.c;
        float e = gnVar.e(ad1Var.K0);
        if (Math.abs(f11 - e) <= 0.001f) {
        }
        ad1Var.n();
        if (e > 0.0f) {
            canvas2.saveLayerAlpha(rectF, xw7.d4, 31);
        }
        if (!ad1Var.C0 || (en0Var = ad1Var.T) == null || (en0Var2 = ad1Var.R) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (ad1Var.K0) {
                float max = rectF.bottom - (ad1Var.p0 ? Math.max(bm.M(46.0f), uc1Var.getHeight()) : Math.min(bm.M(f), uc1Var.getHeight()));
                f5 = max - bm.M(f4);
                f6 = 1.0f - gnVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f12 = f5;
            Paint c2 = en0Var.c(f6);
            Paint c3 = en0Var2.c(f6);
            RectF rectF6 = bm.P;
            rectF6.set(rectF.left + bm.M(10.0f), f12 + bm.M(10.0f), rectF.right - bm.M(10.0f), f12 + bm.M(52.0f));
            if (c2 != null) {
                canvas2.drawRoundRect(rectF6, bm.M(5.0f), bm.M(5.0f), c2);
            }
            if (c3 != null) {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, xw7.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = ad1Var.F0;
            if (path == null) {
                ad1Var.F0 = new Path();
            } else {
                path.rewind();
            }
            float Y12 = bm.Y1(ad1Var.o0, bm.M(f3), 0);
            Path path2 = ad1Var.F0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, Y12, Y12, direction);
            canvas2.clipPath(ad1Var.F0);
            dxb dxbVar = ad1Var.D0;
            if (dxbVar != null) {
                dxbVar.p = (int) (rectF2.width() - bm.M(40.0f));
                dxbVar.c(rectF2.left + bm.M(20.0f), f12 + bm.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = ad1Var.H0;
            if (path3 == null) {
                ad1Var.H0 = new Path();
                float[] fArr = new float[8];
                ad1Var.I0 = fArr;
                float M4 = bm.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = ad1Var.I0;
                fArr2[i3] = 0.0f;
                fArr2[2] = 0.0f;
                fArr2[5] = 0.0f;
                fArr2[4] = 0.0f;
                float M5 = bm.M(5.0f);
                fArr2[7] = M5;
                fArr2[6] = M5;
            } else {
                path3.rewind();
            }
            float f13 = rectF3.left;
            rectF3.set(f13, rectF3.top, bm.M(3.0f) + f13, rectF3.bottom);
            ad1Var.H0.addRoundRect(rectF3, ad1Var.I0, direction);
            if (ad1Var.G0 == null) {
                Paint paint5 = new Paint();
                ad1Var.G0 = paint5;
                paint5.setColor(-1);
            }
            ad1Var.G0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(ad1Var.H0, ad1Var.G0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            dxb dxbVar2 = ad1Var.E0;
            if (dxbVar2 != null) {
                dxbVar2.p = (int) (rectF2.width() - bm.M(40.0f));
                dxbVar2.c(rectF2.left + bm.M(20.0f), f12 + bm.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (e > 0.0f) {
            int i4 = ad1Var.L0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - bm.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + bm.M(20.0f) : i4;
            float M7 = rectF2.bottom - bm.M(20.0f);
            float max2 = Math.max(Math.max(t7f.a(rectF2.left, rectF2.top, M6, M7), t7f.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(t7f.a(rectF2.right, rectF2.top, M6, M7), t7f.a(rectF2.right, rectF2.bottom, M6, M7))) * e;
            if (ad1Var.N0 == null) {
                Paint paint6 = new Paint(i2);
                ad1Var.N0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                ad1Var.O0 = radialGradient;
                ad1Var.N0.setShader(radialGradient);
                ad1Var.R0 = new Matrix();
                Paint paint7 = new Paint(1);
                ad1Var.P0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                ad1Var.Q0 = radialGradient2;
                ad1Var.P0.setShader(radialGradient2);
            }
            ad1Var.R0.reset();
            ad1Var.R0.postTranslate(M6, M7);
            ad1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            ad1Var.O0.setLocalMatrix(ad1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, ad1Var.N0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, xw7.d4, 31);
            ad1Var.j(canvas2, rectF2);
            ad1Var.R0.reset();
            ad1Var.R0.postTranslate(M6, M7);
            ad1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            ad1Var.Q0.setLocalMatrix(ad1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, ad1Var.P0);
            canvas2.restore();
            canvas2.restore();
            if (!(ad1Var instanceof onb)) {
                ad1Var.k(canvas2, rectF2, e);
            }
        }
        canvas2.restore();
        if (ad1Var.h0 == null) {
            ad1Var.J0.rewind();
            ad1Var.J0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(ad1Var.J0);
            ypb ypbVar = ad1Var.c;
            ypbVar.m = f2;
            ypbVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            ypbVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                b61 b61Var = this.f0;
                if (action != 0 || this.p0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        b61Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof jd1) && ((jd1) this).O1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    uc1 uc1Var = this.f;
                    if (i >= childCount) {
                        this.M.b(false);
                        uc1Var.getEditText().setForceCursorEnd(true);
                        uc1Var.getEditText().requestFocus();
                        hx3 hx3Var = uc1Var.a;
                        hx3Var.requestFocus();
                        mx3 mx3Var = uc1Var.Q;
                        if (mx3Var != null) {
                            ((u22) ((mnd) mx3Var).b).v(hx3Var);
                        } else {
                            bm.I3(hx3Var);
                        }
                        uc1Var.getEditText().setScrollY(0);
                        b61Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && uc1Var != childAt) {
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
        if (this instanceof zl8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.o0) * Math.max(0, (r1.getHeight() - bm.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), xw7.d4, 31);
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
        canvas.drawRect(f, f2, rectF.right, bm.M(10.0f) + f2, paint);
        matrix.reset();
        matrix.postRotate(180.0f);
        matrix.postTranslate(0.0f, rectF.bottom);
        linearGradient.setLocalMatrix(matrix);
        canvas.drawRect(rectF.left, rectF.bottom - bm.M(10.0f), rectF.right, rectF.bottom, paint);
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
        return znc.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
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
        return Math.min(bm.M(82.0f), this.f.getHeight());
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
        uc1 uc1Var = this.f;
        if (uc1Var != null && uc1Var.getEditText() != null) {
            try {
                return uc1Var.getEditText().getSelectionEnd() - uc1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(en0 en0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        uc1 uc1Var = this.f;
        uc1Var.getEditText().invalidate();
        uc1Var.getEmojiButton().invalidate();
        wc1 wc1Var = this.N;
        if (wc1Var != null) {
            wc1Var.invalidate();
        }
        if (uc1Var.getEmojiView() == null || !g()) {
            return;
        }
        uc1Var.getEmojiView().invalidate();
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
            textPaint.setTextSize(bm.M(16.0f));
            String M0 = wi6.M0(2131754447, null);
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
        uc1 uc1Var = this.f;
        boolean z = uc1Var.y;
        r46 r46Var = this.M;
        if (z && uc1Var.getEmojiView() != null) {
            if (r46Var.c()) {
                uc1Var.getEmojiView().z();
                return true;
            }
            ix3 ix3Var = uc1Var.d;
            if (ix3Var != null) {
                ix3Var.z();
                uc1Var.d.r(false);
            }
            return true;
        }
        if (uc1Var.e) {
            uc1Var.m(true);
            return true;
        }
        if ((!uc1Var.w && !r46Var.c()) || r46Var.d) {
            return false;
        }
        uc1Var.l();
        uc1Var.m(true);
        return true;
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(sm0 sm0Var) {
        this.h0 = sm0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        wc1 wc1Var = this.N;
        if (wc1Var != null) {
            wc1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(cqc cqcVar) {
        this.j0 = cqcVar;
    }

    public void setOnKeyboardOpen(cqc cqcVar) {
        this.k0 = cqcVar;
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
        this.D0 = new dxb(charSequence2, 14.0f, bm.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new dxb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof jd1;
    }

    public void x(int i) {
        oya oyaVar = this.L;
        if (oyaVar != null) {
            oyaVar.K();
        }
        uc1 uc1Var = this.f;
        if (uc1Var.e) {
            i = Math.max(0, uc1Var.getEmojiPadding() + a());
        } else if (uc1Var.N) {
            i = Math.max(0, uc1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (oyaVar == null ? 0 : oyaVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof zl8)) {
            ObjectAnimator objectAnimator = this.l0;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                this.l0.cancel();
                this.l0 = null;
            }
            this.l0 = ObjectAnimator.ofFloat(view, (Property<View, Float>) FrameLayout.TRANSLATION_Y, view.getTranslationY(), -max);
            int M = bm.M(20.0f);
            ObjectAnimator objectAnimator2 = this.l0;
            if (max > M) {
                objectAnimator2.setInterpolator(kb.w);
                this.l0.setDuration(250L);
            } else {
                objectAnimator2.setInterpolator(a73.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        this.m0 = max > bm.M(20.0f);
        sc1 sc1Var = this.n0;
        bm.r(sc1Var);
        bm.g3(sc1Var);
        if (max < bm.M(20.0f)) {
            uc1Var.getEditText().clearFocus();
            uc1Var.m(true);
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

    public void setUiBlurBitmap(eqc eqcVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
