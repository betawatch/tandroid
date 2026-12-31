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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class jf5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public qe5 H;
    public boolean H0;
    public qe5 I;
    public float I0;
    public final mx J;
    public float J0;
    public final pv K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final o2a M;
    public float M0;
    public final de0 N;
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
    public u65 T0;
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
    public fd2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final l43 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final i91 j0;
    public boolean k0;
    public final bt3 l0;
    public ed2 m0;
    public float n;
    public final rd5 n0;
    public final j51 o0;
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
    public jf5(LaunchActivity launchActivity, mx mxVar, pv pvVar, ArrayList arrayList, ed2 ed2Var, rd5 rd5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new ep((int[]) null);
        this.S = 1.0f;
        final byte b = 1;
        this.c0 = true;
        final dc5 dc5Var = (dc5) this;
        this.l0 = new bt3(dc5Var, (byte) 18);
        this.C0 = 1.0f;
        this.O0 = new UndoView[2];
        this.J = mxVar;
        this.K = pvVar;
        this.L = arrayList;
        this.m0 = ed2Var;
        this.n0 = rd5Var;
        j51 j51Var = new j51((Context) launchActivity, (byte) 2);
        this.o0 = j51Var;
        ze0 ze0Var = new ze0(false);
        ze0Var.a(-1);
        j51Var.setImageDrawable(ze0Var);
        j51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        j51Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        j51Var.setBackground(ave.d0(en2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, en2.p(-16777216, ws7.y1)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, g2i.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, en2.p(-16777216, ws7.y1)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, g2i.e(ws7.p2, -1, 5));
        addView(j51Var, g2i.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        j51Var.setOnClickListener(new View.OnClickListener() { // from class: ff5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = objArr;
                dc5 dc5Var2 = dc5Var;
                switch (b2) {
                    case 0:
                        dc5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (dc5Var2.b) {
                            boolean z = !dc5Var2.f;
                            dc5Var2.f = z;
                            dc5Var2.g0.a(z, true);
                            dc5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        e7 e7Var = new e7((byte) 3, launchActivity, dc5Var);
        this.p0 = e7Var;
        int M = pm.M(20.0f);
        int p = en2.p(-1, 100);
        rq9 h0 = ave.h0(M, M, M, M, 0, p, p);
        i91 i91Var = new i91((Object) dc5Var, (Context) launchActivity, (Object) h0, (byte) 8);
        this.j0 = i91Var;
        i91Var.setOnClickListener(new View.OnClickListener() { // from class: ff5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                dc5 dc5Var2 = dc5Var;
                switch (b2) {
                    case 0:
                        dc5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (dc5Var2.b) {
                            boolean z = !dc5Var2.f;
                            dc5Var2.f = z;
                            dc5Var2.g0.a(z, true);
                            dc5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        h0.setCallback(i91Var);
        addView(i91Var);
        l43 l43Var = new l43(launchActivity, R.drawable.msg_pin_filled);
        this.g0 = l43Var;
        float f = -pm.M(1.0f);
        float M2 = pm.M(2.0f);
        float M3 = pm.M(1.0f);
        l43Var.i = f;
        l43Var.j = M2;
        l43Var.k = M3;
        l43Var.invalidateSelf();
        e7Var.setImageDrawable(l43Var);
        e7Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        addView(e7Var, g2i.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131752542, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(rf6.M0(2131752541, null));
        addView(textView, g2i.e(-2, -2, 51));
        addView(textView2, g2i.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(rf6.M0(2131754803, null));
        int M4 = pm.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(ave.d0(en2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new ug3(dc5Var, rd5Var, (byte) 27));
        addView(imageView, g2i.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        o2a o2aVar = new o2a(dc5Var, launchActivity, ave.Z(pm.M(18.0f), en2.p(ave.v0(null, ave.ch, false), ws7.h3)), (byte) 21);
        this.M = o2aVar;
        de0 de0Var = new de0(launchActivity, true);
        this.N = de0Var;
        de0Var.setStyle(10);
        o2aVar.setClipChildren(false);
        o2aVar.setClipToPadding(false);
        o2aVar.addView(de0Var, g2i.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        o2aVar.addView(textView3, g2i.e(-2, -2, 16));
        addView(o2aVar, g2i.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new rs1((byte) 3, launchActivity, dc5Var);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(pm.M(10.0f));
            addView(this.O0[i], g2i.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(rd5.u5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            rd5 rd5Var = ((dc5) this).U0;
            if (rd5Var.S3 != null) {
                rd5Var.n5.a(!r1.c0, true);
            }
            bt3 bt3Var = this.l0;
            if (!z || !this.b) {
                this.k0 = false;
                pm.r(bt3Var);
            } else if (!this.k0) {
                this.k0 = true;
                pm.i3(bt3Var, 3000L);
            }
            qe5 qe5Var = this.H;
            if (qe5Var != null) {
                qe5Var.requestLayout();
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
            ofFloat.addUpdateListener(new gf5(this, b));
            this.N0.addListener(new if5(this, b2));
            ValueAnimator valueAnimator = this.N0;
            t43 t43Var = t43.f;
            valueAnimator.setInterpolator(t43Var);
            this.N0.setDuration(z ? 350L : 200L);
            this.N0.setInterpolator(t43Var);
            qe5 qe5Var = this.H;
            if (qe5Var != null) {
                me5 me5Var = qe5Var.a;
                ValueAnimator valueAnimator2 = this.N0;
                if (me5Var.I) {
                    me5Var.K.add(valueAnimator2);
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
        qe5 qe5Var = this.H;
        if (qe5Var != null) {
            if (qe5Var.r0 || qe5Var.s0 != 0.0f) {
                qe5Var.r0 = false;
                qe5Var.s0 = 0.0f;
                qe5Var.a.invalidate();
                qe5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qe5 qe5Var;
        qe5 qe5Var2;
        qe5 qe5Var3;
        UndoView[] undoViewArr;
        if (rd5.u5) {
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
            boolean z = rd5.u5;
            if (!z && (qe5Var = this.H) != null && !qe5Var.S && qe5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            qe5 qe5Var4 = this.I;
            if (qe5Var4 != null && qe5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            qe5 qe5Var5 = this.H;
            if (qe5Var5 != null && qe5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = pm.P;
                    rectF.set(this.H.getX(), this.H.getY(), this.H.getX() + this.H.getMeasuredWidth(), this.H.getY() + this.H.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.H.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.K0 || this.N0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((rd5.t5 || rd5.u5) ? 0 : pm.M(90.0f)));
                }
                canvas.translate(this.H.getX(), this.H.getY());
                qe5 qe5Var6 = this.H;
                float f3 = this.M0;
                if (qe5Var6.r0 != z2 || qe5Var6.s0 != f3) {
                    qe5Var6.r0 = z2;
                    qe5Var6.s0 = f3;
                    qe5Var6.a.invalidate();
                    qe5Var6.invalidate();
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
                float f4 = rd5.t5 ? 0.0f : (1.0f - this.d0) * (-pm.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (rd5.t5 ? 0 : pm.M(90.0f))) + f4) - pm.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i].getX() - pm.M(8.0f), undoViewArr2[i].getY() - pm.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - pm.M(8.0f), ((undoViewArr2[i].getY() - (rd5.t5 ? 0 : pm.M(90.0f))) + f4) - pm.M(26.0f));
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
        if (valueAnimator == null || (qe5Var2 = this.I) == null || (qe5Var3 = this.H) == null) {
            qe5 qe5Var7 = this.H;
            float f6 = 255.0f * f5;
            if (qe5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - qe5Var7.d0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = qe5Var2.c0;
            boolean z4 = qe5Var3.c0;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - qe5Var3.getAlpha() : qe5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.o0.setAlpha(f5);
        ed2 ed2Var = this.m0;
        e7 e7Var = this.p0;
        ImageView imageView = this.w;
        if (ed2Var == null || !ed2Var.b.rtmp_stream) {
            e7Var.setAlpha(f5);
            e7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (rd5.t5) {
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
        l43 l43Var = this.g0;
        float f7 = l43Var.g;
        float A = (of4.A(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - pm.M(21.0f)) - (rd5.u5 ? pm.M(328.0f) : rd5.t5 ? pm.M(180.0f) : 0);
        textView.setTranslationX(A);
        textView2.setTranslationX(A);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        i91 i91Var = this.j0;
        i91Var.setTranslationX(A - pm.M(36.0f));
        i91Var.setTranslationY((a.getCurrentActionBarHeight() - i91Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(A - pm.M(44.0f));
        textView.setAlpha((1.0f - l43Var.g) * f5);
        textView2.setAlpha(l43Var.g * f5);
        i91Var.setAlpha(f5);
        float f8 = this.S;
        o2a o2aVar = this.M;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.S = f9;
            if (f9 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            o2aVar.invalidate();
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
        if (rd5.t5) {
            o2aVar.setTranslationY(pm.M(16.0f));
        } else {
            o2aVar.setTranslationY((pm.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + pm.M(8.0f));
        }
        o2aVar.setAlpha(this.R * this.c);
        o2aVar.setScaleX((this.R * 0.5f) + 0.5f);
        o2aVar.setScaleY((this.R * 0.5f) + 0.5f);
        if (rd5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        pv pvVar = this.K;
        if (pvVar.getVisibility() == 0) {
            for (int i3 = 0; i3 < pvVar.getChildCount(); i3++) {
                vd5 vd5Var = (vd5) pvVar.getChildAt(i3);
                if (vd5Var.getVisibility() == 0 && vd5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(pvVar.getX() + vd5Var.getX(), pvVar.getY() + vd5Var.getY());
                    canvas.scale(vd5Var.getScaleX(), vd5Var.getScaleY(), vd5Var.getMeasuredWidth() / 2.0f, vd5Var.getMeasuredHeight() / 2.0f);
                    vd5Var.c(canvas);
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
                if (view instanceof qe5) {
                    qe5 qe5Var = (qe5) view;
                    if (qe5Var != this.H && qe5Var != this.I && !this.b0 && !qe5Var.B0) {
                        if (qe5Var.c == null) {
                            if (!rd5.u5) {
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
                        if (qe5Var.d == null) {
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
        } else if ((view instanceof qe5) && ((qe5) view).B0) {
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

    public final void e(qe5 qe5Var) {
        this.L.remove(qe5Var);
        long G1 = z77.G1(qe5Var.x.a.peer);
        this.x.put(G1, r2.get(G1, 0) - 1);
    }

    public final void f() {
        jf5 jf5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            jf5Var = this;
            ofFloat.addUpdateListener(new ov4(jf5Var, this.C0, this.v0, this.w0, (byte) 1));
            jf5Var.F0.addListener(new if5(jf5Var, (byte) 2));
            jf5Var.F0.setDuration(350L);
            jf5Var.F0.setInterpolator(t43.f);
            jf5Var.F0.start();
            jf5Var.h = System.currentTimeMillis();
        } else {
            jf5Var = this;
        }
        jf5Var.E0 = false;
        jf5Var.x0 = false;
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
    public final void h(fd2 fd2Var) {
        long G1;
        qe5 qe5Var;
        qe5 qe5Var2;
        me5 me5Var;
        xd5 xd5Var;
        vd5 vd5Var;
        xd5 xd5Var2;
        fd2 fd2Var2;
        fd2 fd2Var3 = this.e;
        if (fd2Var == null) {
            if (fd2Var3 == null) {
                return;
            } else {
                G1 = 0;
            }
        } else if (fd2Var.equals(fd2Var3)) {
            return;
        } else {
            G1 = z77.G1(fd2Var.a.peer);
        }
        qe5 qe5Var3 = this.H;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (qe5Var3 != null) {
            ArrayList arrayList = qe5Var3.p0;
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
        if (sharedInstance != null && (fd2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(fd2Var2.a, false, fd2Var2.b);
        }
        this.e = fd2Var;
        byte b = 1;
        if (sharedInstance != null && fd2Var != null) {
            sharedInstance.requestFullScreen(fd2Var.a, true, fd2Var.b);
        }
        this.d = G1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        j51 j51Var = this.o0;
        rd5 rd5Var = this.n0;
        if (fd2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                qe5 qe5Var4 = this.H;
                if (qe5Var4.c != null || qe5Var4.d != null || qe5Var4.e != null) {
                    fd2 fd2Var4 = qe5Var4.x;
                    if (ed2.E(fd2Var4.a, fd2Var4.b, this.m0)) {
                        this.H.h(false, true);
                    }
                }
                this.H.b(true);
                xd5 xd5Var3 = this.H.c;
                if (xd5Var3 != null) {
                    xd5Var3.setRenderer(null);
                }
                vd5 vd5Var2 = this.H.d;
                if (vd5Var2 != null) {
                    vd5Var2.setRenderer(null);
                }
                xd5 xd5Var4 = this.H.e;
                if (xd5Var4 != null) {
                    xd5Var4.setRenderer(null);
                }
                qe5 qe5Var5 = this.H;
                qe5Var5.animate().alpha(0.0f).setListener(new hf5(this, qe5Var5, b2)).setDuration(350L).start();
            }
            j51Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 >= arrayList2.size()) {
                    qe5Var = null;
                    break;
                } else {
                    if (((qe5) arrayList2.get(i2)).x.equals(fd2Var)) {
                        qe5Var = (qe5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            l43 l43Var = this.g0;
            if (qe5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    l43Var.a(false, false);
                    this.H.b(false);
                    qe5Var.b(false);
                    if (!this.Q0) {
                        qe5 qe5Var6 = this.H;
                        if (qe5Var6.c != null || qe5Var6.d != null || qe5Var6.e != null) {
                            qe5Var2 = new qe5(this, this.m0, rd5Var);
                            qe5 qe5Var7 = this.H;
                            xd5 xd5Var5 = qe5Var7.c;
                            vd5 vd5Var3 = qe5Var7.d;
                            xd5 xd5Var6 = qe5Var7.e;
                            qe5Var2.c = xd5Var5;
                            qe5Var2.d = vd5Var3;
                            qe5Var2.e = xd5Var6;
                            qe5Var2.g(this.b, false);
                            qe5Var2.j(false);
                            xd5 xd5Var7 = this.H.c;
                            if (xd5Var7 != null) {
                                xd5Var7.setRenderer(qe5Var2);
                            }
                            vd5 vd5Var4 = this.H.d;
                            if (vd5Var4 != null) {
                                vd5Var4.setRenderer(qe5Var2);
                            }
                            xd5 xd5Var8 = this.H.e;
                            if (xd5Var8 != null) {
                                xd5Var8.setRenderer(qe5Var2);
                            }
                            qe5 qe5Var8 = new qe5(this, this.m0, rd5Var);
                            qe5Var8.x = qe5Var.x;
                            xd5 xd5Var9 = qe5Var.c;
                            vd5 vd5Var5 = qe5Var.d;
                            xd5 xd5Var10 = qe5Var.e;
                            qe5Var8.c = xd5Var9;
                            qe5Var8.d = vd5Var5;
                            qe5Var8.e = xd5Var10;
                            qe5Var8.g(this.b, false);
                            qe5Var8.j(false);
                            me5Var = qe5Var8.a;
                            me5Var.d.setAlpha(1.0f);
                            me5Var.e.setAlpha(1.0f);
                            xd5Var = qe5Var.c;
                            if (xd5Var != null) {
                                xd5Var.setRenderer(qe5Var8);
                            }
                            vd5Var = qe5Var.d;
                            if (vd5Var != null) {
                                vd5Var.setRenderer(qe5Var8);
                            }
                            xd5Var2 = qe5Var.e;
                            if (xd5Var2 != null) {
                                xd5Var2.setRenderer(qe5Var8);
                            }
                            qe5Var8.I = true;
                            qe5Var8.setAlpha(0.0f);
                            this.I = this.H;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qe5Var8, (Property<qe5, Float>) property, 0.0f, 1.0f);
                            this.R0 = ofFloat;
                            ofFloat.addListener(new k8(this, qe5Var8, qe5Var, (byte) 8));
                            if (qe5Var2 != null) {
                                qe5Var2.setAlpha(0.0f);
                                qe5Var2.setScaleX(0.5f);
                                qe5Var2.setScaleY(0.5f);
                                qe5Var2.I = true;
                            }
                            ih4 ih4Var = new ih4((Object) this, (Object) qe5Var, (Object) qe5Var2, (byte) 23);
                            if (me5Var.d.c.S) {
                                pm.i3(ih4Var, 250L);
                                qe5Var8.p0.add(ih4Var);
                            } else {
                                ih4Var.run();
                            }
                            d();
                            this.H = qe5Var8;
                            qe5Var8.h(true, false);
                            j();
                        }
                    }
                    qe5Var2 = null;
                    qe5 qe5Var82 = new qe5(this, this.m0, rd5Var);
                    qe5Var82.x = qe5Var.x;
                    xd5 xd5Var92 = qe5Var.c;
                    vd5 vd5Var52 = qe5Var.d;
                    xd5 xd5Var102 = qe5Var.e;
                    qe5Var82.c = xd5Var92;
                    qe5Var82.d = vd5Var52;
                    qe5Var82.e = xd5Var102;
                    qe5Var82.g(this.b, false);
                    qe5Var82.j(false);
                    me5Var = qe5Var82.a;
                    me5Var.d.setAlpha(1.0f);
                    me5Var.e.setAlpha(1.0f);
                    xd5Var = qe5Var.c;
                    if (xd5Var != null) {
                    }
                    vd5Var = qe5Var.d;
                    if (vd5Var != null) {
                    }
                    xd5Var2 = qe5Var.e;
                    if (xd5Var2 != null) {
                    }
                    qe5Var82.I = true;
                    qe5Var82.setAlpha(0.0f);
                    this.I = this.H;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qe5Var82, (Property<qe5, Float>) property, 0.0f, 1.0f);
                    this.R0 = ofFloat2;
                    ofFloat2.addListener(new k8(this, qe5Var82, qe5Var, (byte) 8));
                    if (qe5Var2 != null) {
                    }
                    ih4 ih4Var2 = new ih4((Object) this, (Object) qe5Var, (Object) qe5Var2, (byte) 23);
                    if (me5Var.d.c.S) {
                    }
                    d();
                    this.H = qe5Var82;
                    qe5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.H = qe5Var;
                    qe5Var.h(true, true);
                    invalidate();
                    l43Var.a(this.f, false);
                }
            } else if (this.b) {
                qe5 qe5Var9 = this.H;
                if (qe5Var9.c == null) {
                    if (!((qe5Var9.d != null) | (qe5Var9.e != null))) {
                        qe5Var9.b(true);
                        qe5 qe5Var10 = new qe5(this, this.m0, rd5Var);
                        qe5Var10.x = fd2Var;
                        qe5Var10.g(this.b, false);
                        qe5Var10.h(true, false);
                        qe5Var10.I = true;
                        qe5Var10.setAlpha(0.0f);
                        this.I = this.H;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.R0 = ofFloat3;
                        ofFloat3.addUpdateListener(new tl(this, qe5Var10, (byte) 19));
                        this.R0.addListener(new hf5(this, qe5Var10, objArr2 == true ? 1 : 0));
                        this.R0.start();
                        d();
                        this.H = qe5Var10;
                        qe5Var10.h(true, false);
                        this.H.j(false);
                        j();
                    }
                }
                qe5Var9.b(false);
                qe5 qe5Var11 = new qe5(this, this.m0, rd5Var);
                qe5 qe5Var12 = this.H;
                xd5 xd5Var11 = qe5Var12.c;
                vd5 vd5Var6 = qe5Var12.d;
                xd5 xd5Var12 = qe5Var12.e;
                qe5Var11.c = xd5Var11;
                qe5Var11.d = vd5Var6;
                qe5Var11.e = xd5Var12;
                qe5Var11.g(this.b, false);
                qe5Var11.j(false);
                xd5 xd5Var13 = this.H.c;
                if (xd5Var13 != null) {
                    xd5Var13.setRenderer(qe5Var11);
                }
                vd5 vd5Var7 = this.H.d;
                if (vd5Var7 != null) {
                    vd5Var7.setRenderer(qe5Var11);
                }
                xd5 xd5Var14 = this.H.e;
                if (xd5Var14 != null) {
                    xd5Var14.setRenderer(qe5Var11);
                }
                qe5Var11.setAlpha(0.0f);
                qe5Var11.setScaleX(0.5f);
                qe5Var11.setScaleY(0.5f);
                qe5Var11.I = true;
                b85 b85Var = new b85(this, qe5Var11, (byte) 7);
                if (qe5Var11.a.d.c.S) {
                    b85Var.run();
                } else {
                    pm.i3(b85Var, 250L);
                    qe5Var11.p0.add(b85Var);
                }
                qe5 qe5Var102 = new qe5(this, this.m0, rd5Var);
                qe5Var102.x = fd2Var;
                qe5Var102.g(this.b, false);
                qe5Var102.h(true, false);
                qe5Var102.I = true;
                qe5Var102.setAlpha(0.0f);
                this.I = this.H;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.R0 = ofFloat32;
                ofFloat32.addUpdateListener(new tl(this, qe5Var102, (byte) 19));
                this.R0.addListener(new hf5(this, qe5Var102, objArr2 == true ? 1 : 0));
                this.R0.start();
                d();
                this.H = qe5Var102;
                qe5Var102.h(true, false);
                this.H.j(false);
                j();
            } else {
                this.b = true;
                d();
                qe5 qe5Var13 = new qe5(this, this.m0, rd5Var);
                this.H = qe5Var13;
                qe5Var13.x = fd2Var;
                qe5Var13.g(this.b, false);
                this.H.h(true, false);
                this.H.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.H, (Property<qe5, Float>) property, 0.0f, 1.0f);
                this.R0 = ofFloat4;
                ofFloat4.addListener(new if5(this, objArr == true ? 1 : 0));
                this.R0.start();
                invalidate();
                l43Var.a(this.f, false);
            }
            j51Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                j51Var.setVisibility(0);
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
            ofFloat5.addUpdateListener(new gf5(this, b));
            qe5 qe5Var14 = this.H;
            qe5Var14.r = true;
            int i3 = rd5Var.a;
            this.P0 = this.K0;
            this.y.d();
            this.r.addListener(new hf5(this, qe5Var14, b));
            this.r.setInterpolator(t43.f);
            this.r.setDuration(350L);
            me5 me5Var2 = this.H.a;
            ValueAnimator valueAnimator4 = this.r;
            if (me5Var2.I) {
                me5Var2.K.add(valueAnimator4);
            } else {
                valueAnimator4.start();
            }
        }
        b(this.e == null);
    }

    public final void i(xyb xybVar, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i >= arrayList.size()) {
                return;
            }
            if (z77.G1(((qe5) arrayList.get(i)).x.a.peer) == z77.G1(xybVar.peer)) {
                ((qe5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = rd5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = pm.M(328.0f);
        } else if (rd5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = pm.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.r0.setVisibility((!rd5.t5 || rd5.u5) ? 8 : 0);
        i91 i91Var = this.j0;
        i91Var.getLayoutParams().height = pm.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        i91Var.getLayoutParams().width = pm.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.M.getLayoutParams()).rightMargin = rd5.t5 ? pm.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.O0[i3].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams.rightMargin = pm.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = rd5.t5 ? pm.M(180.0f) : 0;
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
        rd5 rd5Var = this.n0;
        if ((z2 || this.K0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.L0 = false;
            if (this.K0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.M0) <= pm.M(120.0f)) {
                    b(false);
                } else {
                    rd5Var.R0(null);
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
        qe5 qe5Var = this.H;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ky0 ky0Var = qe5Var.R;
        Rect rect = qe5Var.C0;
        ky0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.K0) {
                RectF rectF = pm.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.H.getMeasuredWidth() + ((rd5.t5 && this.c0) ? -pm.M(90.0f) : 0), this.H.getMeasuredHeight() + ((rd5.t5 || !this.c0) ? 0 : -pm.M(90.0f)));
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
                    o2a o2aVar = this.M;
                    rectF2.set(o2aVar.getX(), o2aVar.getY(), o2aVar.getX() + o2aVar.getWidth(), o2aVar.getY() + o2aVar.getHeight());
                    if (this.m0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.m0.f.size(); i++) {
                            if (this.Q == z77.G1(((fd2) this.m0.f.get(i)).a.peer)) {
                                rd5Var.R0((fd2) this.m0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            rd5Var.R0(new fd2((xyb) this.m0.d.f(this.Q), false));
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
                        gvf gvfVar = this.H.a.d;
                        RectF rectF3 = pm.P;
                        rectF3.set(gvfVar.getX(), gvfVar.getY(), gvfVar.getX() + gvfVar.getMeasuredWidth(), gvfVar.getY() + gvfVar.getMeasuredHeight());
                        rectF3.inset(((gvfVar.getMeasuredHeight() * this.H.a.a0) - gvfVar.getMeasuredHeight()) / 2.0f, ((gvfVar.getMeasuredWidth() * this.H.a.a0) - gvfVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = rd5.t5;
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

    public void setGroupCall(ed2 ed2Var) {
        this.m0 = ed2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            j51 j51Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j51Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? pm.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -pm.M(8.0f) : 0;
            if (this.Q0) {
                j51Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            ze0 ze0Var = new ze0(false);
            ze0Var.a(-1);
            j51Var.setImageDrawable(ze0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            qe5 qe5Var = this.H;
            if (qe5Var != null) {
                qe5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        de0 de0Var;
        boolean z2;
        int i;
        long j;
        iqb O0;
        s8d s8dVar;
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
                u65 u65Var = new u65(this, (byte) 15);
                this.T0 = u65Var;
                pm.i3(u65Var, (System.currentTimeMillis() - this.S0) + 50);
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
            de0Var = this.N;
            if (i3 >= m) {
                break;
            }
            xyb xybVar = (xyb) this.m0.P.f(this.m0.P.j(i3));
            if (xybVar.self || xybVar.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (z77.G1(this.e.a.peer) == z77.G1(xybVar.peer)) {
                    i = i3;
                } else {
                    long G1 = z77.G1(xybVar.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - xybVar.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.Q = z77.G1(xybVar.peer);
                        }
                        if (i4 < 3) {
                            if (G1 > 0) {
                                s8dVar = gg7.w1(i2).b2(Long.valueOf(G1));
                                O0 = null;
                            } else {
                                O0 = gg7.w1(i2).O0(Long.valueOf(G1));
                                s8dVar = null;
                            }
                            if (s8dVar != null || O0 != null) {
                                de0Var.b(i4, i2, xybVar);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (s8dVar != null) {
                                    spannableStringBuilder.append(iif.k(s8dVar, true), new xef(pm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(O0.title, new xef(pm.o()), 0);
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
                o2a o2aVar = this.M;
                this.T = o2aVar.getLeft();
                this.V = o2aVar.getRight();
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
        String J0 = rf6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? pm.M(40.0f) : i4 == 2 ? pm.M(64.0f) : pm.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = pm.M(16.0f);
        this.P = z3;
        invalidate();
        while (i4 < 3) {
            de0Var.b(i4, i2, null);
            i4++;
        }
        de0Var.a(z2);
    }
}
