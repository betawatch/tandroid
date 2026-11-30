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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class od5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public mc5 E;
    public boolean E0;
    public mc5 F;
    public float F0;
    public final ua5 G;
    public float G0;
    public final d95 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final st J;
    public float J0;
    public final jc0 K;
    public ValueAnimator K0;
    public final TextView L;
    public final UndoView[] L0;
    public boolean M;
    public boolean M0;
    public long N;
    public boolean N0;
    public float O;
    public ValueAnimator O0;
    public float P;
    public long P0;
    public float Q;
    public ub5 Q0;
    public float R;
    public float S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public float a0;
    public boolean b;
    public final GradientDrawable b0;
    public float c;
    public final GradientDrawable c0;
    public long d;
    public final n43 d0;
    public fd2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final b81 g0;
    public long h;
    public boolean h0;
    public final l04 i0;
    public ed2 j0;
    public final lb5 k0;
    public final e41 l0;
    public final c7 m0;
    public float n;
    public final View n0;
    public final View o0;
    public float p0;
    public float q0;
    public ValueAnimator r;
    public float r0;
    public boolean s;
    public float s0;
    public float t0;
    public boolean u0;
    public float v0;
    public final ImageView w;
    public float w0;
    public final LongSparseIntArray x;
    public int x0;
    public final pn y;
    public int y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public od5(LaunchActivity launchActivity, ua5 ua5Var, d95 d95Var, ArrayList arrayList, ed2 ed2Var, lb5 lb5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new pn((int[]) null);
        this.P = 1.0f;
        final byte b = 1;
        this.W = true;
        final h95 h95Var = (h95) this;
        this.i0 = new l04(h95Var, (byte) 13);
        this.z0 = 1.0f;
        byte b2 = 2;
        this.L0 = new UndoView[2];
        this.G = ua5Var;
        this.H = d95Var;
        this.I = arrayList;
        this.j0 = ed2Var;
        this.k0 = lb5Var;
        e41 e41Var = new e41(launchActivity, b2);
        this.l0 = e41Var;
        gd0 gd0Var = new gd0(false);
        gd0Var.a(-1);
        e41Var.setImageDrawable(gd0Var);
        e41Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        e41Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        e41Var.setBackground(xrb.f0(fn2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, fn2.o(-16777216, lq7.y1)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, rwe.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, fn2.o(-16777216, lq7.y1)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, rwe.e(lq7.p2, -1, 5));
        addView(e41Var, rwe.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        e41Var.setOnClickListener(new View.OnClickListener() { // from class: kd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                h95 h95Var2 = h95Var;
                switch (b3) {
                    case 0:
                        h95Var2.R0.onBackPressed();
                        break;
                    default:
                        if (h95Var2.b) {
                            boolean z = !h95Var2.f;
                            h95Var2.f = z;
                            h95Var2.d0.a(z, true);
                            h95Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        c7 c7Var = new c7(b2, launchActivity, h95Var);
        this.m0 = c7Var;
        int M = hl.M(20.0f);
        int o = fn2.o(-1, 100);
        hf0 i0 = xrb.i0(M, M, M, M, 0, o, o);
        b81 b81Var = new b81((Object) h95Var, (Context) launchActivity, (Object) i0, (byte) 9);
        this.g0 = b81Var;
        b81Var.setOnClickListener(new View.OnClickListener() { // from class: kd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                h95 h95Var2 = h95Var;
                switch (b3) {
                    case 0:
                        h95Var2.R0.onBackPressed();
                        break;
                    default:
                        if (h95Var2.b) {
                            boolean z = !h95Var2.f;
                            h95Var2.f = z;
                            h95Var2.d0.a(z, true);
                            h95Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        i0.setCallback(b81Var);
        addView(b81Var);
        n43 n43Var = new n43(launchActivity, R.drawable.msg_pin_filled, -1);
        this.d0 = n43Var;
        float f = -hl.M(1.0f);
        float M2 = hl.M(2.0f);
        float M3 = hl.M(1.0f);
        n43Var.i = f;
        n43Var.j = M2;
        n43Var.k = M3;
        n43Var.invalidateSelf();
        c7Var.setImageDrawable(n43Var);
        c7Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        addView(c7Var, rwe.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hl.o());
        textView.setText(xd6.M0(2131752572, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(hl.o());
        textView2.setText(xd6.M0(2131752571, null));
        addView(textView, rwe.e(-2, -2, 51));
        addView(textView2, rwe.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(xd6.M0(2131754803, null));
        int M4 = hl.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(xrb.f0(fn2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new ve3(h95Var, lb5Var, (byte) 25));
        addView(imageView, rwe.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        st stVar = new st(h95Var, launchActivity, xrb.b0(hl.M(18.0f), fn2.o(xrb.w0(null, xrb.kh, false), lq7.h3)), (byte) 18);
        this.J = stVar;
        jc0 jc0Var = new jc0(launchActivity, true);
        this.K = jc0Var;
        jc0Var.setStyle(10);
        stVar.setClipChildren(false);
        stVar.setClipToPadding(false);
        stVar.addView(jc0Var, rwe.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        stVar.addView(textView3, rwe.e(-2, -2, 16));
        addView(stVar, rwe.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new ns1(h95Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(hl.M(10.0f));
            addView(this.L0[i], rwe.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(lb5.v5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            lb5 lb5Var = ((h95) this).R0;
            if (lb5Var.T3 != null) {
                lb5Var.o5.a(!r1.W, true);
            }
            l04 l04Var = this.i0;
            if (!z || !this.b) {
                this.h0 = false;
                hl.r(l04Var);
            } else if (!this.h0) {
                this.h0 = true;
                hl.e3(l04Var, 3000L);
            }
            mc5 mc5Var = this.E;
            if (mc5Var != null) {
                mc5Var.requestLayout();
            }
        }
    }

    public final void b(boolean z) {
        ValueAnimator ofFloat;
        byte b = 0;
        if (this.H0) {
            this.H0 = false;
            float f = this.J0;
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
            this.K0 = ofFloat;
            ofFloat.addUpdateListener(new ld5(this, b));
            this.K0.addListener(new nd5(this, b2));
            ValueAnimator valueAnimator = this.K0;
            v43 v43Var = v43.f;
            valueAnimator.setInterpolator(v43Var);
            this.K0.setDuration(z ? 350L : 200L);
            this.K0.setInterpolator(v43Var);
            mc5 mc5Var = this.E;
            if (mc5Var != null) {
                ic5 ic5Var = mc5Var.a;
                ValueAnimator valueAnimator2 = this.K0;
                if (ic5Var.F) {
                    ic5Var.H.add(valueAnimator2);
                } else {
                    valueAnimator2.start();
                }
            } else {
                this.K0.start();
            }
            this.h = System.currentTimeMillis();
        }
        this.I0 = false;
    }

    public final boolean c() {
        return (this.f || System.currentTimeMillis() - this.h <= 2000 || this.H0 || this.u0) ? false : true;
    }

    public final void d() {
        mc5 mc5Var = this.E;
        if (mc5Var != null) {
            if (mc5Var.o0 || mc5Var.p0 != 0.0f) {
                mc5Var.o0 = false;
                mc5Var.p0 = 0.0f;
                mc5Var.a.invalidate();
                mc5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mc5 mc5Var;
        mc5 mc5Var2;
        mc5 mc5Var3;
        UndoView[] undoViewArr;
        if (lb5.v5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            ua5 ua5Var = this.G;
            float y = ua5Var.getY() - getTop();
            float measuredHeight = (ua5Var.getMeasuredHeight() + y) - ua5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = lb5.v5;
            if (!z && (mc5Var = this.E) != null && !mc5Var.P && mc5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            mc5 mc5Var4 = this.F;
            if (mc5Var4 != null && mc5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            mc5 mc5Var5 = this.E;
            if (mc5Var5 != null && mc5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = hl.P;
                    rectF.set(this.E.getX(), this.E.getY(), this.E.getX() + this.E.getMeasuredWidth(), this.E.getY() + this.E.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.E.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.H0 || this.K0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((lb5.u5 || lb5.v5) ? 0 : hl.M(90.0f)));
                }
                canvas.translate(this.E.getX(), this.E.getY());
                mc5 mc5Var6 = this.E;
                float f3 = this.J0;
                if (mc5Var6.o0 != z2 || mc5Var6.p0 != f3) {
                    mc5Var6.o0 = z2;
                    mc5Var6.p0 = f3;
                    mc5Var6.a.invalidate();
                    mc5Var6.invalidate();
                }
                this.E.i(this.z0, this.v0, this.w0, this.s0, this.t0, this.A0 || this.C0 != null);
                this.E.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i = 0; i < 2; i++) {
            UndoView[] undoViewArr2 = this.L0;
            if (undoViewArr2[i].getVisibility() == 0) {
                canvas.save();
                float f4 = lb5.u5 ? 0.0f : (1.0f - this.a0) * (-hl.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (lb5.u5 ? 0 : hl.M(90.0f))) + f4) - hl.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i].getX() - hl.M(8.0f), undoViewArr2[i].getY() - hl.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - hl.M(8.0f), ((undoViewArr2[i].getY() - (lb5.u5 ? 0 : hl.M(90.0f))) + f4) - hl.M(26.0f));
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
        float f5 = (1.0f - this.a0) * this.c;
        ValueAnimator valueAnimator = this.O0;
        GradientDrawable gradientDrawable = this.b0;
        GradientDrawable gradientDrawable2 = this.c0;
        if (valueAnimator == null || (mc5Var2 = this.F) == null || (mc5Var3 = this.E) == null) {
            mc5 mc5Var7 = this.E;
            float f6 = 255.0f * f5;
            if (mc5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - mc5Var7.a0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = mc5Var2.W;
            boolean z4 = mc5Var3.W;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - mc5Var3.getAlpha() : mc5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.l0.setAlpha(f5);
        ed2 ed2Var = this.j0;
        c7 c7Var = this.m0;
        ImageView imageView = this.w;
        if (ed2Var == null || !ed2Var.b.rtmp_stream) {
            c7Var.setAlpha(f5);
            c7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (lb5.u5) {
                imageView.setTranslationX((1.0f - this.a0) * (-hl.M(72.0f)));
            } else {
                imageView.setTranslationX(0.0f);
            }
        }
        int measuredWidth = getMeasuredWidth();
        TextView textView = this.e0;
        float measuredWidth2 = measuredWidth - textView.getMeasuredWidth();
        int measuredWidth3 = getMeasuredWidth();
        TextView textView2 = this.f0;
        float measuredWidth4 = measuredWidth3 - textView2.getMeasuredWidth();
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - hl.M(1.0f);
        n43 n43Var = this.d0;
        float f7 = n43Var.g;
        float A = (se4.A(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - hl.M(21.0f)) - (lb5.v5 ? hl.M(328.0f) : lb5.u5 ? hl.M(180.0f) : 0);
        textView.setTranslationX(A);
        textView2.setTranslationX(A);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        b81 b81Var = this.g0;
        b81Var.setTranslationX(A - hl.M(36.0f));
        b81Var.setTranslationY((a.getCurrentActionBarHeight() - b81Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(A - hl.M(44.0f));
        textView.setAlpha((1.0f - n43Var.g) * f5);
        textView2.setAlpha(n43Var.g * f5);
        b81Var.setAlpha(f5);
        float f8 = this.P;
        st stVar = this.J;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.P = f9;
            if (f9 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            stVar.invalidate();
        }
        boolean z5 = this.M;
        float f10 = this.O;
        if (z5) {
            if (f10 != 1.0f) {
                float f11 = f10 + 0.10666667f;
                this.O = f11;
                if (f11 > 1.0f) {
                    this.O = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f10 != 0.0f) {
            float f12 = f10 - 0.10666667f;
            this.O = f12;
            if (f12 < 0.0f) {
                this.O = 0.0f;
            } else {
                invalidate();
            }
        }
        if (lb5.u5) {
            stVar.setTranslationY(hl.M(16.0f));
        } else {
            stVar.setTranslationY((hl.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + hl.M(8.0f));
        }
        stVar.setAlpha(this.O * this.c);
        stVar.setScaleX((this.O * 0.5f) + 0.5f);
        stVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (lb5.v5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        d95 d95Var = this.H;
        if (d95Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < d95Var.getChildCount(); i3++) {
                qb5 qb5Var = (qb5) d95Var.getChildAt(i3);
                if (qb5Var.getVisibility() == 0 && qb5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(d95Var.getX() + qb5Var.getX(), d95Var.getY() + qb5Var.getY());
                    canvas.scale(qb5Var.getScaleX(), qb5Var.getScaleY(), qb5Var.getMeasuredWidth() / 2.0f, qb5Var.getMeasuredHeight() / 2.0f);
                    qb5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        ua5 ua5Var = this.G;
        if (!z) {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof mc5) {
                    mc5 mc5Var = (mc5) view;
                    if (mc5Var != this.E && mc5Var != this.F && !this.V && !mc5Var.y0) {
                        if (mc5Var.c == null) {
                            if (!lb5.v5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = ua5Var.getY() - getTop();
                        float measuredHeight = (ua5Var.getMeasuredHeight() + y) - ua5Var.getTranslationY();
                        float f = this.c;
                        if (mc5Var.d == null) {
                            f = 0.0f;
                        }
                        canvas.save();
                        float f2 = 1.0f - f;
                        canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
                        boolean drawChild2 = super.drawChild(canvas, view, j);
                        canvas.restore();
                        return drawChild2;
                    }
                } else if (!this.T) {
                    return super.drawChild(canvas, view, j);
                }
            }
        } else if ((view instanceof mc5) && ((mc5) view).y0) {
            float y2 = ua5Var.getY() - getTop();
            float measuredHeight2 = (ua5Var.getMeasuredHeight() + y2) - ua5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(mc5 mc5Var) {
        this.I.remove(mc5Var);
        long B1 = a77.B1(mc5Var.x.a.peer);
        this.x.put(B1, r2.get(B1, 0) - 1);
    }

    public final void f() {
        od5 od5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            od5Var = this;
            ofFloat.addUpdateListener(new du4(od5Var, this.z0, this.s0, this.t0, (byte) 1));
            od5Var.C0.addListener(new nd5(od5Var, (byte) 2));
            od5Var.C0.setDuration(350L);
            od5Var.C0.setInterpolator(v43.f);
            od5Var.C0.start();
            od5Var.h = System.currentTimeMillis();
        } else {
            od5Var = this;
        }
        od5Var.B0 = false;
        od5Var.u0 = false;
    }

    public abstract void g(boolean z);

    public UndoView getUndoView() {
        UndoView[] undoViewArr = this.L0;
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
    public final void h(fd2 fd2Var) {
        long B1;
        mc5 mc5Var;
        mc5 mc5Var2;
        ic5 ic5Var;
        sb5 sb5Var;
        qb5 qb5Var;
        sb5 sb5Var2;
        fd2 fd2Var2;
        fd2 fd2Var3 = this.e;
        if (fd2Var == null) {
            if (fd2Var3 == null) {
                return;
            } else {
                B1 = 0;
            }
        } else if (fd2Var.equals(fd2Var3)) {
            return;
        } else {
            B1 = a77.B1(fd2Var.a.peer);
        }
        mc5 mc5Var3 = this.E;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (mc5Var3 != null) {
            ArrayList arrayList = mc5Var3.m0;
            for (int i = 0; i < arrayList.size(); i++) {
                ((Runnable) arrayList.get(i)).run();
            }
            arrayList.clear();
        }
        ValueAnimator valueAnimator = this.O0;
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
        this.d = B1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        e41 e41Var = this.l0;
        lb5 lb5Var = this.k0;
        if (fd2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                mc5 mc5Var4 = this.E;
                if (mc5Var4.c != null || mc5Var4.d != null || mc5Var4.e != null) {
                    fd2 fd2Var4 = mc5Var4.x;
                    if (ed2.E(fd2Var4.a, fd2Var4.b, this.j0)) {
                        this.E.h(false, true);
                    }
                }
                this.E.b(true);
                sb5 sb5Var3 = this.E.c;
                if (sb5Var3 != null) {
                    sb5Var3.setRenderer(null);
                }
                qb5 qb5Var2 = this.E.d;
                if (qb5Var2 != null) {
                    qb5Var2.setRenderer(null);
                }
                sb5 sb5Var4 = this.E.e;
                if (sb5Var4 != null) {
                    sb5Var4.setRenderer(null);
                }
                mc5 mc5Var5 = this.E;
                mc5Var5.animate().alpha(0.0f).setListener(new md5(this, mc5Var5, b2)).setDuration(350L).start();
            }
            e41Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.I;
                if (i2 >= arrayList2.size()) {
                    mc5Var = null;
                    break;
                } else {
                    if (((mc5) arrayList2.get(i2)).x.equals(fd2Var)) {
                        mc5Var = (mc5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            n43 n43Var = this.d0;
            if (mc5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    n43Var.a(false, false);
                    this.E.b(false);
                    mc5Var.b(false);
                    if (!this.N0) {
                        mc5 mc5Var6 = this.E;
                        if (mc5Var6.c != null || mc5Var6.d != null || mc5Var6.e != null) {
                            mc5Var2 = new mc5(this, this.j0, lb5Var);
                            mc5 mc5Var7 = this.E;
                            sb5 sb5Var5 = mc5Var7.c;
                            qb5 qb5Var3 = mc5Var7.d;
                            sb5 sb5Var6 = mc5Var7.e;
                            mc5Var2.c = sb5Var5;
                            mc5Var2.d = qb5Var3;
                            mc5Var2.e = sb5Var6;
                            mc5Var2.g(this.b, false);
                            mc5Var2.j(false);
                            sb5 sb5Var7 = this.E.c;
                            if (sb5Var7 != null) {
                                sb5Var7.setRenderer(mc5Var2);
                            }
                            qb5 qb5Var4 = this.E.d;
                            if (qb5Var4 != null) {
                                qb5Var4.setRenderer(mc5Var2);
                            }
                            sb5 sb5Var8 = this.E.e;
                            if (sb5Var8 != null) {
                                sb5Var8.setRenderer(mc5Var2);
                            }
                            mc5 mc5Var8 = new mc5(this, this.j0, lb5Var);
                            mc5Var8.x = mc5Var.x;
                            sb5 sb5Var9 = mc5Var.c;
                            qb5 qb5Var5 = mc5Var.d;
                            sb5 sb5Var10 = mc5Var.e;
                            mc5Var8.c = sb5Var9;
                            mc5Var8.d = qb5Var5;
                            mc5Var8.e = sb5Var10;
                            mc5Var8.g(this.b, false);
                            mc5Var8.j(false);
                            ic5Var = mc5Var8.a;
                            ic5Var.d.setAlpha(1.0f);
                            ic5Var.e.setAlpha(1.0f);
                            sb5Var = mc5Var.c;
                            if (sb5Var != null) {
                                sb5Var.setRenderer(mc5Var8);
                            }
                            qb5Var = mc5Var.d;
                            if (qb5Var != null) {
                                qb5Var.setRenderer(mc5Var8);
                            }
                            sb5Var2 = mc5Var.e;
                            if (sb5Var2 != null) {
                                sb5Var2.setRenderer(mc5Var8);
                            }
                            mc5Var8.F = true;
                            mc5Var8.setAlpha(0.0f);
                            this.F = this.E;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mc5Var8, (Property<mc5, Float>) property, 0.0f, 1.0f);
                            this.O0 = ofFloat;
                            ofFloat.addListener(new i8(this, mc5Var8, mc5Var, (byte) 7));
                            if (mc5Var2 != null) {
                                mc5Var2.setAlpha(0.0f);
                                mc5Var2.setScaleX(0.5f);
                                mc5Var2.setScaleY(0.5f);
                                mc5Var2.F = true;
                            }
                            uf4 uf4Var = new uf4((Object) this, (Object) mc5Var, (Object) mc5Var2, (byte) 23);
                            if (ic5Var.d.c.P) {
                                hl.e3(uf4Var, 250L);
                                mc5Var8.m0.add(uf4Var);
                            } else {
                                uf4Var.run();
                            }
                            d();
                            this.E = mc5Var8;
                            mc5Var8.h(true, false);
                            j();
                        }
                    }
                    mc5Var2 = null;
                    mc5 mc5Var82 = new mc5(this, this.j0, lb5Var);
                    mc5Var82.x = mc5Var.x;
                    sb5 sb5Var92 = mc5Var.c;
                    qb5 qb5Var52 = mc5Var.d;
                    sb5 sb5Var102 = mc5Var.e;
                    mc5Var82.c = sb5Var92;
                    mc5Var82.d = qb5Var52;
                    mc5Var82.e = sb5Var102;
                    mc5Var82.g(this.b, false);
                    mc5Var82.j(false);
                    ic5Var = mc5Var82.a;
                    ic5Var.d.setAlpha(1.0f);
                    ic5Var.e.setAlpha(1.0f);
                    sb5Var = mc5Var.c;
                    if (sb5Var != null) {
                    }
                    qb5Var = mc5Var.d;
                    if (qb5Var != null) {
                    }
                    sb5Var2 = mc5Var.e;
                    if (sb5Var2 != null) {
                    }
                    mc5Var82.F = true;
                    mc5Var82.setAlpha(0.0f);
                    this.F = this.E;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mc5Var82, (Property<mc5, Float>) property, 0.0f, 1.0f);
                    this.O0 = ofFloat2;
                    ofFloat2.addListener(new i8(this, mc5Var82, mc5Var, (byte) 7));
                    if (mc5Var2 != null) {
                    }
                    uf4 uf4Var2 = new uf4((Object) this, (Object) mc5Var, (Object) mc5Var2, (byte) 23);
                    if (ic5Var.d.c.P) {
                    }
                    d();
                    this.E = mc5Var82;
                    mc5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.E = mc5Var;
                    mc5Var.h(true, true);
                    invalidate();
                    n43Var.a(this.f, false);
                }
            } else if (this.b) {
                mc5 mc5Var9 = this.E;
                if (mc5Var9.c == null) {
                    if (!((mc5Var9.d != null) | (mc5Var9.e != null))) {
                        mc5Var9.b(true);
                        mc5 mc5Var10 = new mc5(this, this.j0, lb5Var);
                        mc5Var10.x = fd2Var;
                        mc5Var10.g(this.b, false);
                        mc5Var10.h(true, false);
                        mc5Var10.F = true;
                        mc5Var10.setAlpha(0.0f);
                        this.F = this.E;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.O0 = ofFloat3;
                        ofFloat3.addUpdateListener(new lk(this, mc5Var10, (byte) 16));
                        this.O0.addListener(new md5(this, mc5Var10, objArr2 == true ? 1 : 0));
                        this.O0.start();
                        d();
                        this.E = mc5Var10;
                        mc5Var10.h(true, false);
                        this.E.j(false);
                        j();
                    }
                }
                mc5Var9.b(false);
                mc5 mc5Var11 = new mc5(this, this.j0, lb5Var);
                mc5 mc5Var12 = this.E;
                sb5 sb5Var11 = mc5Var12.c;
                qb5 qb5Var6 = mc5Var12.d;
                sb5 sb5Var12 = mc5Var12.e;
                mc5Var11.c = sb5Var11;
                mc5Var11.d = qb5Var6;
                mc5Var11.e = sb5Var12;
                mc5Var11.g(this.b, false);
                mc5Var11.j(false);
                sb5 sb5Var13 = this.E.c;
                if (sb5Var13 != null) {
                    sb5Var13.setRenderer(mc5Var11);
                }
                qb5 qb5Var7 = this.E.d;
                if (qb5Var7 != null) {
                    qb5Var7.setRenderer(mc5Var11);
                }
                sb5 sb5Var14 = this.E.e;
                if (sb5Var14 != null) {
                    sb5Var14.setRenderer(mc5Var11);
                }
                mc5Var11.setAlpha(0.0f);
                mc5Var11.setScaleX(0.5f);
                mc5Var11.setScaleY(0.5f);
                mc5Var11.F = true;
                vf4 vf4Var = new vf4(this, mc5Var11, (byte) 25);
                if (mc5Var11.a.d.c.P) {
                    vf4Var.run();
                } else {
                    hl.e3(vf4Var, 250L);
                    mc5Var11.m0.add(vf4Var);
                }
                mc5 mc5Var102 = new mc5(this, this.j0, lb5Var);
                mc5Var102.x = fd2Var;
                mc5Var102.g(this.b, false);
                mc5Var102.h(true, false);
                mc5Var102.F = true;
                mc5Var102.setAlpha(0.0f);
                this.F = this.E;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.O0 = ofFloat32;
                ofFloat32.addUpdateListener(new lk(this, mc5Var102, (byte) 16));
                this.O0.addListener(new md5(this, mc5Var102, objArr2 == true ? 1 : 0));
                this.O0.start();
                d();
                this.E = mc5Var102;
                mc5Var102.h(true, false);
                this.E.j(false);
                j();
            } else {
                this.b = true;
                d();
                mc5 mc5Var13 = new mc5(this, this.j0, lb5Var);
                this.E = mc5Var13;
                mc5Var13.x = fd2Var;
                mc5Var13.g(this.b, false);
                this.E.h(true, false);
                this.E.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.E, (Property<mc5, Float>) property, 0.0f, 1.0f);
                this.O0 = ofFloat4;
                ofFloat4.addListener(new nd5(this, objArr == true ? 1 : 0));
                this.O0.start();
                invalidate();
                n43Var.a(this.f, false);
            }
            e41Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                e41Var.setVisibility(0);
                this.m0.setVisibility(0);
                this.f0.setVisibility(0);
                this.g0.setVisibility(0);
            } else {
                setUiVisible(true);
                if (this.h0) {
                    this.h0 = false;
                    hl.r(this.i0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new ld5(this, b));
            mc5 mc5Var14 = this.E;
            mc5Var14.r = true;
            int i3 = lb5Var.a;
            this.M0 = this.H0;
            this.y.d();
            this.r.addListener(new md5(this, mc5Var14, b));
            this.r.setInterpolator(v43.f);
            this.r.setDuration(350L);
            ic5 ic5Var2 = this.E.a;
            ValueAnimator valueAnimator4 = this.r;
            if (ic5Var2.F) {
                ic5Var2.H.add(valueAnimator4);
            } else {
                valueAnimator4.start();
            }
        }
        b(this.e == null);
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i >= arrayList.size()) {
                return;
            }
            if (a77.B1(((mc5) arrayList.get(i)).x.a.peer) == a77.B1(groupCallParticipant.peer)) {
                ((mc5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = lb5.v5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = hl.M(328.0f);
        } else if (lb5.u5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = hl.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.o0.setVisibility((!lb5.u5 || lb5.v5) ? 8 : 0);
        b81 b81Var = this.g0;
        b81Var.getLayoutParams().height = hl.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        b81Var.getLayoutParams().width = hl.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.J.getLayoutParams()).rightMargin = lb5.u5 ? hl.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.L0[i3].getLayoutParams();
            if (this.N0) {
                marginLayoutParams.rightMargin = hl.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = lb5.u5 ? hl.M(180.0f) : 0;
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
        boolean z2 = this.I0;
        lb5 lb5Var = this.k0;
        if ((z2 || this.H0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.I0 = false;
            if (this.H0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.J0) <= hl.M(120.0f)) {
                    b(false);
                } else {
                    lb5Var.W0(null);
                }
            }
            invalidate();
        }
        if (!this.b || (!(this.I0 || this.H0 || this.E0 || this.B0 || this.u0 || this.A0 || motionEvent.getActionMasked() == 0) || this.E == null)) {
            f();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.I0 = false;
            this.H0 = false;
            this.B0 = false;
            this.u0 = false;
            this.A0 = false;
        }
        if (motionEvent.getActionMasked() == 0 && this.K0 != null) {
            this.I0 = false;
            this.H0 = true;
            this.G0 = motionEvent.getY() - this.J0;
            this.K0.removeAllListeners();
            this.K0.cancel();
            this.K0 = null;
        } else if (this.K0 != null) {
            f();
            return false;
        }
        mc5 mc5Var = this.E;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        fx0 fx0Var = mc5Var.O;
        Rect rect = mc5Var.z0;
        fx0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.H0) {
                RectF rectF = hl.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.E.getMeasuredWidth() + ((lb5.u5 && this.W) ? -hl.M(90.0f) : 0), this.E.getMeasuredHeight() + ((lb5.u5 || !this.W) ? 0 : -hl.M(90.0f)));
                if (rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.D0 = System.currentTimeMillis();
                    this.E0 = true;
                    this.I0 = true;
                    this.F0 = motionEvent.getX();
                    this.G0 = motionEvent.getY();
                }
            } else if ((this.I0 || this.H0 || this.E0) && motionEvent.getActionMasked() == 2) {
                float abs = Math.abs(this.F0 - motionEvent.getX());
                float f = this.a;
                if (abs > f || Math.abs(this.G0 - motionEvent.getY()) > f) {
                    this.E0 = false;
                }
                if (this.I0 && !this.A0 && Math.abs(this.G0 - motionEvent.getY()) > (r8 << 1)) {
                    this.G0 = motionEvent.getY();
                    this.I0 = false;
                    this.H0 = true;
                } else if (this.H0) {
                    this.J0 = motionEvent.getY() - this.G0;
                    invalidate();
                }
                if (this.I0 && Math.abs(this.F0 - motionEvent.getX()) > (r8 << 2)) {
                    this.I0 = false;
                }
            }
            if (this.E0 && motionEvent.getActionMasked() == 1 && System.currentTimeMillis() - this.D0 < 200) {
                this.E0 = false;
                if (this.M) {
                    RectF rectF2 = hl.P;
                    st stVar = this.J;
                    rectF2.set(stVar.getX(), stVar.getY(), stVar.getX() + stVar.getWidth(), stVar.getY() + stVar.getHeight());
                    if (this.j0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.j0.f.size(); i++) {
                            if (this.N == a77.B1(((fd2) this.j0.f.get(i)).a.peer)) {
                                lb5Var.W0((fd2) this.j0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            lb5Var.W0(new fd2((TLRPC.GroupCallParticipant) this.j0.d.f(this.N), false));
                            z = true;
                        }
                        if (!z) {
                            setUiVisible(!this.W);
                        }
                        this.J0 = 0.0f;
                        invalidate();
                    }
                }
                z = false;
                if (!z) {
                }
                this.J0 = 0.0f;
                invalidate();
            }
            if (!this.E.W || this.H0) {
                f();
                if (this.E0 || this.H0 || this.I0) {
                    return true;
                }
            } else {
                if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
                    if (motionEvent.getActionMasked() == 0) {
                        jqc jqcVar = this.E.a.d;
                        RectF rectF3 = hl.P;
                        rectF3.set(jqcVar.getX(), jqcVar.getY(), jqcVar.getX() + jqcVar.getMeasuredWidth(), jqcVar.getY() + jqcVar.getMeasuredHeight());
                        rectF3.inset(((jqcVar.getMeasuredHeight() * this.E.a.U) - jqcVar.getMeasuredHeight()) / 2.0f, ((jqcVar.getMeasuredWidth() * this.E.a.U) - jqcVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = lb5.u5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.E.getMeasuredWidth() - hl.M(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.E.getMeasuredHeight() - hl.M(90.0f));
                        }
                        boolean contains = rectF3.contains(motionEvent.getX(), motionEvent.getY());
                        this.B0 = contains;
                        if (!contains) {
                            f();
                            return this.I0;
                        }
                    }
                    if (!this.u0 && motionEvent.getPointerCount() == 2) {
                        this.r0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                        float x2 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                        this.v0 = x2;
                        this.p0 = x2;
                        float y2 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                        this.w0 = y2;
                        this.q0 = y2;
                        this.z0 = 1.0f;
                        this.x0 = motionEvent.getPointerId(0);
                        this.y0 = motionEvent.getPointerId(1);
                        this.u0 = true;
                    }
                } else if (motionEvent.getActionMasked() == 2 && this.u0) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < motionEvent.getPointerCount(); i4++) {
                        if (this.x0 == motionEvent.getPointerId(i4)) {
                            i2 = i4;
                        }
                        if (this.y0 == motionEvent.getPointerId(i4)) {
                            i3 = i4;
                        }
                    }
                    if (i2 == -1 || i3 == -1) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        f();
                        return this.I0;
                    }
                    float hypot = ((float) Math.hypot(motionEvent.getX(i3) - motionEvent.getX(i2), motionEvent.getY(i3) - motionEvent.getY(i2))) / this.r0;
                    this.z0 = hypot;
                    if (hypot > 1.005f && !this.A0) {
                        this.r0 = (float) Math.hypot(motionEvent.getX(i3) - motionEvent.getX(i2), motionEvent.getY(i3) - motionEvent.getY(i2));
                        float x3 = (motionEvent.getX(i3) + motionEvent.getX(i2)) / 2.0f;
                        this.v0 = x3;
                        this.p0 = x3;
                        float y3 = (motionEvent.getY(i3) + motionEvent.getY(i2)) / 2.0f;
                        this.w0 = y3;
                        this.q0 = y3;
                        this.z0 = 1.0f;
                        this.s0 = 0.0f;
                        this.t0 = 0.0f;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.A0 = true;
                        this.u0 = true;
                    }
                    float x4 = (motionEvent.getX(i3) + motionEvent.getX(i2)) / 2.0f;
                    float y4 = (motionEvent.getY(i3) + motionEvent.getY(i2)) / 2.0f;
                    float f3 = this.p0 - x4;
                    float f4 = this.q0 - y4;
                    float f5 = -f3;
                    float f6 = this.z0;
                    this.s0 = f5 / f6;
                    this.t0 = (-f4) / f6;
                    invalidate();
                } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((this.x0 == motionEvent.getPointerId(0) && this.y0 == motionEvent.getPointerId(1)) || (this.x0 == motionEvent.getPointerId(1) && this.y0 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    f();
                }
                if (this.B0 || this.E0 || this.I0) {
                }
            }
        }
        return false;
    }

    public void setGroupCall(ed2 ed2Var) {
        this.j0 = ed2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.N0 != z) {
            this.N0 = z;
            e41 e41Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) e41Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? hl.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -hl.M(8.0f) : 0;
            if (this.N0) {
                e41Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            gd0 gd0Var = new gd0(false);
            gd0Var.a(-1);
            e41Var.setImageDrawable(gd0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            mc5 mc5Var = this.E;
            if (mc5Var != null) {
                mc5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        jc0 jc0Var;
        boolean z2;
        int i;
        long j;
        TLRPC.Chat M0;
        TLRPC.User user;
        if (!this.b || this.N0 || this.e == null || this.r != null || this.j0 == null) {
            if (this.M) {
                this.M = false;
                this.O = 0.0f;
                return;
            }
            return;
        }
        int i2 = this.k0.a;
        long j2 = 500;
        if (System.currentTimeMillis() - this.P0 < 500) {
            if (this.Q0 == null) {
                ub5 ub5Var = new ub5(this, (byte) 4);
                this.Q0 = ub5Var;
                hl.e3(ub5Var, (System.currentTimeMillis() - this.P0) + 50);
                return;
            }
            return;
        }
        this.P0 = System.currentTimeMillis();
        int i3 = 0;
        int i4 = 0;
        SpannableStringBuilder spannableStringBuilder = null;
        while (true) {
            int m = this.j0.P.m();
            jc0Var = this.K;
            if (i3 >= m) {
                break;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i3));
            if (groupCallParticipant.self || groupCallParticipant.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (a77.B1(this.e.a.peer) == a77.B1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long B1 = a77.B1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.N = a77.B1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (B1 > 0) {
                                user = ef7.s1(i2).X1(Long.valueOf(B1));
                                M0 = null;
                            } else {
                                M0 = ef7.s1(i2).M0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                jc0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(jfc.k(user, true), new xbc(hl.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new xbc(hl.o()), 0);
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
        boolean z4 = this.M;
        TextView textView = this.L;
        if (!z4 && z3) {
            z2 = false;
        } else {
            if (!z3 && z4) {
                this.M = z3;
                invalidate();
                return;
            }
            if (z4 && z3) {
                st stVar = this.J;
                this.Q = stVar.getLeft();
                this.S = stVar.getRight();
                this.R = textView.getLeft();
                this.P = 0.0f;
            }
            z2 = z;
        }
        if (!z3) {
            this.M = z3;
            invalidate();
            return;
        }
        String J0 = xd6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? hl.M(40.0f) : i4 == 2 ? hl.M(64.0f) : hl.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = hl.M(16.0f);
        this.M = z3;
        invalidate();
        while (i4 < 3) {
            jc0Var.b(i4, i2, null);
            i4++;
        }
        jc0Var.a(z2);
    }
}
