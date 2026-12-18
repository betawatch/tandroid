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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class sm5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public rl5 H;
    public boolean H0;
    public rl5 I;
    public float I0;
    public final zj5 J;
    public float J0;
    public final ii5 K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final gfa M;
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
    public ff5 T0;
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
    public cg2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final a83 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final ea1 j0;
    public boolean k0;
    public final rz3 l0;
    public bg2 m0;
    public float n;
    public final rk5 n0;
    public final d61 o0;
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
    public final ro y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public sm5(LaunchActivity launchActivity, zj5 zj5Var, ii5 ii5Var, ArrayList arrayList, bg2 bg2Var, rk5 rk5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new ro((int[]) null);
        this.S = 1.0f;
        final byte b = 1;
        this.c0 = true;
        final mi5 mi5Var = (mi5) this;
        this.l0 = new rz3(mi5Var, (byte) 15);
        this.C0 = 1.0f;
        byte b2 = 2;
        this.O0 = new UndoView[2];
        this.J = zj5Var;
        this.K = ii5Var;
        this.L = arrayList;
        this.m0 = bg2Var;
        this.n0 = rk5Var;
        d61 d61Var = new d61(launchActivity, b2);
        this.o0 = d61Var;
        af0 af0Var = new af0(false);
        af0Var.a(-1);
        d61Var.setImageDrawable(af0Var);
        d61Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        d61Var.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        d61Var.setBackground(j6c.c0(lq2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, lq2.o(-16777216, v18.y1)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, zdf.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, lq2.o(-16777216, v18.y1)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, zdf.e(v18.p2, -1, 5));
        addView(d61Var, zdf.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        d61Var.setOnClickListener(new View.OnClickListener() { // from class: om5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                mi5 mi5Var2 = mi5Var;
                switch (b3) {
                    case 0:
                        mi5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (mi5Var2.b) {
                            boolean z = !mi5Var2.f;
                            mi5Var2.f = z;
                            mi5Var2.g0.a(z, true);
                            mi5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        e7 e7Var = new e7(b2, launchActivity, mi5Var);
        this.p0 = e7Var;
        int M = cm.M(20.0f);
        int o = lq2.o(-1, 100);
        w2a g0 = j6c.g0(M, M, M, M, 0, o, o);
        ea1 ea1Var = new ea1((Object) mi5Var, (Context) launchActivity, (Object) g0, (byte) 8);
        this.j0 = ea1Var;
        ea1Var.setOnClickListener(new View.OnClickListener() { // from class: om5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                mi5 mi5Var2 = mi5Var;
                switch (b3) {
                    case 0:
                        mi5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (mi5Var2.b) {
                            boolean z = !mi5Var2.f;
                            mi5Var2.f = z;
                            mi5Var2.g0.a(z, true);
                            mi5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        g0.setCallback(ea1Var);
        addView(ea1Var);
        a83 a83Var = new a83(launchActivity, R.drawable.msg_pin_filled, -1);
        this.g0 = a83Var;
        float f = -cm.M(1.0f);
        float M2 = cm.M(2.0f);
        float M3 = cm.M(1.0f);
        a83Var.i = f;
        a83Var.j = M2;
        a83Var.k = M3;
        a83Var.invalidateSelf();
        e7Var.setImageDrawable(a83Var);
        e7Var.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        addView(e7Var, zdf.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.o());
        textView.setText(on6.M0(2131752574, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(cm.o());
        textView2.setText(on6.M0(2131752573, null));
        addView(textView, zdf.e(-2, -2, 51));
        addView(textView2, zdf.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(on6.M0(2131754803, null));
        int M4 = cm.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(j6c.c0(lq2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new tj3(mi5Var, rk5Var, (byte) 28));
        addView(imageView, zdf.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        gfa gfaVar = new gfa(mi5Var, launchActivity, j6c.Y(cm.M(18.0f), lq2.o(j6c.v0(null, j6c.ch, false), v18.h3)), (byte) 19);
        this.M = gfaVar;
        de0 de0Var = new de0(launchActivity, true);
        this.N = de0Var;
        de0Var.setStyle(10);
        gfaVar.setClipChildren(false);
        gfaVar.setClipToPadding(false);
        gfaVar.addView(de0Var, zdf.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        gfaVar.addView(textView3, zdf.e(-2, -2, 16));
        addView(gfaVar, zdf.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new ku1(mi5Var, launchActivity);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(cm.M(10.0f));
            addView(this.O0[i], zdf.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(rk5.u5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            rk5 rk5Var = ((mi5) this).U0;
            if (rk5Var.S3 != null) {
                rk5Var.n5.a(!r1.c0, true);
            }
            rz3 rz3Var = this.l0;
            if (!z || !this.b) {
                this.k0 = false;
                cm.r(rz3Var);
            } else if (!this.k0) {
                this.k0 = true;
                cm.g3(rz3Var, 3000L);
            }
            rl5 rl5Var = this.H;
            if (rl5Var != null) {
                rl5Var.requestLayout();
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
            ofFloat.addUpdateListener(new pm5(this, b));
            this.N0.addListener(new rm5(this, b2));
            ValueAnimator valueAnimator = this.N0;
            i83 i83Var = i83.f;
            valueAnimator.setInterpolator(i83Var);
            this.N0.setDuration(z ? 350L : 200L);
            this.N0.setInterpolator(i83Var);
            rl5 rl5Var = this.H;
            if (rl5Var != null) {
                nl5 nl5Var = rl5Var.a;
                ValueAnimator valueAnimator2 = this.N0;
                if (nl5Var.I) {
                    nl5Var.K.add(valueAnimator2);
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
        rl5 rl5Var = this.H;
        if (rl5Var != null) {
            if (rl5Var.r0 || rl5Var.s0 != 0.0f) {
                rl5Var.r0 = false;
                rl5Var.s0 = 0.0f;
                rl5Var.a.invalidate();
                rl5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rl5 rl5Var;
        rl5 rl5Var2;
        rl5 rl5Var3;
        UndoView[] undoViewArr;
        if (rk5.u5) {
            this.W = true;
            super.dispatchDraw(canvas);
            this.W = false;
        }
        this.a0 = true;
        super.dispatchDraw(canvas);
        this.a0 = false;
        if (this.I != null || this.H != null) {
            zj5 zj5Var = this.J;
            float y = zj5Var.getY() - getTop();
            float measuredHeight = (zj5Var.getMeasuredHeight() + y) - zj5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = rk5.u5;
            if (!z && (rl5Var = this.H) != null && !rl5Var.S && rl5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            rl5 rl5Var4 = this.I;
            if (rl5Var4 != null && rl5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            rl5 rl5Var5 = this.H;
            if (rl5Var5 != null && rl5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = cm.P;
                    rectF.set(this.H.getX(), this.H.getY(), this.H.getX() + this.H.getMeasuredWidth(), this.H.getY() + this.H.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.H.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.K0 || this.N0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((rk5.t5 || rk5.u5) ? 0 : cm.M(90.0f)));
                }
                canvas.translate(this.H.getX(), this.H.getY());
                rl5 rl5Var6 = this.H;
                float f3 = this.M0;
                if (rl5Var6.r0 != z2 || rl5Var6.s0 != f3) {
                    rl5Var6.r0 = z2;
                    rl5Var6.s0 = f3;
                    rl5Var6.a.invalidate();
                    rl5Var6.invalidate();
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
                float f4 = rk5.t5 ? 0.0f : (1.0f - this.d0) * (-cm.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (rk5.t5 ? 0 : cm.M(90.0f))) + f4) - cm.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i].getX() - cm.M(8.0f), undoViewArr2[i].getY() - cm.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - cm.M(8.0f), ((undoViewArr2[i].getY() - (rk5.t5 ? 0 : cm.M(90.0f))) + f4) - cm.M(26.0f));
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
        if (valueAnimator == null || (rl5Var2 = this.I) == null || (rl5Var3 = this.H) == null) {
            rl5 rl5Var7 = this.H;
            float f6 = 255.0f * f5;
            if (rl5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - rl5Var7.d0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = rl5Var2.c0;
            boolean z4 = rl5Var3.c0;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - rl5Var3.getAlpha() : rl5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.o0.setAlpha(f5);
        bg2 bg2Var = this.m0;
        e7 e7Var = this.p0;
        ImageView imageView = this.w;
        if (bg2Var == null || !bg2Var.b.rtmp_stream) {
            e7Var.setAlpha(f5);
            e7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (rk5.t5) {
                imageView.setTranslationX((1.0f - this.d0) * (-cm.M(72.0f)));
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
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - cm.M(1.0f);
        a83 a83Var = this.g0;
        float f7 = a83Var.g;
        float z5 = (nk4.z(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - cm.M(21.0f)) - (rk5.u5 ? cm.M(328.0f) : rk5.t5 ? cm.M(180.0f) : 0);
        textView.setTranslationX(z5);
        textView2.setTranslationX(z5);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        ea1 ea1Var = this.j0;
        ea1Var.setTranslationX(z5 - cm.M(36.0f));
        ea1Var.setTranslationY((a.getCurrentActionBarHeight() - ea1Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(z5 - cm.M(44.0f));
        textView.setAlpha((1.0f - a83Var.g) * f5);
        textView2.setAlpha(a83Var.g * f5);
        ea1Var.setAlpha(f5);
        float f8 = this.S;
        gfa gfaVar = this.M;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.S = f9;
            if (f9 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            gfaVar.invalidate();
        }
        boolean z6 = this.P;
        float f10 = this.R;
        if (z6) {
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
        if (rk5.t5) {
            gfaVar.setTranslationY(cm.M(16.0f));
        } else {
            gfaVar.setTranslationY((cm.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + cm.M(8.0f));
        }
        gfaVar.setAlpha(this.R * this.c);
        gfaVar.setScaleX((this.R * 0.5f) + 0.5f);
        gfaVar.setScaleY((this.R * 0.5f) + 0.5f);
        if (rk5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        ii5 ii5Var = this.K;
        if (ii5Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < ii5Var.getChildCount(); i3++) {
                wk5 wk5Var = (wk5) ii5Var.getChildAt(i3);
                if (wk5Var.getVisibility() == 0 && wk5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(ii5Var.getX() + wk5Var.getX(), ii5Var.getY() + wk5Var.getY());
                    canvas.scale(wk5Var.getScaleX(), wk5Var.getScaleY(), wk5Var.getMeasuredWidth() / 2.0f, wk5Var.getMeasuredHeight() / 2.0f);
                    wk5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.a0;
        zj5 zj5Var = this.J;
        if (!z) {
            UndoView[] undoViewArr = this.O0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof rl5) {
                    rl5 rl5Var = (rl5) view;
                    if (rl5Var != this.H && rl5Var != this.I && !this.b0 && !rl5Var.B0) {
                        if (rl5Var.c == null) {
                            if (!rk5.u5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = zj5Var.getY() - getTop();
                        float measuredHeight = (zj5Var.getMeasuredHeight() + y) - zj5Var.getTranslationY();
                        float f = this.c;
                        if (rl5Var.d == null) {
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
        } else if ((view instanceof rl5) && ((rl5) view).B0) {
            float y2 = zj5Var.getY() - getTop();
            float measuredHeight2 = (zj5Var.getMeasuredHeight() + y2) - zj5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(rl5 rl5Var) {
        this.L.remove(rl5Var);
        long C1 = ug7.C1(rl5Var.x.a.peer);
        this.x.put(C1, r2.get(C1, 0) - 1);
    }

    public final void f() {
        sm5 sm5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            sm5Var = this;
            ofFloat.addUpdateListener(new e15(sm5Var, this.C0, this.v0, this.w0, (byte) 1));
            sm5Var.F0.addListener(new rm5(sm5Var, (byte) 2));
            sm5Var.F0.setDuration(350L);
            sm5Var.F0.setInterpolator(i83.f);
            sm5Var.F0.start();
            sm5Var.h = System.currentTimeMillis();
        } else {
            sm5Var = this;
        }
        sm5Var.E0 = false;
        sm5Var.x0 = false;
    }

    public abstract void g(boolean z);

    public UndoView getUndoView() {
        UndoView[] undoViewArr = this.O0;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            removeView(undoViewArr[0]);
            addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(cg2 cg2Var) {
        long C1;
        rl5 rl5Var;
        rl5 rl5Var2;
        nl5 nl5Var;
        yk5 yk5Var;
        wk5 wk5Var;
        yk5 yk5Var2;
        cg2 cg2Var2;
        cg2 cg2Var3 = this.e;
        if (cg2Var == null) {
            if (cg2Var3 == null) {
                return;
            } else {
                C1 = 0;
            }
        } else if (cg2Var.equals(cg2Var3)) {
            return;
        } else {
            C1 = ug7.C1(cg2Var.a.peer);
        }
        rl5 rl5Var3 = this.H;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (rl5Var3 != null) {
            ArrayList arrayList = rl5Var3.p0;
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
        if (sharedInstance != null && (cg2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(cg2Var2.a, false, cg2Var2.b);
        }
        this.e = cg2Var;
        byte b = 1;
        if (sharedInstance != null && cg2Var != null) {
            sharedInstance.requestFullScreen(cg2Var.a, true, cg2Var.b);
        }
        this.d = C1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        d61 d61Var = this.o0;
        rk5 rk5Var = this.n0;
        if (cg2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                rl5 rl5Var4 = this.H;
                if (rl5Var4.c != null || rl5Var4.d != null || rl5Var4.e != null) {
                    cg2 cg2Var4 = rl5Var4.x;
                    if (bg2.E(cg2Var4.a, cg2Var4.b, this.m0)) {
                        this.H.h(false, true);
                    }
                }
                this.H.b(true);
                yk5 yk5Var3 = this.H.c;
                if (yk5Var3 != null) {
                    yk5Var3.setRenderer(null);
                }
                wk5 wk5Var2 = this.H.d;
                if (wk5Var2 != null) {
                    wk5Var2.setRenderer(null);
                }
                yk5 yk5Var4 = this.H.e;
                if (yk5Var4 != null) {
                    yk5Var4.setRenderer(null);
                }
                rl5 rl5Var5 = this.H;
                rl5Var5.animate().alpha(0.0f).setListener(new qm5(this, rl5Var5, b2)).setDuration(350L).start();
            }
            d61Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 >= arrayList2.size()) {
                    rl5Var = null;
                    break;
                } else {
                    if (((rl5) arrayList2.get(i2)).x.equals(cg2Var)) {
                        rl5Var = (rl5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            a83 a83Var = this.g0;
            if (rl5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    a83Var.a(false, false);
                    this.H.b(false);
                    rl5Var.b(false);
                    if (!this.Q0) {
                        rl5 rl5Var6 = this.H;
                        if (rl5Var6.c != null || rl5Var6.d != null || rl5Var6.e != null) {
                            rl5Var2 = new rl5(this, this.m0, rk5Var);
                            rl5 rl5Var7 = this.H;
                            yk5 yk5Var5 = rl5Var7.c;
                            wk5 wk5Var3 = rl5Var7.d;
                            yk5 yk5Var6 = rl5Var7.e;
                            rl5Var2.c = yk5Var5;
                            rl5Var2.d = wk5Var3;
                            rl5Var2.e = yk5Var6;
                            rl5Var2.g(this.b, false);
                            rl5Var2.j(false);
                            yk5 yk5Var7 = this.H.c;
                            if (yk5Var7 != null) {
                                yk5Var7.setRenderer(rl5Var2);
                            }
                            wk5 wk5Var4 = this.H.d;
                            if (wk5Var4 != null) {
                                wk5Var4.setRenderer(rl5Var2);
                            }
                            yk5 yk5Var8 = this.H.e;
                            if (yk5Var8 != null) {
                                yk5Var8.setRenderer(rl5Var2);
                            }
                            rl5 rl5Var8 = new rl5(this, this.m0, rk5Var);
                            rl5Var8.x = rl5Var.x;
                            yk5 yk5Var9 = rl5Var.c;
                            wk5 wk5Var5 = rl5Var.d;
                            yk5 yk5Var10 = rl5Var.e;
                            rl5Var8.c = yk5Var9;
                            rl5Var8.d = wk5Var5;
                            rl5Var8.e = yk5Var10;
                            rl5Var8.g(this.b, false);
                            rl5Var8.j(false);
                            nl5Var = rl5Var8.a;
                            nl5Var.d.setAlpha(1.0f);
                            nl5Var.e.setAlpha(1.0f);
                            yk5Var = rl5Var.c;
                            if (yk5Var != null) {
                                yk5Var.setRenderer(rl5Var8);
                            }
                            wk5Var = rl5Var.d;
                            if (wk5Var != null) {
                                wk5Var.setRenderer(rl5Var8);
                            }
                            yk5Var2 = rl5Var.e;
                            if (yk5Var2 != null) {
                                yk5Var2.setRenderer(rl5Var8);
                            }
                            rl5Var8.I = true;
                            rl5Var8.setAlpha(0.0f);
                            this.I = this.H;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rl5Var8, (Property<rl5, Float>) property, 0.0f, 1.0f);
                            this.R0 = ofFloat;
                            ofFloat.addListener(new k8(this, rl5Var8, rl5Var, (byte) 7));
                            if (rl5Var2 != null) {
                                rl5Var2.setAlpha(0.0f);
                                rl5Var2.setScaleX(0.5f);
                                rl5Var2.setScaleY(0.5f);
                                rl5Var2.I = true;
                            }
                            dn4 dn4Var = new dn4((Object) this, (Object) rl5Var, (Object) rl5Var2, (byte) 20);
                            if (nl5Var.d.c.S) {
                                cm.g3(dn4Var, 250L);
                                rl5Var8.p0.add(dn4Var);
                            } else {
                                dn4Var.run();
                            }
                            d();
                            this.H = rl5Var8;
                            rl5Var8.h(true, false);
                            j();
                        }
                    }
                    rl5Var2 = null;
                    rl5 rl5Var82 = new rl5(this, this.m0, rk5Var);
                    rl5Var82.x = rl5Var.x;
                    yk5 yk5Var92 = rl5Var.c;
                    wk5 wk5Var52 = rl5Var.d;
                    yk5 yk5Var102 = rl5Var.e;
                    rl5Var82.c = yk5Var92;
                    rl5Var82.d = wk5Var52;
                    rl5Var82.e = yk5Var102;
                    rl5Var82.g(this.b, false);
                    rl5Var82.j(false);
                    nl5Var = rl5Var82.a;
                    nl5Var.d.setAlpha(1.0f);
                    nl5Var.e.setAlpha(1.0f);
                    yk5Var = rl5Var.c;
                    if (yk5Var != null) {
                    }
                    wk5Var = rl5Var.d;
                    if (wk5Var != null) {
                    }
                    yk5Var2 = rl5Var.e;
                    if (yk5Var2 != null) {
                    }
                    rl5Var82.I = true;
                    rl5Var82.setAlpha(0.0f);
                    this.I = this.H;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(rl5Var82, (Property<rl5, Float>) property, 0.0f, 1.0f);
                    this.R0 = ofFloat2;
                    ofFloat2.addListener(new k8(this, rl5Var82, rl5Var, (byte) 7));
                    if (rl5Var2 != null) {
                    }
                    dn4 dn4Var2 = new dn4((Object) this, (Object) rl5Var, (Object) rl5Var2, (byte) 20);
                    if (nl5Var.d.c.S) {
                    }
                    d();
                    this.H = rl5Var82;
                    rl5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.H = rl5Var;
                    rl5Var.h(true, true);
                    invalidate();
                    a83Var.a(this.f, false);
                }
            } else if (this.b) {
                rl5 rl5Var9 = this.H;
                if (rl5Var9.c == null) {
                    if (!((rl5Var9.d != null) | (rl5Var9.e != null))) {
                        rl5Var9.b(true);
                        rl5 rl5Var10 = new rl5(this, this.m0, rk5Var);
                        rl5Var10.x = cg2Var;
                        rl5Var10.g(this.b, false);
                        rl5Var10.h(true, false);
                        rl5Var10.I = true;
                        rl5Var10.setAlpha(0.0f);
                        this.I = this.H;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.R0 = ofFloat3;
                        ofFloat3.addUpdateListener(new gl(this, rl5Var10, (byte) 19));
                        this.R0.addListener(new qm5(this, rl5Var10, objArr2 == true ? 1 : 0));
                        this.R0.start();
                        d();
                        this.H = rl5Var10;
                        rl5Var10.h(true, false);
                        this.H.j(false);
                        j();
                    }
                }
                rl5Var9.b(false);
                rl5 rl5Var11 = new rl5(this, this.m0, rk5Var);
                rl5 rl5Var12 = this.H;
                yk5 yk5Var11 = rl5Var12.c;
                wk5 wk5Var6 = rl5Var12.d;
                yk5 yk5Var12 = rl5Var12.e;
                rl5Var11.c = yk5Var11;
                rl5Var11.d = wk5Var6;
                rl5Var11.e = yk5Var12;
                rl5Var11.g(this.b, false);
                rl5Var11.j(false);
                yk5 yk5Var13 = this.H.c;
                if (yk5Var13 != null) {
                    yk5Var13.setRenderer(rl5Var11);
                }
                wk5 wk5Var7 = this.H.d;
                if (wk5Var7 != null) {
                    wk5Var7.setRenderer(rl5Var11);
                }
                yk5 yk5Var14 = this.H.e;
                if (yk5Var14 != null) {
                    yk5Var14.setRenderer(rl5Var11);
                }
                rl5Var11.setAlpha(0.0f);
                rl5Var11.setScaleX(0.5f);
                rl5Var11.setScaleY(0.5f);
                rl5Var11.I = true;
                dg5 dg5Var = new dg5(this, rl5Var11, (byte) 5);
                if (rl5Var11.a.d.c.S) {
                    dg5Var.run();
                } else {
                    cm.g3(dg5Var, 250L);
                    rl5Var11.p0.add(dg5Var);
                }
                rl5 rl5Var102 = new rl5(this, this.m0, rk5Var);
                rl5Var102.x = cg2Var;
                rl5Var102.g(this.b, false);
                rl5Var102.h(true, false);
                rl5Var102.I = true;
                rl5Var102.setAlpha(0.0f);
                this.I = this.H;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.R0 = ofFloat32;
                ofFloat32.addUpdateListener(new gl(this, rl5Var102, (byte) 19));
                this.R0.addListener(new qm5(this, rl5Var102, objArr2 == true ? 1 : 0));
                this.R0.start();
                d();
                this.H = rl5Var102;
                rl5Var102.h(true, false);
                this.H.j(false);
                j();
            } else {
                this.b = true;
                d();
                rl5 rl5Var13 = new rl5(this, this.m0, rk5Var);
                this.H = rl5Var13;
                rl5Var13.x = cg2Var;
                rl5Var13.g(this.b, false);
                this.H.h(true, false);
                this.H.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.H, (Property<rl5, Float>) property, 0.0f, 1.0f);
                this.R0 = ofFloat4;
                ofFloat4.addListener(new rm5(this, objArr == true ? 1 : 0));
                this.R0.start();
                invalidate();
                a83Var.a(this.f, false);
            }
            d61Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                d61Var.setVisibility(0);
                this.p0.setVisibility(0);
                this.i0.setVisibility(0);
                this.j0.setVisibility(0);
            } else {
                setUiVisible(true);
                if (this.k0) {
                    this.k0 = false;
                    cm.r(this.l0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new pm5(this, b));
            rl5 rl5Var14 = this.H;
            rl5Var14.r = true;
            int i3 = rk5Var.a;
            this.P0 = this.K0;
            this.y.d();
            this.r.addListener(new qm5(this, rl5Var14, b));
            this.r.setInterpolator(i83.f);
            this.r.setDuration(350L);
            nl5 nl5Var2 = this.H.a;
            ValueAnimator valueAnimator4 = this.r;
            if (nl5Var2.I) {
                nl5Var2.K.add(valueAnimator4);
            } else {
                valueAnimator4.start();
            }
        }
        b(this.e == null);
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i >= arrayList.size()) {
                return;
            }
            if (ug7.C1(((rl5) arrayList.get(i)).x.a.peer) == ug7.C1(groupCallParticipant.peer)) {
                ((rl5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = rk5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = cm.M(328.0f);
        } else if (rk5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = cm.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.r0.setVisibility((!rk5.t5 || rk5.u5) ? 8 : 0);
        ea1 ea1Var = this.j0;
        ea1Var.getLayoutParams().height = cm.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        ea1Var.getLayoutParams().width = cm.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.M.getLayoutParams()).rightMargin = rk5.t5 ? cm.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.O0[i3].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams.rightMargin = cm.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = rk5.t5 ? cm.M(180.0f) : 0;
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
        rk5 rk5Var = this.n0;
        if ((z2 || this.K0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.L0 = false;
            if (this.K0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.M0) <= cm.M(120.0f)) {
                    b(false);
                } else {
                    rk5Var.Q0(null);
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
        rl5 rl5Var = this.H;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        bz0 bz0Var = rl5Var.R;
        Rect rect = rl5Var.C0;
        bz0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.K0) {
                RectF rectF = cm.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.H.getMeasuredWidth() + ((rk5.t5 && this.c0) ? -cm.M(90.0f) : 0), this.H.getMeasuredHeight() + ((rk5.t5 || !this.c0) ? 0 : -cm.M(90.0f)));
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
                    RectF rectF2 = cm.P;
                    gfa gfaVar = this.M;
                    rectF2.set(gfaVar.getX(), gfaVar.getY(), gfaVar.getX() + gfaVar.getWidth(), gfaVar.getY() + gfaVar.getHeight());
                    if (this.m0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.m0.f.size(); i++) {
                            if (this.Q == ug7.C1(((cg2) this.m0.f.get(i)).a.peer)) {
                                rk5Var.Q0((cg2) this.m0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            rk5Var.Q0(new cg2((TLRPC.GroupCallParticipant) this.m0.d.f(this.Q), false));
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
                        d7d d7dVar = this.H.a.d;
                        RectF rectF3 = cm.P;
                        rectF3.set(d7dVar.getX(), d7dVar.getY(), d7dVar.getX() + d7dVar.getMeasuredWidth(), d7dVar.getY() + d7dVar.getMeasuredHeight());
                        rectF3.inset(((d7dVar.getMeasuredHeight() * this.H.a.a0) - d7dVar.getMeasuredHeight()) / 2.0f, ((d7dVar.getMeasuredWidth() * this.H.a.a0) - d7dVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = rk5.t5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.H.getMeasuredWidth() - cm.M(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.H.getMeasuredHeight() - cm.M(90.0f));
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

    public void setGroupCall(bg2 bg2Var) {
        this.m0 = bg2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            d61 d61Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d61Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? cm.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -cm.M(8.0f) : 0;
            if (this.Q0) {
                d61Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            af0 af0Var = new af0(false);
            af0Var.a(-1);
            d61Var.setImageDrawable(af0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            rl5 rl5Var = this.H;
            if (rl5Var != null) {
                rl5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        de0 de0Var;
        boolean z2;
        int i;
        long j;
        TLRPC.Chat M0;
        TLRPC.User user;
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
                ff5 ff5Var = new ff5(this, (byte) 10);
                this.T0 = ff5Var;
                cm.g3(ff5Var, (System.currentTimeMillis() - this.S0) + 50);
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
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.m0.P.f(this.m0.P.j(i3));
            if (groupCallParticipant.self || groupCallParticipant.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (ug7.C1(this.e.a.peer) == ug7.C1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long C1 = ug7.C1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.Q = ug7.C1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (C1 > 0) {
                                user = ep7.s1(i2).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = ep7.s1(i2).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                de0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(muc.k(user, true), new wqc(cm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new wqc(cm.o()), 0);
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
                gfa gfaVar = this.M;
                this.T = gfaVar.getLeft();
                this.V = gfaVar.getRight();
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
        String J0 = on6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? cm.M(40.0f) : i4 == 2 ? cm.M(64.0f) : cm.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = cm.M(16.0f);
        this.P = z3;
        invalidate();
        while (i4 < 3) {
            de0Var.b(i4, i2, null);
            i4++;
        }
        de0Var.a(z2);
    }
}
