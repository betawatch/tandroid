// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class nd5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public uc5 H;
    public boolean H0;
    public uc5 I;
    public float I0;
    public final mx J;
    public float J0;
    public final pv K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final ey9 M;
    public float M0;
    public final ce0 N;
    public ValueAnimator N0;
    public final TextView O;
    public final UndoView[] O0;
    public boolean P;
    public boolean P0;
    public long Q;
    public boolean Q0;
    public float R;
    public ValueAnimator R0;
    public float S;
    public long S0;
    public float T;
    public c55 T0;
    public float U;
    public float V;
    public boolean W;
    public final int a;
    public boolean a0;
    public boolean b;
    public boolean b0;
    public float c;
    public boolean c0;
    public long d;
    public float d0;
    public kc2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final i33 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final c91 j0;
    public boolean k0;
    public final zq3 l0;
    public jc2 m0;
    public float n;
    public final vb5 n0;
    public final d51 o0;
    public final e7 p0;
    public final View q0;
    public ValueAnimator r;
    public final View r0;
    public boolean s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final ImageView w;
    public float w0;
    public final LongSparseIntArray x;
    public boolean x0;
    public final ep y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public nd5(LaunchActivity launchActivity, mx mxVar, pv pvVar, ArrayList arrayList, jc2 jc2Var, vb5 vb5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new ep((int[]) null);
        this.S = 1.0f;
        final byte b = 1;
        this.c0 = true;
        final ha5 ha5Var = (ha5) this;
        this.l0 = new zq3(ha5Var, (byte) 20);
        this.C0 = 1.0f;
        this.O0 = new UndoView[2];
        this.J = mxVar;
        this.K = pvVar;
        this.L = arrayList;
        this.m0 = jc2Var;
        this.n0 = vb5Var;
        d51 d51Var = new d51((Context) launchActivity, (byte) 2);
        this.o0 = d51Var;
        ye0 ye0Var = new ye0(false);
        ye0Var.a(-1);
        d51Var.setImageDrawable(ye0Var);
        d51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        d51Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        d51Var.setBackground(eve.d0(im2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, im2.p(-16777216, jq7.y1)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, f2i.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, im2.p(-16777216, jq7.y1)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, f2i.e(jq7.p2, -1, 5));
        addView(d51Var, f2i.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        d51Var.setOnClickListener(new View.OnClickListener() { // from class: jd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = objArr;
                ha5 ha5Var2 = ha5Var;
                switch (b2) {
                    case 0:
                        ha5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (ha5Var2.b) {
                            boolean z = !ha5Var2.f;
                            ha5Var2.f = z;
                            ha5Var2.g0.a(z, true);
                            ha5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        e7 e7Var = new e7((byte) 3, launchActivity, ha5Var);
        this.p0 = e7Var;
        int M = pm.M(20.0f);
        int p = im2.p(-1, 100);
        km9 h0 = eve.h0(M, M, M, M, 0, p, p);
        c91 c91Var = new c91((Object) ha5Var, (Context) launchActivity, (Object) h0, (byte) 8);
        this.j0 = c91Var;
        c91Var.setOnClickListener(new View.OnClickListener() { // from class: jd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                ha5 ha5Var2 = ha5Var;
                switch (b2) {
                    case 0:
                        ha5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (ha5Var2.b) {
                            boolean z = !ha5Var2.f;
                            ha5Var2.f = z;
                            ha5Var2.g0.a(z, true);
                            ha5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        h0.setCallback(c91Var);
        addView(c91Var);
        i33 i33Var = new i33(launchActivity, R.drawable.msg_pin_filled);
        this.g0 = i33Var;
        float f = -pm.M(1.0f);
        float M2 = pm.M(2.0f);
        float M3 = pm.M(1.0f);
        i33Var.i = f;
        i33Var.j = M2;
        i33Var.k = M3;
        i33Var.invalidateSelf();
        e7Var.setImageDrawable(i33Var);
        e7Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        addView(e7Var, f2i.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(2131752542, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(md6.M0(2131752541, null));
        addView(textView, f2i.e(-2, -2, 51));
        addView(textView2, f2i.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(md6.M0(2131754803, null));
        int M4 = pm.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(eve.d0(im2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new sf3(ha5Var, vb5Var, (byte) 27));
        addView(imageView, f2i.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        ey9 ey9Var = new ey9(ha5Var, launchActivity, eve.Z(pm.M(18.0f), im2.p(eve.v0(null, eve.ch, false), jq7.h3)), (byte) 21);
        this.M = ey9Var;
        ce0 ce0Var = new ce0(launchActivity, true);
        this.N = ce0Var;
        ce0Var.setStyle(10);
        ey9Var.setClipChildren(false);
        ey9Var.setClipToPadding(false);
        ey9Var.addView(ce0Var, f2i.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        ey9Var.addView(textView3, f2i.e(-2, -2, 16));
        addView(ey9Var, f2i.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new is1((byte) 3, launchActivity, ha5Var);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(pm.M(10.0f));
            addView(this.O0[i], f2i.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(vb5.u5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            vb5 vb5Var = ((ha5) this).U0;
            if (vb5Var.S3 != null) {
                vb5Var.n5.a(!r1.c0, true);
            }
            zq3 zq3Var = this.l0;
            if (!z || !this.b) {
                this.k0 = false;
                pm.r(zq3Var);
            } else if (!this.k0) {
                this.k0 = true;
                pm.i3(zq3Var, 3000L);
            }
            uc5 uc5Var = this.H;
            if (uc5Var != null) {
                uc5Var.requestLayout();
            }
        }
    }

    public final void b(boolean z) {
        ValueAnimator ofFloat;
        byte b = 0;
        if (this.K0) {
            this.K0 = false;
            float f = this.M0;
            byte b2 = 1;
            float[] fArr = new float[2];
            if (z) {
                fArr[0] = f;
                fArr[1] = 0.0f;
                ofFloat = ValueAnimator.ofFloat(fArr);
            } else {
                fArr[0] = f;
                fArr[1] = 0.0f;
                ofFloat = ValueAnimator.ofFloat(fArr);
            }
            this.N0 = ofFloat;
            ofFloat.addUpdateListener(new kd5(this, b));
            this.N0.addListener(new md5(this, b2));
            ValueAnimator valueAnimator = this.N0;
            q33 q33Var = q33.f;
            valueAnimator.setInterpolator(q33Var);
            this.N0.setDuration(z ? 350L : 200L);
            this.N0.setInterpolator(q33Var);
            uc5 uc5Var = this.H;
            if (uc5Var != null) {
                qc5 qc5Var = uc5Var.a;
                ValueAnimator valueAnimator2 = this.N0;
                if (qc5Var.I) {
                    qc5Var.K.add(valueAnimator2);
                } else {
                    valueAnimator2.start();
                }
            } else {
                this.N0.start();
            }
            this.h = System.currentTimeMillis();
        }
        this.L0 = false;
    }

    public final boolean c() {
        return (this.f || System.currentTimeMillis() - this.h <= 2000 || this.K0 || this.x0) ? false : true;
    }

    public final void d() {
        uc5 uc5Var = this.H;
        if (uc5Var != null) {
            if (uc5Var.r0 || uc5Var.s0 != 0.0f) {
                uc5Var.r0 = false;
                uc5Var.s0 = 0.0f;
                uc5Var.a.invalidate();
                uc5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uc5 uc5Var;
        uc5 uc5Var2;
        uc5 uc5Var3;
        UndoView[] undoViewArr;
        if (vb5.u5) {
            this.W = true;
            super.dispatchDraw(canvas);
            this.W = false;
        }
        this.a0 = true;
        super.dispatchDraw(canvas);
        this.a0 = false;
        if (this.I != null || this.H != null) {
            mx mxVar = this.J;
            float y = mxVar.getY() - getTop();
            float measuredHeight = (mxVar.getMeasuredHeight() + y) - mxVar.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = vb5.u5;
            if (!z && (uc5Var = this.H) != null && !uc5Var.S && uc5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            uc5 uc5Var4 = this.I;
            if (uc5Var4 != null && uc5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            uc5 uc5Var5 = this.H;
            if (uc5Var5 != null && uc5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = pm.P;
                    rectF.set(this.H.getX(), this.H.getY(), this.H.getX() + this.H.getMeasuredWidth(), this.H.getY() + this.H.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.H.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.K0 || this.N0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((vb5.t5 || vb5.u5) ? 0 : pm.M(90.0f)));
                }
                canvas.translate(this.H.getX(), this.H.getY());
                uc5 uc5Var6 = this.H;
                float f3 = this.M0;
                if (uc5Var6.r0 != z2 || uc5Var6.s0 != f3) {
                    uc5Var6.r0 = z2;
                    uc5Var6.s0 = f3;
                    uc5Var6.a.invalidate();
                    uc5Var6.invalidate();
                }
                this.H.i(this.C0, this.y0, this.z0, this.v0, this.w0, this.D0 || this.F0 != null);
                this.H.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i = 0; i < 2; i++) {
            UndoView[] undoViewArr2 = this.O0;
            if (undoViewArr2[i].getVisibility() == 0) {
                canvas.save();
                float f4 = vb5.t5 ? 0.0f : (1.0f - this.d0) * (-pm.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (vb5.t5 ? 0 : pm.M(90.0f))) + f4) - pm.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i].getX() - pm.M(8.0f), undoViewArr2[i].getY() - pm.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - pm.M(8.0f), ((undoViewArr2[i].getY() - (vb5.t5 ? 0 : pm.M(90.0f))) + f4) - pm.M(26.0f));
                }
                if (undoViewArr2[i].getAlpha() != 1.0f) {
                    undoViewArr = undoViewArr2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, undoViewArr2[i].getMeasuredWidth(), undoViewArr2[i].getMeasuredHeight(), (int) (undoViewArr2[i].getAlpha() * 255.0f), 31);
                } else {
                    undoViewArr = undoViewArr2;
                    canvas.save();
                }
                canvas.scale(undoViewArr[i].getScaleX(), undoViewArr[i].getScaleY(), undoViewArr[i].getMeasuredWidth() / 2.0f, undoViewArr[i].getMeasuredHeight() / 2.0f);
                undoViewArr[i].draw(canvas);
                canvas.restore();
                canvas.restore();
            }
        }
        float f5 = (1.0f - this.d0) * this.c;
        ValueAnimator valueAnimator = this.R0;
        GradientDrawable gradientDrawable = this.e0;
        GradientDrawable gradientDrawable2 = this.f0;
        if (valueAnimator == null || (uc5Var2 = this.I) == null || (uc5Var3 = this.H) == null) {
            uc5 uc5Var7 = this.H;
            float f6 = 255.0f * f5;
            if (uc5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - uc5Var7.d0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = uc5Var2.c0;
            boolean z4 = uc5Var3.c0;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - uc5Var3.getAlpha() : uc5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.o0.setAlpha(f5);
        jc2 jc2Var = this.m0;
        e7 e7Var = this.p0;
        ImageView imageView = this.w;
        if (jc2Var == null || !jc2Var.b.rtmp_stream) {
            e7Var.setAlpha(f5);
            e7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (vb5.t5) {
                imageView.setTranslationX((1.0f - this.d0) * (-pm.M(72.0f)));
            } else {
                imageView.setTranslationX(0.0f);
            }
        }
        int measuredWidth = getMeasuredWidth();
        TextView textView = this.h0;
        float measuredWidth2 = measuredWidth - textView.getMeasuredWidth();
        int measuredWidth3 = getMeasuredWidth();
        TextView textView2 = this.i0;
        float measuredWidth4 = measuredWidth3 - textView2.getMeasuredWidth();
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - pm.M(1.0f);
        i33 i33Var = this.g0;
        float f7 = i33Var.g;
        float A = (vd4.A(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - pm.M(21.0f)) - (vb5.u5 ? pm.M(328.0f) : vb5.t5 ? pm.M(180.0f) : 0);
        textView.setTranslationX(A);
        textView2.setTranslationX(A);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        c91 c91Var = this.j0;
        c91Var.setTranslationX(A - pm.M(36.0f));
        c91Var.setTranslationY((a.getCurrentActionBarHeight() - c91Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(A - pm.M(44.0f));
        textView.setAlpha((1.0f - i33Var.g) * f5);
        textView2.setAlpha(i33Var.g * f5);
        c91Var.setAlpha(f5);
        float f8 = this.S;
        ey9 ey9Var = this.M;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.S = f9;
            if (f9 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            ey9Var.invalidate();
        }
        boolean z5 = this.P;
        float f10 = this.R;
        if (z5) {
            if (f10 != 1.0f) {
                float f11 = f10 + 0.10666667f;
                this.R = f11;
                if (f11 > 1.0f) {
                    this.R = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f10 != 0.0f) {
            float f12 = f10 - 0.10666667f;
            this.R = f12;
            if (f12 < 0.0f) {
                this.R = 0.0f;
            } else {
                invalidate();
            }
        }
        if (vb5.t5) {
            ey9Var.setTranslationY(pm.M(16.0f));
        } else {
            ey9Var.setTranslationY((pm.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + pm.M(8.0f));
        }
        ey9Var.setAlpha(this.R * this.c);
        ey9Var.setScaleX((this.R * 0.5f) + 0.5f);
        ey9Var.setScaleY((this.R * 0.5f) + 0.5f);
        if (vb5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        pv pvVar = this.K;
        if (pvVar.getVisibility() == 0) {
            for (int i3 = 0; i3 < pvVar.getChildCount(); i3++) {
                zb5 zb5Var = (zb5) pvVar.getChildAt(i3);
                if (zb5Var.getVisibility() == 0 && zb5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(pvVar.getX() + zb5Var.getX(), pvVar.getY() + zb5Var.getY());
                    canvas.scale(zb5Var.getScaleX(), zb5Var.getScaleY(), zb5Var.getMeasuredWidth() / 2.0f, zb5Var.getMeasuredHeight() / 2.0f);
                    zb5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.a0;
        mx mxVar = this.J;
        if (!z) {
            UndoView[] undoViewArr = this.O0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof uc5) {
                    uc5 uc5Var = (uc5) view;
                    if (uc5Var != this.H && uc5Var != this.I && !this.b0 && !uc5Var.B0) {
                        if (uc5Var.c == null) {
                            if (!vb5.u5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = mxVar.getY() - getTop();
                        float measuredHeight = (mxVar.getMeasuredHeight() + y) - mxVar.getTranslationY();
                        float f = this.c;
                        if (uc5Var.d == null) {
                            f = 0.0f;
                        }
                        canvas.save();
                        float f2 = 1.0f - f;
                        canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
                        boolean drawChild2 = super.drawChild(canvas, view, j);
                        canvas.restore();
                        return drawChild2;
                    }
                } else if (!this.W) {
                    return super.drawChild(canvas, view, j);
                }
            }
        } else if ((view instanceof uc5) && ((uc5) view).B0) {
            float y2 = mxVar.getY() - getTop();
            float measuredHeight2 = (mxVar.getMeasuredHeight() + y2) - mxVar.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(uc5 uc5Var) {
        this.L.remove(uc5Var);
        long G1 = n57.G1(uc5Var.x.a.peer);
        this.x.put(G1, r2.get(G1, 0) - 1);
    }

    public final void f() {
        nd5 nd5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            nd5Var = this;
            ofFloat.addUpdateListener(new ut4(nd5Var, this.C0, this.v0, this.w0, (byte) 1));
            nd5Var.F0.addListener(new md5(nd5Var, (byte) 2));
            nd5Var.F0.setDuration(350L);
            nd5Var.F0.setInterpolator(q33.f);
            nd5Var.F0.start();
            nd5Var.h = System.currentTimeMillis();
        } else {
            nd5Var = this;
        }
        nd5Var.E0 = false;
        nd5Var.x0 = false;
    }

    public abstract void g(boolean z);

    public UndoView getUndoView() {
        UndoView[] undoViewArr = this.O0;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(true, 2);
            removeView(undoViewArr[0]);
            addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(kc2 kc2Var) {
        long G1;
        uc5 uc5Var;
        uc5 uc5Var2;
        qc5 qc5Var;
        bc5 bc5Var;
        zb5 zb5Var;
        bc5 bc5Var2;
        kc2 kc2Var2;
        kc2 kc2Var3 = this.e;
        if (kc2Var == null) {
            if (kc2Var3 == null) {
                return;
            } else {
                G1 = 0;
            }
        } else if (kc2Var.equals(kc2Var3)) {
            return;
        } else {
            G1 = n57.G1(kc2Var.a.peer);
        }
        uc5 uc5Var3 = this.H;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (uc5Var3 != null) {
            ArrayList arrayList = uc5Var3.p0;
            for (int i = 0; i < arrayList.size(); i++) {
                ((Runnable) arrayList.get(i)).run();
            }
            arrayList.clear();
        }
        ValueAnimator valueAnimator = this.R0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (kc2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(kc2Var2.a, false, kc2Var2.b);
        }
        this.e = kc2Var;
        byte b = 1;
        if (sharedInstance != null && kc2Var != null) {
            sharedInstance.requestFullScreen(kc2Var.a, true, kc2Var.b);
        }
        this.d = G1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        d51 d51Var = this.o0;
        vb5 vb5Var = this.n0;
        if (kc2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                uc5 uc5Var4 = this.H;
                if (uc5Var4.c != null || uc5Var4.d != null || uc5Var4.e != null) {
                    kc2 kc2Var4 = uc5Var4.x;
                    if (jc2.E(kc2Var4.a, kc2Var4.b, this.m0)) {
                        this.H.h(false, true);
                    }
                }
                this.H.b(true);
                bc5 bc5Var3 = this.H.c;
                if (bc5Var3 != null) {
                    bc5Var3.setRenderer(null);
                }
                zb5 zb5Var2 = this.H.d;
                if (zb5Var2 != null) {
                    zb5Var2.setRenderer(null);
                }
                bc5 bc5Var4 = this.H.e;
                if (bc5Var4 != null) {
                    bc5Var4.setRenderer(null);
                }
                uc5 uc5Var5 = this.H;
                uc5Var5.animate().alpha(0.0f).setListener(new ld5(this, uc5Var5, b2)).setDuration(350L).start();
            }
            d51Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 >= arrayList2.size()) {
                    uc5Var = null;
                    break;
                } else {
                    if (((uc5) arrayList2.get(i2)).x.equals(kc2Var)) {
                        uc5Var = (uc5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            i33 i33Var = this.g0;
            if (uc5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    i33Var.a(false, false);
                    this.H.b(false);
                    uc5Var.b(false);
                    if (!this.Q0) {
                        uc5 uc5Var6 = this.H;
                        if (uc5Var6.c != null || uc5Var6.d != null || uc5Var6.e != null) {
                            uc5Var2 = new uc5(this, this.m0, vb5Var);
                            uc5 uc5Var7 = this.H;
                            bc5 bc5Var5 = uc5Var7.c;
                            zb5 zb5Var3 = uc5Var7.d;
                            bc5 bc5Var6 = uc5Var7.e;
                            uc5Var2.c = bc5Var5;
                            uc5Var2.d = zb5Var3;
                            uc5Var2.e = bc5Var6;
                            uc5Var2.g(this.b, false);
                            uc5Var2.j(false);
                            bc5 bc5Var7 = this.H.c;
                            if (bc5Var7 != null) {
                                bc5Var7.setRenderer(uc5Var2);
                            }
                            zb5 zb5Var4 = this.H.d;
                            if (zb5Var4 != null) {
                                zb5Var4.setRenderer(uc5Var2);
                            }
                            bc5 bc5Var8 = this.H.e;
                            if (bc5Var8 != null) {
                                bc5Var8.setRenderer(uc5Var2);
                            }
                            uc5 uc5Var8 = new uc5(this, this.m0, vb5Var);
                            uc5Var8.x = uc5Var.x;
                            bc5 bc5Var9 = uc5Var.c;
                            zb5 zb5Var5 = uc5Var.d;
                            bc5 bc5Var10 = uc5Var.e;
                            uc5Var8.c = bc5Var9;
                            uc5Var8.d = zb5Var5;
                            uc5Var8.e = bc5Var10;
                            uc5Var8.g(this.b, false);
                            uc5Var8.j(false);
                            qc5Var = uc5Var8.a;
                            qc5Var.d.setAlpha(1.0f);
                            qc5Var.e.setAlpha(1.0f);
                            bc5Var = uc5Var.c;
                            if (bc5Var != null) {
                                bc5Var.setRenderer(uc5Var8);
                            }
                            zb5Var = uc5Var.d;
                            if (zb5Var != null) {
                                zb5Var.setRenderer(uc5Var8);
                            }
                            bc5Var2 = uc5Var.e;
                            if (bc5Var2 != null) {
                                bc5Var2.setRenderer(uc5Var8);
                            }
                            uc5Var8.I = true;
                            uc5Var8.setAlpha(0.0f);
                            this.I = this.H;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(uc5Var8, (Property<uc5, Float>) property, 0.0f, 1.0f);
                            this.R0 = ofFloat;
                            ofFloat.addListener(new k8(this, uc5Var8, uc5Var, (byte) 8));
                            if (uc5Var2 != null) {
                                uc5Var2.setAlpha(0.0f);
                                uc5Var2.setScaleX(0.5f);
                                uc5Var2.setScaleY(0.5f);
                                uc5Var2.I = true;
                            }
                            pf4 pf4Var = new pf4((Object) this, (Object) uc5Var, (Object) uc5Var2, (byte) 23);
                            if (qc5Var.d.c.S) {
                                pm.i3(pf4Var, 250L);
                                uc5Var8.p0.add(pf4Var);
                            } else {
                                pf4Var.run();
                            }
                            d();
                            this.H = uc5Var8;
                            uc5Var8.h(true, false);
                            j();
                        }
                    }
                    uc5Var2 = null;
                    uc5 uc5Var82 = new uc5(this, this.m0, vb5Var);
                    uc5Var82.x = uc5Var.x;
                    bc5 bc5Var92 = uc5Var.c;
                    zb5 zb5Var52 = uc5Var.d;
                    bc5 bc5Var102 = uc5Var.e;
                    uc5Var82.c = bc5Var92;
                    uc5Var82.d = zb5Var52;
                    uc5Var82.e = bc5Var102;
                    uc5Var82.g(this.b, false);
                    uc5Var82.j(false);
                    qc5Var = uc5Var82.a;
                    qc5Var.d.setAlpha(1.0f);
                    qc5Var.e.setAlpha(1.0f);
                    bc5Var = uc5Var.c;
                    if (bc5Var != null) {
                    }
                    zb5Var = uc5Var.d;
                    if (zb5Var != null) {
                    }
                    bc5Var2 = uc5Var.e;
                    if (bc5Var2 != null) {
                    }
                    uc5Var82.I = true;
                    uc5Var82.setAlpha(0.0f);
                    this.I = this.H;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(uc5Var82, (Property<uc5, Float>) property, 0.0f, 1.0f);
                    this.R0 = ofFloat2;
                    ofFloat2.addListener(new k8(this, uc5Var82, uc5Var, (byte) 8));
                    if (uc5Var2 != null) {
                    }
                    pf4 pf4Var2 = new pf4((Object) this, (Object) uc5Var, (Object) uc5Var2, (byte) 23);
                    if (qc5Var.d.c.S) {
                    }
                    d();
                    this.H = uc5Var82;
                    uc5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.H = uc5Var;
                    uc5Var.h(true, true);
                    invalidate();
                    i33Var.a(this.f, false);
                }
            } else if (this.b) {
                uc5 uc5Var9 = this.H;
                if (uc5Var9.c == null) {
                    if (!((uc5Var9.d != null) | (uc5Var9.e != null))) {
                        uc5Var9.b(true);
                        uc5 uc5Var10 = new uc5(this, this.m0, vb5Var);
                        uc5Var10.x = kc2Var;
                        uc5Var10.g(this.b, false);
                        uc5Var10.h(true, false);
                        uc5Var10.I = true;
                        uc5Var10.setAlpha(0.0f);
                        this.I = this.H;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.R0 = ofFloat3;
                        ofFloat3.addUpdateListener(new tl(this, uc5Var10, (byte) 19));
                        this.R0.addListener(new ld5(this, uc5Var10, objArr2 == true ? 1 : 0));
                        this.R0.start();
                        d();
                        this.H = uc5Var10;
                        uc5Var10.h(true, false);
                        this.H.j(false);
                        j();
                    }
                }
                uc5Var9.b(false);
                uc5 uc5Var11 = new uc5(this, this.m0, vb5Var);
                uc5 uc5Var12 = this.H;
                bc5 bc5Var11 = uc5Var12.c;
                zb5 zb5Var6 = uc5Var12.d;
                bc5 bc5Var12 = uc5Var12.e;
                uc5Var11.c = bc5Var11;
                uc5Var11.d = zb5Var6;
                uc5Var11.e = bc5Var12;
                uc5Var11.g(this.b, false);
                uc5Var11.j(false);
                bc5 bc5Var13 = this.H.c;
                if (bc5Var13 != null) {
                    bc5Var13.setRenderer(uc5Var11);
                }
                zb5 zb5Var7 = this.H.d;
                if (zb5Var7 != null) {
                    zb5Var7.setRenderer(uc5Var11);
                }
                bc5 bc5Var14 = this.H.e;
                if (bc5Var14 != null) {
                    bc5Var14.setRenderer(uc5Var11);
                }
                uc5Var11.setAlpha(0.0f);
                uc5Var11.setScaleX(0.5f);
                uc5Var11.setScaleY(0.5f);
                uc5Var11.I = true;
                f65 f65Var = new f65(this, uc5Var11, (byte) 7);
                if (uc5Var11.a.d.c.S) {
                    f65Var.run();
                } else {
                    pm.i3(f65Var, 250L);
                    uc5Var11.p0.add(f65Var);
                }
                uc5 uc5Var102 = new uc5(this, this.m0, vb5Var);
                uc5Var102.x = kc2Var;
                uc5Var102.g(this.b, false);
                uc5Var102.h(true, false);
                uc5Var102.I = true;
                uc5Var102.setAlpha(0.0f);
                this.I = this.H;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.R0 = ofFloat32;
                ofFloat32.addUpdateListener(new tl(this, uc5Var102, (byte) 19));
                this.R0.addListener(new ld5(this, uc5Var102, objArr2 == true ? 1 : 0));
                this.R0.start();
                d();
                this.H = uc5Var102;
                uc5Var102.h(true, false);
                this.H.j(false);
                j();
            } else {
                this.b = true;
                d();
                uc5 uc5Var13 = new uc5(this, this.m0, vb5Var);
                this.H = uc5Var13;
                uc5Var13.x = kc2Var;
                uc5Var13.g(this.b, false);
                this.H.h(true, false);
                this.H.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.H, (Property<uc5, Float>) property, 0.0f, 1.0f);
                this.R0 = ofFloat4;
                ofFloat4.addListener(new md5(this, objArr == true ? 1 : 0));
                this.R0.start();
                invalidate();
                i33Var.a(this.f, false);
            }
            d51Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                d51Var.setVisibility(0);
                this.p0.setVisibility(0);
                this.i0.setVisibility(0);
                this.j0.setVisibility(0);
            } else {
                setUiVisible(true);
                if (this.k0) {
                    this.k0 = false;
                    pm.r(this.l0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new kd5(this, b));
            uc5 uc5Var14 = this.H;
            uc5Var14.r = true;
            int i3 = vb5Var.a;
            this.P0 = this.K0;
            this.y.d();
            this.r.addListener(new ld5(this, uc5Var14, b));
            this.r.setInterpolator(q33.f);
            this.r.setDuration(350L);
            qc5 qc5Var2 = this.H.a;
            ValueAnimator valueAnimator4 = this.r;
            if (qc5Var2.I) {
                qc5Var2.K.add(valueAnimator4);
            } else {
                valueAnimator4.start();
            }
        }
        b(this.e == null);
    }

    public final void i(pwb pwbVar, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i >= arrayList.size()) {
                return;
            }
            if (n57.G1(((uc5) arrayList.get(i)).x.a.peer) == n57.G1(pwbVar.peer)) {
                ((uc5) arrayList.get(i)).setAmplitude(f);
            }
            i++;
        }
    }

    public abstract void j();

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = vb5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = pm.M(328.0f);
        } else if (vb5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = pm.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.r0.setVisibility((!vb5.t5 || vb5.u5) ? 8 : 0);
        c91 c91Var = this.j0;
        c91Var.getLayoutParams().height = pm.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        c91Var.getLayoutParams().width = pm.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.M.getLayoutParams()).rightMargin = vb5.t5 ? pm.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.O0[i3].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams.rightMargin = pm.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = vb5.t5 ? pm.M(180.0f) : 0;
            }
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x04ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x024d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2 = this.L0;
        vb5 vb5Var = this.n0;
        if ((z2 || this.K0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.L0 = false;
            if (this.K0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.M0) <= pm.M(120.0f)) {
                    b(false);
                } else {
                    vb5Var.R0(null);
                }
            }
            invalidate();
        }
        if (!this.b || (!(this.L0 || this.K0 || this.H0 || this.E0 || this.x0 || this.D0 || motionEvent.getActionMasked() == 0) || this.H == null)) {
            f();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.L0 = false;
            this.K0 = false;
            this.E0 = false;
            this.x0 = false;
            this.D0 = false;
        }
        if (motionEvent.getActionMasked() == 0 && this.N0 != null) {
            this.L0 = false;
            this.K0 = true;
            this.J0 = motionEvent.getY() - this.M0;
            this.N0.removeAllListeners();
            this.N0.cancel();
            this.N0 = null;
        } else if (this.N0 != null) {
            f();
            return false;
        }
        uc5 uc5Var = this.H;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        fy0 fy0Var = uc5Var.R;
        Rect rect = uc5Var.C0;
        fy0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.K0) {
                RectF rectF = pm.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.H.getMeasuredWidth() + ((vb5.t5 && this.c0) ? -pm.M(90.0f) : 0), this.H.getMeasuredHeight() + ((vb5.t5 || !this.c0) ? 0 : -pm.M(90.0f)));
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.G0 = System.currentTimeMillis();
                    this.H0 = true;
                    this.L0 = true;
                    this.I0 = motionEvent.getX();
                    this.J0 = motionEvent.getY();
                }
            } else if ((this.L0 || this.K0 || this.H0) && motionEvent.getActionMasked() == 2) {
                float abs = Math.abs(this.I0 - motionEvent.getX());
                float f = this.a;
                if (abs > f || Math.abs(this.J0 - motionEvent.getY()) > f) {
                    this.H0 = false;
                }
                if (this.L0 && !this.D0 && Math.abs(this.J0 - motionEvent.getY()) > (r8 << 1)) {
                    this.J0 = motionEvent.getY();
                    this.L0 = false;
                    this.K0 = true;
                } else if (this.K0) {
                    this.M0 = motionEvent.getY() - this.J0;
                    invalidate();
                }
                if (this.L0 && Math.abs(this.I0 - motionEvent.getX()) > (r8 << 2)) {
                    this.L0 = false;
                }
            }
            if (this.H0 && motionEvent.getActionMasked() == 1 && System.currentTimeMillis() - this.G0 < 200) {
                this.H0 = false;
                if (this.P) {
                    RectF rectF2 = pm.P;
                    ey9 ey9Var = this.M;
                    rectF2.set(ey9Var.getX(), ey9Var.getY(), ey9Var.getX() + ey9Var.getWidth(), ey9Var.getY() + ey9Var.getHeight());
                    if (this.m0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.m0.f.size(); i++) {
                            if (this.Q == n57.G1(((kc2) this.m0.f.get(i)).a.peer)) {
                                vb5Var.R0((kc2) this.m0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            vb5Var.R0(new kc2((pwb) this.m0.d.f(this.Q), false));
                            z = true;
                        }
                        if (!z) {
                            setUiVisible(!this.c0);
                        }
                        this.M0 = 0.0f;
                        invalidate();
                    }
                }
                z = false;
                if (!z) {
                }
                this.M0 = 0.0f;
                invalidate();
            }
            if (!this.H.c0 || this.K0) {
                f();
                if (this.H0 || this.K0 || this.L0) {
                    return true;
                }
            } else {
                if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                    if (motionEvent.getActionMasked() == 0) {
                        evf evfVar = this.H.a.d;
                        RectF rectF3 = pm.P;
                        rectF3.set(evfVar.getX(), evfVar.getY(), evfVar.getX() + evfVar.getMeasuredWidth(), evfVar.getY() + evfVar.getMeasuredHeight());
                        rectF3.inset(((evfVar.getMeasuredHeight() * this.H.a.a0) - evfVar.getMeasuredHeight()) / 2.0f, ((evfVar.getMeasuredWidth() * this.H.a.a0) - evfVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = vb5.t5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.H.getMeasuredWidth() - pm.M(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.H.getMeasuredHeight() - pm.M(90.0f));
                        }
                        boolean contains = rectF3.contains(motionEvent.getX(), motionEvent.getY());
                        this.E0 = contains;
                        if (!contains) {
                            f();
                            return this.L0;
                        }
                    }
                    if (!this.x0 && motionEvent.getPointerCount() == 2) {
                        this.u0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                        float x2 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                        this.y0 = x2;
                        this.s0 = x2;
                        float y2 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                        this.z0 = y2;
                        this.t0 = y2;
                        this.C0 = 1.0f;
                        this.A0 = motionEvent.getPointerId(0);
                        this.B0 = motionEvent.getPointerId(1);
                        this.x0 = true;
                    }
                } else if (motionEvent.getActionMasked() == 2 && this.x0) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < motionEvent.getPointerCount(); i4++) {
                        if (this.A0 == motionEvent.getPointerId(i4)) {
                            i2 = i4;
                        }
                        if (this.B0 == motionEvent.getPointerId(i4)) {
                            i3 = i4;
                        }
                    }
                    if (i2 == -1 || i3 == -1) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        f();
                        return this.L0;
                    }
                    float hypot = ((float) Math.hypot(motionEvent.getX(i3) - motionEvent.getX(i2), motionEvent.getY(i3) - motionEvent.getY(i2))) / this.u0;
                    this.C0 = hypot;
                    if (hypot > 1.005f && !this.D0) {
                        this.u0 = (float) Math.hypot(motionEvent.getX(i3) - motionEvent.getX(i2), motionEvent.getY(i3) - motionEvent.getY(i2));
                        float x3 = (motionEvent.getX(i3) + motionEvent.getX(i2)) / 2.0f;
                        this.y0 = x3;
                        this.s0 = x3;
                        float y3 = (motionEvent.getY(i3) + motionEvent.getY(i2)) / 2.0f;
                        this.z0 = y3;
                        this.t0 = y3;
                        this.C0 = 1.0f;
                        this.v0 = 0.0f;
                        this.w0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.D0 = true;
                        this.x0 = true;
                    }
                    float x4 = (motionEvent.getX(i3) + motionEvent.getX(i2)) / 2.0f;
                    float y4 = (motionEvent.getY(i3) + motionEvent.getY(i2)) / 2.0f;
                    float f3 = this.s0 - x4;
                    float f4 = this.t0 - y4;
                    float f5 = -f3;
                    float f6 = this.C0;
                    this.v0 = f5 / f6;
                    this.w0 = (-f4) / f6;
                    invalidate();
                } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((this.A0 == motionEvent.getPointerId(0) && this.B0 == motionEvent.getPointerId(1)) || (this.A0 == motionEvent.getPointerId(1) && this.B0 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    f();
                }
                if (this.E0 || this.H0 || this.L0) {
                }
            }
        }
        return false;
    }

    public void setGroupCall(jc2 jc2Var) {
        this.m0 = jc2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            d51 d51Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d51Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? pm.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -pm.M(8.0f) : 0;
            if (this.Q0) {
                d51Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            ye0 ye0Var = new ye0(false);
            ye0Var.a(-1);
            d51Var.setImageDrawable(ye0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            uc5 uc5Var = this.H;
            if (uc5Var != null) {
                uc5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        ce0 ce0Var;
        boolean z2;
        int i;
        long j;
        jlb O0;
        w8d w8dVar;
        if (!this.b || this.Q0 || this.e == null || this.r != null || this.m0 == null) {
            if (this.P) {
                this.P = false;
                this.R = 0.0f;
                return;
            }
            return;
        }
        int i2 = this.n0.a;
        long j2 = 500;
        if (System.currentTimeMillis() - this.S0 < 500) {
            if (this.T0 == null) {
                c55 c55Var = new c55(this, (byte) 14);
                this.T0 = c55Var;
                pm.i3(c55Var, (System.currentTimeMillis() - this.S0) + 50);
                return;
            }
            return;
        }
        this.S0 = System.currentTimeMillis();
        int i3 = 0;
        int i4 = 0;
        SpannableStringBuilder spannableStringBuilder = null;
        while (true) {
            int m = this.m0.P.m();
            ce0Var = this.N;
            if (i3 >= m) {
                break;
            }
            pwb pwbVar = (pwb) this.m0.P.f(this.m0.P.j(i3));
            if (pwbVar.self || pwbVar.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (n57.G1(this.e.a.peer) == n57.G1(pwbVar.peer)) {
                    i = i3;
                } else {
                    long G1 = n57.G1(pwbVar.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - pwbVar.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.Q = n57.G1(pwbVar.peer);
                        }
                        if (i4 < 3) {
                            if (G1 > 0) {
                                w8dVar = rd7.w1(i2).b2(Long.valueOf(G1));
                                O0 = null;
                            } else {
                                O0 = rd7.w1(i2).O0(Long.valueOf(G1));
                                w8dVar = null;
                            }
                            if (w8dVar != null || O0 != null) {
                                ce0Var.b(i4, i2, pwbVar);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (w8dVar != null) {
                                    spannableStringBuilder.append(hif.k(w8dVar, true), new wef(pm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(O0.title, new wef(pm.o()), 0);
                                }
                            }
                        }
                        i4++;
                        if (i4 == 3) {
                            break;
                        }
                    }
                }
            }
            i3 = i + 1;
            j2 = j;
        }
        boolean z3 = i4 != 0;
        boolean z4 = this.P;
        TextView textView = this.O;
        if (!z4 && z3) {
            z2 = false;
        } else {
            if (!z3 && z4) {
                this.P = z3;
                invalidate();
                return;
            }
            if (z4 && z3) {
                ey9 ey9Var = this.M;
                this.T = ey9Var.getLeft();
                this.V = ey9Var.getRight();
                this.U = textView.getLeft();
                this.S = 0.0f;
            }
            z2 = z;
        }
        if (!z3) {
            this.P = z3;
            invalidate();
            return;
        }
        String J0 = md6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? pm.M(40.0f) : i4 == 2 ? pm.M(64.0f) : pm.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = pm.M(16.0f);
        this.P = z3;
        invalidate();
        while (i4 < 3) {
            ce0Var.b(i4, i2, null);
            i4++;
        }
        ce0Var.a(z2);
    }
}
