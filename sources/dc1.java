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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class dc1 extends FrameLayout {
    public final RectF A0;
    public final RectF B0;
    public boolean C0;
    public upb D0;
    public final Paint E;
    public upb E0;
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
    public final wra L;
    public int L0;
    public final s06 M;
    public final lm M0;
    public zb1 N;
    public Paint N0;
    public int O;
    public RadialGradient O0;
    public final em0 P;
    public Paint P0;
    public final im0 Q;
    public RadialGradient Q0;
    public final im0 R;
    public Matrix R0;
    public final im0 S;
    public final im0 T;
    public im0 U;
    public int V;
    public boolean W;
    public atb a;
    public boolean a0;
    public final FrameLayout b;
    public int b0;
    public final wib c;
    public int c0;
    public final wib d;
    public final vb1 d0;
    public final Paint e;
    public boolean e0;
    public final xb1 f;
    public final h51 f0;
    public ObjectAnimator g0;
    public final Drawable h;
    public wl0 h0;
    public ul0 i0;
    public vhc j0;
    public vhc k0;
    public ObjectAnimator l0;
    public boolean m0;
    public final co2 n;
    public final vb1 n0;
    public float o0;
    public boolean p0;
    public ValueAnimator q0;
    public final ac1 r;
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

    public dc1(Context context, FrameLayout frameLayout, wra wraVar, FrameLayout frameLayout2, atb atbVar, em0 em0Var) {
        super(context);
        wib wibVar = new wib();
        this.c = wibVar;
        wib wibVar2 = new wib();
        this.d = wibVar2;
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
        this.V = dgc.t0;
        this.d0 = new vb1(this, b);
        this.f0 = new h51(this, 1.0f, 3.0f);
        this.n0 = new vb1(this, (byte) 1);
        q53 q53Var = q53.h;
        this.v0 = new lm(this, 0L, 300L, q53Var);
        this.y0 = false;
        this.z0 = new RectF();
        this.A0 = new RectF();
        this.B0 = new RectF();
        this.J0 = new Path();
        this.M0 = new lm(500L, this, q53Var);
        this.a = atbVar;
        this.K = frameLayout;
        this.L = wraVar;
        this.b = frameLayout2;
        this.P = em0Var;
        this.S = new im0(em0Var, this, 0, !g());
        this.T = new im0(em0Var, this, 8, false);
        this.R = new im0(em0Var, this, 9, false);
        wibVar.l = true;
        int i = etb.d6;
        float f = 0.0f;
        wibVar.a = new wb1(atbVar, i, f, b);
        wibVar.a();
        wibVar.g.setColor(0);
        wibVar.invalidateSelf();
        wibVar2.l = true;
        wibVar2.a = new wb1(atbVar, i, f, (byte) 1);
        wibVar2.a();
        wibVar2.g.setColor(0);
        wibVar2.invalidateSelf();
        paint.setColor(TLObject.FLAG_31);
        this.M = new s06(frameLayout, false, new wf2(this, (byte) 11));
        xb1 xb1Var = new xb1(this, context, wraVar, getEditTextStyle(), new d73(), atbVar, em0Var);
        this.f = xb1Var;
        xb1Var.a0 = true;
        xb1Var.getEditText().addTextChangedListener(new fi());
        xb1Var.setFocusable(true);
        xb1Var.setFocusableInTouchMode(true);
        xb1Var.getEditText().r0 = true;
        xb1Var.getEditText().t0 = new c(this, (byte) 22);
        xb1Var.getEditText().setSupportRtlHint(true);
        this.Q = new im0(em0Var, xb1Var.getEditText(), g() ? 1 : 2, false);
        xb1Var.getEditText().setHintColor(-1);
        xb1Var.getEditText().r(ue6.M0(2131754447, null), false);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        xb1Var.getEditText().setTranslationX(gl.M(-26.0f));
        boolean z = this instanceof cg8;
        if (z) {
            xb1Var.getEditText().setGravity(48);
        }
        xb1Var.getEmojiButton().setAlpha(0.0f);
        xb1Var.getEmojiButton().setTranslationY(gl.M(z ? 1.0f : -1.0f));
        xb1Var.setTranslationY(gl.M(z ? 1.0f : -1.0f));
        xb1Var.getEditText().addTextChangedListener(new yb1(this));
        xb1Var.getEditText().setLinkTextColor(-1);
        addView(xb1Var, vxe.d(-1, -2.0f, (z ? 48 : 80) | 7, 12.0f, 8.0f, b() + 12, 8.0f));
        ac1 ac1Var = new ac1(context);
        this.r = ac1Var;
        g4f.b(ac1Var, 0.05f, 1.25f);
        Drawable mutate = context.getResources().getDrawable(R.drawable.input_done).mutate();
        this.h = mutate;
        cub.x(this, mutate, etb.U5, null, PorterDuff.Mode.SRC_IN);
        co2 co2Var = new co2(etb.K(gl.M(18.0f), etb.v0(etb.qg, atbVar)), mutate, 0, gl.M(1.0f));
        this.n = co2Var;
        int M = gl.M(36.0f);
        int M2 = gl.M(36.0f);
        co2Var.h = M;
        co2Var.n = M2;
        ac1Var.setImageDrawable(co2Var);
        ac1Var.setScaleType(ImageView.ScaleType.CENTER);
        ac1Var.setContentDescription(ue6.M0(2131751311, null));
        ac1Var.setAlpha(0.0f);
        ac1Var.setVisibility(8);
        ac1Var.setOnClickListener(new f91(this, (byte) 3));
        addView(ac1Var, vxe.d(44, 44.0f, (z ? 48 : 80) | 5, 8.0f, 8.0f, 8.0f, 8.0f));
        hn hnVar = new hn(context, false, true, true);
        this.w = hnVar;
        hnVar.setGravity(17);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTextColor(-1);
        hnVar.b(0.4f, 320L, q53Var);
        hnVar.setTypeface(gl.o());
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.s = frameLayout3;
        frameLayout3.setTranslationX(gl.M(2.0f));
        frameLayout3.addView(hnVar, vxe.e(52, 16, (z ? 48 : 80) | 5));
        addView(frameLayout3, vxe.d(52, 16.0f, (z ? 48 : 80) | 5, 0.0f, z ? 50 : 0, 0.0f, z ? 0 : 50));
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
        dc1 dc1Var;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        RectF rectF2;
        im0 im0Var;
        im0 im0Var2;
        float f5;
        float f6;
        Paint paint;
        RectF rectF3;
        Canvas canvas2 = canvas;
        if (this.y0) {
            return;
        }
        xb1 xb1Var = this.f;
        int height = xb1Var.getHeight();
        int M = this.K0 ? gl.M(44.0f) : this.p0 ? Math.max(gl.M(44.0f), height) : Math.min(gl.M(82.0f), height);
        if (!this.K0 && this.C0) {
            M += gl.M(50.0f);
        }
        float f7 = M;
        int e = (int) this.v0.e(false, f7);
        if (e != this.w0) {
            r(e);
            vhc vhcVar = this.j0;
            if (vhcVar != null) {
                vhcVar.a(Integer.valueOf(e));
            }
            this.w0 = M;
        }
        y();
        int M2 = gl.M(7.0f);
        int M3 = gl.M(8.0f);
        boolean z = this instanceof cg8;
        RectF rectF4 = this.B0;
        RectF rectF5 = this.A0;
        if (z) {
            if (!this.K0) {
                float S1 = gl.S1(gl.O(-1.0f), gl.O(1.0f), this.o0);
                fv3 editText = xb1Var.getEditText();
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
                fv3 editText2 = xb1Var.getEditText();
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
        wl0 wl0Var = this.h0;
        if (wl0Var != null) {
            if (this.i0 == null) {
                ul0 c = wl0Var.c(this, null, false);
                c.q(izd.i(this.a));
                c.r(gl.M(5.0f));
                c.s(gl.M(22.0f));
                this.i0 = c;
            }
            Rect rect = gl.Q;
            rectF5.round(rect);
            rect.inset(-gl.V1(this.o0, gl.M(1.0f), gl.M(5.0f)), -gl.M(5.0f));
            this.i0.setBounds(rect);
            this.i0.draw(canvas2);
            dc1Var = this;
            rectF = rectF5;
            f2 = V1;
            f3 = 21.0f;
            f4 = 50.0f;
            i = 1;
        } else {
            boolean g = g();
            Paint paint2 = this.e;
            im0 im0Var3 = this.S;
            if (g) {
                f4 = 50.0f;
                f3 = 21.0f;
                i = 1;
                h(im0Var3, canvas, rectF5, V1, false, 0.0f, 0.0f, true);
                dc1Var = this;
                canvas2 = canvas;
                rectF = rectF5;
                f2 = V1;
                paint2.setAlpha(gl.V1(dc1Var.o0, 38, 64));
                canvas2.drawRoundRect(rectF, f2, f2, paint2);
            } else {
                dc1Var = this;
                rectF = rectF5;
                f2 = V1;
                f3 = 21.0f;
                f4 = 50.0f;
                i = 1;
                Paint[] d = im0Var3.d();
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
        lm lmVar = dc1Var.M0;
        float f10 = lmVar.c;
        float d2 = lmVar.d(dc1Var.K0);
        if (Math.abs(f10 - d2) <= 0.001f) {
        }
        dc1Var.n();
        if (d2 > 0.0f) {
            canvas2.saveLayerAlpha(rectF, or7.d4, 31);
        }
        if (!dc1Var.C0 || (im0Var = dc1Var.T) == null || (im0Var2 = dc1Var.R) == null) {
            i2 = i;
            i3 = 3;
            rectF2 = rectF;
        } else {
            if (dc1Var.K0) {
                float max = rectF.bottom - (dc1Var.p0 ? Math.max(gl.M(46.0f), xb1Var.getHeight()) : Math.min(gl.M(f), xb1Var.getHeight()));
                f5 = max - gl.M(f4);
                f6 = 1.0f - lmVar.c;
            } else {
                f5 = rectF.top;
                f6 = 1.0f;
            }
            float f11 = f5;
            Paint c2 = im0Var.c(f6);
            Paint c3 = im0Var2.c(f6);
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
                canvas.saveLayerAlpha(rectF.left, rectF.top, rectF.right, rectF.bottom, or7.d4, 31);
                canvas2 = canvas;
            } else {
                paint = c3;
                rectF3 = rectF6;
                i2 = i;
                i3 = 3;
                rectF2 = rectF;
            }
            Path path = dc1Var.F0;
            if (path == null) {
                dc1Var.F0 = new Path();
            } else {
                path.rewind();
            }
            float V12 = gl.V1(dc1Var.o0, gl.M(f3), 0);
            Path path2 = dc1Var.F0;
            Path.Direction direction = Path.Direction.CW;
            path2.addRoundRect(rectF2, V12, V12, direction);
            canvas2.clipPath(dc1Var.F0);
            upb upbVar = dc1Var.D0;
            if (upbVar != null) {
                upbVar.p = (int) (rectF2.width() - gl.M(40.0f));
                upbVar.c(rectF2.left + gl.M(20.0f), f11 + gl.M(22.0f), 1.0f, -1, canvas2);
            }
            Path path3 = dc1Var.H0;
            if (path3 == null) {
                dc1Var.H0 = new Path();
                float[] fArr = new float[8];
                dc1Var.I0 = fArr;
                float M4 = gl.M(5.0f);
                fArr[i2] = M4;
                fArr[0] = M4;
                float[] fArr2 = dc1Var.I0;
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
            dc1Var.H0.addRoundRect(rectF3, dc1Var.I0, direction);
            if (dc1Var.G0 == null) {
                Paint paint5 = new Paint();
                dc1Var.G0 = paint5;
                paint5.setColor(-1);
            }
            dc1Var.G0.setAlpha((int) (f6 * 255.0f));
            canvas2.drawPath(dc1Var.H0, dc1Var.G0);
            if (paint != null) {
                canvas2.save();
                canvas2.drawRect(rectF2, paint);
                canvas2.restore();
                canvas2.restore();
            }
            upb upbVar2 = dc1Var.E0;
            if (upbVar2 != null) {
                upbVar2.p = (int) (rectF2.width() - gl.M(40.0f));
                upbVar2.c(rectF2.left + gl.M(20.0f), f11 + gl.M(40.0f), 1.0f, -1, canvas2);
            }
        }
        super.dispatchDraw(canvas);
        if (d2 > 0.0f) {
            int i4 = dc1Var.L0;
            float M6 = i4 == Integer.MAX_VALUE ? rectF2.right - gl.M(20.0f) : i4 == Integer.MIN_VALUE ? rectF2.left + gl.M(20.0f) : i4;
            float M7 = rectF2.bottom - gl.M(20.0f);
            float max2 = Math.max(Math.max(aze.a(rectF2.left, rectF2.top, M6, M7), aze.a(rectF2.left, rectF2.bottom, M6, M7)), Math.max(aze.a(rectF2.right, rectF2.top, M6, M7), aze.a(rectF2.right, rectF2.bottom, M6, M7))) * d2;
            if (dc1Var.N0 == null) {
                Paint paint6 = new Paint(i2);
                dc1Var.N0 = paint6;
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint6.setXfermode(new PorterDuffXfermode(mode));
                float[] fArr3 = new float[i3];
                // fill-array-data instruction
                fArr3[0] = 0.0f;
                fArr3[1] = 0.6f;
                fArr3[2] = 1.0f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{-1, -1, 0}, fArr3, tileMode);
                dc1Var.O0 = radialGradient;
                dc1Var.N0.setShader(radialGradient);
                dc1Var.R0 = new Matrix();
                Paint paint7 = new Paint(1);
                dc1Var.P0 = paint7;
                paint7.setXfermode(new PorterDuffXfermode(mode));
                RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 32.0f, new int[]{0, 0, -1}, new float[]{0.0f, 0.5f, 1.0f}, tileMode);
                dc1Var.Q0 = radialGradient2;
                dc1Var.P0.setShader(radialGradient2);
            }
            dc1Var.R0.reset();
            dc1Var.R0.postTranslate(M6, M7);
            dc1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            dc1Var.O0.setLocalMatrix(dc1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, dc1Var.N0);
            canvas2.restore();
            canvas2.restore();
            canvas2.saveLayerAlpha(rectF2, or7.d4, 31);
            dc1Var.j(canvas2, rectF2);
            dc1Var.R0.reset();
            dc1Var.R0.postTranslate(M6, M7);
            dc1Var.R0.preScale(Math.max(1.0f, max2) / 16.0f, Math.max(1.0f, max2) / 16.0f);
            dc1Var.Q0.setLocalMatrix(dc1Var.R0);
            canvas2.save();
            canvas2.drawRoundRect(rectF2, f2, f2, dc1Var.P0);
            canvas2.restore();
            canvas2.restore();
            if (!(dc1Var instanceof lgb)) {
                dc1Var.k(canvas2, rectF2, d2);
            }
        }
        canvas2.restore();
        if (dc1Var.h0 == null) {
            dc1Var.J0.rewind();
            dc1Var.J0.addRoundRect(rectF2, f2, f2, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(dc1Var.J0);
            wib wibVar = dc1Var.c;
            wibVar.m = f2;
            wibVar.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            wibVar.draw(canvas2);
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.e0 && (motionEvent.getAction() != 0 || !l(motionEvent.getX(), motionEvent.getY()))) {
            if (this.B0.contains(motionEvent.getX(), motionEvent.getY()) || this.p0) {
                int action = motionEvent.getAction();
                h51 h51Var = this.f0;
                if (action != 0 || this.p0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        h51Var.c(false);
                    }
                    return super.dispatchTouchEvent(motionEvent);
                }
                if ((this instanceof mc1) && ((mc1) this).O1) {
                    return super.dispatchTouchEvent(motionEvent);
                }
                int i = 0;
                while (true) {
                    int childCount = getChildCount();
                    xb1 xb1Var = this.f;
                    if (i >= childCount) {
                        this.M.b(false);
                        xb1Var.getEditText().setForceCursorEnd(true);
                        xb1Var.getEditText().requestFocus();
                        mv3 mv3Var = xb1Var.a;
                        mv3Var.requestFocus();
                        sv3 sv3Var = xb1Var.Q;
                        if (sv3Var != null) {
                            ((j22) ((sed) sv3Var).a).w(mv3Var);
                        } else {
                            gl.F3(mv3Var);
                        }
                        xb1Var.getEditText().setScrollY(0);
                        h51Var.c(true);
                        return true;
                    }
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.isClickable() && childAt.getVisibility() == 0 && childAt.getAlpha() >= 0.5f && xb1Var != childAt) {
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
        if (this instanceof cg8) {
            max = 0.0f;
        } else {
            max = (1.0f - this.o0) * Math.max(0, (r1.getHeight() - gl.M(82.0f)) - r1.getScrollY());
        }
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), or7.d4, 31);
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
        return dgc.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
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
        xb1 xb1Var = this.f;
        if (xb1Var != null && xb1Var.getEditText() != null) {
            try {
                return xb1Var.getEditText().getSelectionEnd() - xb1Var.getEditText().getSelectionStart();
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        return 0;
    }

    public CharSequence getText() {
        return this.f.getText();
    }

    public abstract void h(im0 im0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2);

    public void i(Bitmap bitmap) {
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    public abstract boolean l(float f, float f2);

    public final void m() {
        invalidate();
        xb1 xb1Var = this.f;
        xb1Var.getEditText().invalidate();
        xb1Var.getEmojiButton().invalidate();
        zb1 zb1Var = this.N;
        if (zb1Var != null) {
            zb1Var.invalidate();
        }
        if (xb1Var.getEmojiView() == null || !g()) {
            return;
        }
        xb1Var.getEmojiView().invalidate();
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
            String M0 = ue6.M0(2131754447, null);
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
        xb1 xb1Var = this.f;
        boolean z = xb1Var.y;
        s06 s06Var = this.M;
        if (z && xb1Var.getEmojiView() != null) {
            if (s06Var.c()) {
                xb1Var.getEmojiView().z();
                return true;
            }
            nv3 nv3Var = xb1Var.d;
            if (nv3Var != null) {
                nv3Var.z();
                xb1Var.d.r(false);
            }
            return true;
        }
        if (xb1Var.e) {
            xb1Var.m(true);
            return true;
        }
        if ((!xb1Var.w && !s06Var.c()) || s06Var.d) {
            return false;
        }
        xb1Var.l();
        xb1Var.m(true);
        return true;
    }

    public void setAccount(int i) {
        this.V = i;
    }

    public void setBlurredBackgroundDrawableForMentions(wl0 wl0Var) {
        this.h0 = wl0Var;
    }

    public void setDialogId(long j) {
        this.y = j;
        zb1 zb1Var = this.N;
        if (zb1Var != null) {
            zb1Var.setDialogId(j);
        }
    }

    public void setOnHeightUpdate(vhc vhcVar) {
        this.j0 = vhcVar;
    }

    public void setOnKeyboardOpen(vhc vhcVar) {
        this.k0 = vhcVar;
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
        this.D0 = new upb(charSequence2, 14.0f, gl.o());
        if (charSequence == null) {
            charSequence = "";
        }
        this.E0 = new upb(charSequence, 14.0f, null);
    }

    public void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        this.N.getAdapter().n0 = this instanceof mc1;
    }

    public void x(int i) {
        wra wraVar = this.L;
        if (wraVar != null) {
            wraVar.R();
        }
        xb1 xb1Var = this.f;
        if (xb1Var.e) {
            i = Math.max(0, xb1Var.getEmojiPadding() + a());
        } else if (xb1Var.N) {
            i = Math.max(0, xb1Var.getKeyboardHeight() + a());
        }
        int max = Math.max(0, i - (wraVar == null ? 0 : wraVar.getBottomPadding()));
        View view = (View) getParent();
        view.clearAnimation();
        if (!(this instanceof cg8)) {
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
                objectAnimator2.setInterpolator(q53.h);
                this.l0.setDuration(640L);
            }
            this.l0.start();
        }
        this.m0 = max > gl.M(20.0f);
        vb1 vb1Var = this.n0;
        gl.r(vb1Var);
        gl.d3(vb1Var);
        if (max < gl.M(20.0f)) {
            xb1Var.getEditText().clearFocus();
            xb1Var.m(true);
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

    public void setUiBlurBitmap(xhc xhcVar) {
    }

    public void j(Canvas canvas, RectF rectF) {
    }

    public void s(int i, int i2) {
    }

    public void k(Canvas canvas, RectF rectF, float f) {
    }
}
