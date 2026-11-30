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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class kc5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public hb5 E;
    public boolean E0;
    public hb5 F;
    public float F0;
    public final q95 G;
    public float G0;
    public final z75 H;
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
    public ib5 Q0;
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
    public final l43 d0;
    public ed2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final b81 g0;
    public long h;
    public boolean h0;
    public final i04 i0;
    public dd2 j0;
    public final ha5 k0;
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
    public final on y;
    public int y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public kc5(LaunchActivity launchActivity, q95 q95Var, z75 z75Var, ArrayList arrayList, dd2 dd2Var, ha5 ha5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new on(null);
        this.P = 1.0f;
        final byte b = 1;
        this.W = true;
        final d85 d85Var = (d85) this;
        this.i0 = new i04(d85Var, (byte) 13);
        this.z0 = 1.0f;
        byte b2 = 2;
        this.L0 = new UndoView[2];
        this.G = q95Var;
        this.H = z75Var;
        this.I = arrayList;
        this.j0 = dd2Var;
        this.k0 = ha5Var;
        e41 e41Var = new e41(launchActivity, b2);
        this.l0 = e41Var;
        gd0 gd0Var = new gd0(false);
        gd0Var.a(-1);
        e41Var.setImageDrawable(gd0Var);
        e41Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        e41Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        e41Var.setBackground(pqb.f0(en2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, en2.o(-16777216, ep7.y1)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, que.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, en2.o(-16777216, ep7.y1)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, que.e(ep7.p2, -1, 5));
        addView(e41Var, que.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        e41Var.setOnClickListener(new View.OnClickListener() { // from class: gc5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                d85 d85Var2 = d85Var;
                switch (b3) {
                    case 0:
                        d85Var2.R0.onBackPressed();
                        break;
                    default:
                        if (d85Var2.b) {
                            boolean z = !d85Var2.f;
                            d85Var2.f = z;
                            d85Var2.d0.a(z, true);
                            d85Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        c7 c7Var = new c7(b2, launchActivity, d85Var);
        this.m0 = c7Var;
        int M = gl.M(20.0f);
        int o = en2.o(-1, 100);
        hf0 i0 = pqb.i0(M, M, M, M, 0, o, o);
        b81 b81Var = new b81((Object) d85Var, (Context) launchActivity, (Object) i0, (byte) 9);
        this.g0 = b81Var;
        b81Var.setOnClickListener(new View.OnClickListener() { // from class: gc5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                d85 d85Var2 = d85Var;
                switch (b3) {
                    case 0:
                        d85Var2.R0.onBackPressed();
                        break;
                    default:
                        if (d85Var2.b) {
                            boolean z = !d85Var2.f;
                            d85Var2.f = z;
                            d85Var2.d0.a(z, true);
                            d85Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        i0.setCallback(b81Var);
        addView(b81Var);
        l43 l43Var = new l43(launchActivity, R.drawable.msg_pin_filled, -1);
        this.d0 = l43Var;
        float f = -gl.M(1.0f);
        float M2 = gl.M(2.0f);
        float M3 = gl.M(1.0f);
        l43Var.i = f;
        l43Var.j = M2;
        l43Var.k = M3;
        l43Var.invalidateSelf();
        c7Var.setImageDrawable(l43Var);
        c7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        addView(c7Var, que.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        textView.setText(sc6.M0(2131752572, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(sc6.M0(2131752571, null));
        addView(textView, que.e(-2, -2, 51));
        addView(textView2, que.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(sc6.M0(2131754803, null));
        int M4 = gl.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(pqb.f0(en2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new se3(d85Var, ha5Var, (byte) 25));
        addView(imageView, que.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        st stVar = new st(d85Var, launchActivity, pqb.b0(gl.M(18.0f), en2.o(pqb.w0(null, pqb.kh, false), ep7.h3)), (byte) 18);
        this.J = stVar;
        jc0 jc0Var = new jc0(launchActivity, true);
        this.K = jc0Var;
        jc0Var.setStyle(10);
        stVar.setClipChildren(false);
        stVar.setClipToPadding(false);
        stVar.addView(jc0Var, que.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        stVar.addView(textView3, que.e(-2, -2, 16));
        addView(stVar, que.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new ns1(d85Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(gl.M(10.0f));
            addView(this.L0[i], que.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(ha5.v5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            ha5 ha5Var = ((d85) this).R0;
            if (ha5Var.T3 != null) {
                ha5Var.o5.a(!r1.W, true);
            }
            i04 i04Var = this.i0;
            if (!z || !this.b) {
                this.h0 = false;
                gl.r(i04Var);
            } else if (!this.h0) {
                this.h0 = true;
                gl.e3(i04Var, 3000L);
            }
            hb5 hb5Var = this.E;
            if (hb5Var != null) {
                hb5Var.requestLayout();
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
            ofFloat.addUpdateListener(new hc5(this, b));
            this.K0.addListener(new jc5(this, b2));
            ValueAnimator valueAnimator = this.K0;
            t43 t43Var = t43.f;
            valueAnimator.setInterpolator(t43Var);
            this.K0.setDuration(z ? 350L : 200L);
            this.K0.setInterpolator(t43Var);
            hb5 hb5Var = this.E;
            if (hb5Var != null) {
                db5 db5Var = hb5Var.a;
                ValueAnimator valueAnimator2 = this.K0;
                if (db5Var.F) {
                    db5Var.H.add(valueAnimator2);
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
        hb5 hb5Var = this.E;
        if (hb5Var != null) {
            if (hb5Var.o0 || hb5Var.p0 != 0.0f) {
                hb5Var.o0 = false;
                hb5Var.p0 = 0.0f;
                hb5Var.a.invalidate();
                hb5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hb5 hb5Var;
        hb5 hb5Var2;
        hb5 hb5Var3;
        UndoView[] undoViewArr;
        if (ha5.v5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            q95 q95Var = this.G;
            float y = q95Var.getY() - getTop();
            float measuredHeight = (q95Var.getMeasuredHeight() + y) - q95Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = ha5.v5;
            if (!z && (hb5Var = this.E) != null && !hb5Var.P && hb5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            hb5 hb5Var4 = this.F;
            if (hb5Var4 != null && hb5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            hb5 hb5Var5 = this.E;
            if (hb5Var5 != null && hb5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = gl.P;
                    rectF.set(this.E.getX(), this.E.getY(), this.E.getX() + this.E.getMeasuredWidth(), this.E.getY() + this.E.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.E.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.H0 || this.K0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((ha5.u5 || ha5.v5) ? 0 : gl.M(90.0f)));
                }
                canvas.translate(this.E.getX(), this.E.getY());
                hb5 hb5Var6 = this.E;
                float f3 = this.J0;
                if (hb5Var6.o0 != z2 || hb5Var6.p0 != f3) {
                    hb5Var6.o0 = z2;
                    hb5Var6.p0 = f3;
                    hb5Var6.a.invalidate();
                    hb5Var6.invalidate();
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
                float f4 = ha5.u5 ? 0.0f : (1.0f - this.a0) * (-gl.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (ha5.u5 ? 0 : gl.M(90.0f))) + f4) - gl.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i].getX() - gl.M(8.0f), undoViewArr2[i].getY() - gl.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - gl.M(8.0f), ((undoViewArr2[i].getY() - (ha5.u5 ? 0 : gl.M(90.0f))) + f4) - gl.M(26.0f));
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
        if (valueAnimator == null || (hb5Var2 = this.F) == null || (hb5Var3 = this.E) == null) {
            hb5 hb5Var7 = this.E;
            float f6 = 255.0f * f5;
            if (hb5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - hb5Var7.a0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = hb5Var2.W;
            boolean z4 = hb5Var3.W;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - hb5Var3.getAlpha() : hb5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.l0.setAlpha(f5);
        dd2 dd2Var = this.j0;
        c7 c7Var = this.m0;
        ImageView imageView = this.w;
        if (dd2Var == null || !dd2Var.b.rtmp_stream) {
            c7Var.setAlpha(f5);
            c7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (ha5.u5) {
                imageView.setTranslationX((1.0f - this.a0) * (-gl.M(72.0f)));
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
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - gl.M(1.0f);
        l43 l43Var = this.d0;
        float f7 = l43Var.g;
        float A = (me4.A(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - gl.M(21.0f)) - (ha5.v5 ? gl.M(328.0f) : ha5.u5 ? gl.M(180.0f) : 0);
        textView.setTranslationX(A);
        textView2.setTranslationX(A);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        b81 b81Var = this.g0;
        b81Var.setTranslationX(A - gl.M(36.0f));
        b81Var.setTranslationY((a.getCurrentActionBarHeight() - b81Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(A - gl.M(44.0f));
        textView.setAlpha((1.0f - l43Var.g) * f5);
        textView2.setAlpha(l43Var.g * f5);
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
        if (ha5.u5) {
            stVar.setTranslationY(gl.M(16.0f));
        } else {
            stVar.setTranslationY((gl.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + gl.M(8.0f));
        }
        stVar.setAlpha(this.O * this.c);
        stVar.setScaleX((this.O * 0.5f) + 0.5f);
        stVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (ha5.v5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        z75 z75Var = this.H;
        if (z75Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < z75Var.getChildCount(); i3++) {
                ma5 ma5Var = (ma5) z75Var.getChildAt(i3);
                if (ma5Var.getVisibility() == 0 && ma5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(z75Var.getX() + ma5Var.getX(), z75Var.getY() + ma5Var.getY());
                    canvas.scale(ma5Var.getScaleX(), ma5Var.getScaleY(), ma5Var.getMeasuredWidth() / 2.0f, ma5Var.getMeasuredHeight() / 2.0f);
                    ma5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        q95 q95Var = this.G;
        if (!z) {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof hb5) {
                    hb5 hb5Var = (hb5) view;
                    if (hb5Var != this.E && hb5Var != this.F && !this.V && !hb5Var.y0) {
                        if (hb5Var.c == null) {
                            if (!ha5.v5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = q95Var.getY() - getTop();
                        float measuredHeight = (q95Var.getMeasuredHeight() + y) - q95Var.getTranslationY();
                        float f = this.c;
                        if (hb5Var.d == null) {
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
        } else if ((view instanceof hb5) && ((hb5) view).y0) {
            float y2 = q95Var.getY() - getTop();
            float measuredHeight2 = (q95Var.getMeasuredHeight() + y2) - q95Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(hb5 hb5Var) {
        this.I.remove(hb5Var);
        long B1 = y57.B1(hb5Var.x.a.peer);
        this.x.put(B1, r2.get(B1, 0) - 1);
    }

    public final void f() {
        kc5 kc5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            kc5Var = this;
            ofFloat.addUpdateListener(new yt4(kc5Var, this.z0, this.s0, this.t0, (byte) 1));
            kc5Var.C0.addListener(new jc5(kc5Var, (byte) 2));
            kc5Var.C0.setDuration(350L);
            kc5Var.C0.setInterpolator(t43.f);
            kc5Var.C0.start();
            kc5Var.h = System.currentTimeMillis();
        } else {
            kc5Var = this;
        }
        kc5Var.B0 = false;
        kc5Var.u0 = false;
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
    public final void h(ed2 ed2Var) {
        long B1;
        hb5 hb5Var;
        hb5 hb5Var2;
        db5 db5Var;
        oa5 oa5Var;
        ma5 ma5Var;
        oa5 oa5Var2;
        ed2 ed2Var2;
        ed2 ed2Var3 = this.e;
        if (ed2Var == null) {
            if (ed2Var3 == null) {
                return;
            } else {
                B1 = 0;
            }
        } else if (ed2Var.equals(ed2Var3)) {
            return;
        } else {
            B1 = y57.B1(ed2Var.a.peer);
        }
        hb5 hb5Var3 = this.E;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (hb5Var3 != null) {
            ArrayList arrayList = hb5Var3.m0;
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
        if (sharedInstance != null && (ed2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(ed2Var2.a, false, ed2Var2.b);
        }
        this.e = ed2Var;
        byte b = 1;
        if (sharedInstance != null && ed2Var != null) {
            sharedInstance.requestFullScreen(ed2Var.a, true, ed2Var.b);
        }
        this.d = B1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        e41 e41Var = this.l0;
        ha5 ha5Var = this.k0;
        if (ed2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                hb5 hb5Var4 = this.E;
                if (hb5Var4.c != null || hb5Var4.d != null || hb5Var4.e != null) {
                    ed2 ed2Var4 = hb5Var4.x;
                    if (dd2.E(ed2Var4.a, ed2Var4.b, this.j0)) {
                        this.E.h(false, true);
                    }
                }
                this.E.b(true);
                oa5 oa5Var3 = this.E.c;
                if (oa5Var3 != null) {
                    oa5Var3.setRenderer(null);
                }
                ma5 ma5Var2 = this.E.d;
                if (ma5Var2 != null) {
                    ma5Var2.setRenderer(null);
                }
                oa5 oa5Var4 = this.E.e;
                if (oa5Var4 != null) {
                    oa5Var4.setRenderer(null);
                }
                hb5 hb5Var5 = this.E;
                hb5Var5.animate().alpha(0.0f).setListener(new ic5(this, hb5Var5, b2)).setDuration(350L).start();
            }
            e41Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.I;
                if (i2 >= arrayList2.size()) {
                    hb5Var = null;
                    break;
                } else {
                    if (((hb5) arrayList2.get(i2)).x.equals(ed2Var)) {
                        hb5Var = (hb5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            l43 l43Var = this.d0;
            if (hb5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    l43Var.a(false, false);
                    this.E.b(false);
                    hb5Var.b(false);
                    if (!this.N0) {
                        hb5 hb5Var6 = this.E;
                        if (hb5Var6.c != null || hb5Var6.d != null || hb5Var6.e != null) {
                            hb5Var2 = new hb5(this, this.j0, ha5Var);
                            hb5 hb5Var7 = this.E;
                            oa5 oa5Var5 = hb5Var7.c;
                            ma5 ma5Var3 = hb5Var7.d;
                            oa5 oa5Var6 = hb5Var7.e;
                            hb5Var2.c = oa5Var5;
                            hb5Var2.d = ma5Var3;
                            hb5Var2.e = oa5Var6;
                            hb5Var2.g(this.b, false);
                            hb5Var2.j(false);
                            oa5 oa5Var7 = this.E.c;
                            if (oa5Var7 != null) {
                                oa5Var7.setRenderer(hb5Var2);
                            }
                            ma5 ma5Var4 = this.E.d;
                            if (ma5Var4 != null) {
                                ma5Var4.setRenderer(hb5Var2);
                            }
                            oa5 oa5Var8 = this.E.e;
                            if (oa5Var8 != null) {
                                oa5Var8.setRenderer(hb5Var2);
                            }
                            hb5 hb5Var8 = new hb5(this, this.j0, ha5Var);
                            hb5Var8.x = hb5Var.x;
                            oa5 oa5Var9 = hb5Var.c;
                            ma5 ma5Var5 = hb5Var.d;
                            oa5 oa5Var10 = hb5Var.e;
                            hb5Var8.c = oa5Var9;
                            hb5Var8.d = ma5Var5;
                            hb5Var8.e = oa5Var10;
                            hb5Var8.g(this.b, false);
                            hb5Var8.j(false);
                            db5Var = hb5Var8.a;
                            db5Var.d.setAlpha(1.0f);
                            db5Var.e.setAlpha(1.0f);
                            oa5Var = hb5Var.c;
                            if (oa5Var != null) {
                                oa5Var.setRenderer(hb5Var8);
                            }
                            ma5Var = hb5Var.d;
                            if (ma5Var != null) {
                                ma5Var.setRenderer(hb5Var8);
                            }
                            oa5Var2 = hb5Var.e;
                            if (oa5Var2 != null) {
                                oa5Var2.setRenderer(hb5Var8);
                            }
                            hb5Var8.F = true;
                            hb5Var8.setAlpha(0.0f);
                            this.F = this.E;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hb5Var8, (Property<hb5, Float>) property, 0.0f, 1.0f);
                            this.O0 = ofFloat;
                            ofFloat.addListener(new i8(this, hb5Var8, hb5Var, (byte) 7));
                            if (hb5Var2 != null) {
                                hb5Var2.setAlpha(0.0f);
                                hb5Var2.setScaleX(0.5f);
                                hb5Var2.setScaleY(0.5f);
                                hb5Var2.F = true;
                            }
                            of4 of4Var = new of4((Object) this, (Object) hb5Var, (Object) hb5Var2, (byte) 23);
                            if (db5Var.d.c.P) {
                                gl.e3(of4Var, 250L);
                                hb5Var8.m0.add(of4Var);
                            } else {
                                of4Var.run();
                            }
                            d();
                            this.E = hb5Var8;
                            hb5Var8.h(true, false);
                            j();
                        }
                    }
                    hb5Var2 = null;
                    hb5 hb5Var82 = new hb5(this, this.j0, ha5Var);
                    hb5Var82.x = hb5Var.x;
                    oa5 oa5Var92 = hb5Var.c;
                    ma5 ma5Var52 = hb5Var.d;
                    oa5 oa5Var102 = hb5Var.e;
                    hb5Var82.c = oa5Var92;
                    hb5Var82.d = ma5Var52;
                    hb5Var82.e = oa5Var102;
                    hb5Var82.g(this.b, false);
                    hb5Var82.j(false);
                    db5Var = hb5Var82.a;
                    db5Var.d.setAlpha(1.0f);
                    db5Var.e.setAlpha(1.0f);
                    oa5Var = hb5Var.c;
                    if (oa5Var != null) {
                    }
                    ma5Var = hb5Var.d;
                    if (ma5Var != null) {
                    }
                    oa5Var2 = hb5Var.e;
                    if (oa5Var2 != null) {
                    }
                    hb5Var82.F = true;
                    hb5Var82.setAlpha(0.0f);
                    this.F = this.E;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(hb5Var82, (Property<hb5, Float>) property, 0.0f, 1.0f);
                    this.O0 = ofFloat2;
                    ofFloat2.addListener(new i8(this, hb5Var82, hb5Var, (byte) 7));
                    if (hb5Var2 != null) {
                    }
                    of4 of4Var2 = new of4((Object) this, (Object) hb5Var, (Object) hb5Var2, (byte) 23);
                    if (db5Var.d.c.P) {
                    }
                    d();
                    this.E = hb5Var82;
                    hb5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.E = hb5Var;
                    hb5Var.h(true, true);
                    invalidate();
                    l43Var.a(this.f, false);
                }
            } else if (this.b) {
                hb5 hb5Var9 = this.E;
                if (hb5Var9.c == null) {
                    if (!((hb5Var9.d != null) | (hb5Var9.e != null))) {
                        hb5Var9.b(true);
                        hb5 hb5Var10 = new hb5(this, this.j0, ha5Var);
                        hb5Var10.x = ed2Var;
                        hb5Var10.g(this.b, false);
                        hb5Var10.h(true, false);
                        hb5Var10.F = true;
                        hb5Var10.setAlpha(0.0f);
                        this.F = this.E;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.O0 = ofFloat3;
                        ofFloat3.addUpdateListener(new kk(this, hb5Var10, (byte) 16));
                        this.O0.addListener(new ic5(this, hb5Var10, objArr2 == true ? 1 : 0));
                        this.O0.start();
                        d();
                        this.E = hb5Var10;
                        hb5Var10.h(true, false);
                        this.E.j(false);
                        j();
                    }
                }
                hb5Var9.b(false);
                hb5 hb5Var11 = new hb5(this, this.j0, ha5Var);
                hb5 hb5Var12 = this.E;
                oa5 oa5Var11 = hb5Var12.c;
                ma5 ma5Var6 = hb5Var12.d;
                oa5 oa5Var12 = hb5Var12.e;
                hb5Var11.c = oa5Var11;
                hb5Var11.d = ma5Var6;
                hb5Var11.e = oa5Var12;
                hb5Var11.g(this.b, false);
                hb5Var11.j(false);
                oa5 oa5Var13 = this.E.c;
                if (oa5Var13 != null) {
                    oa5Var13.setRenderer(hb5Var11);
                }
                ma5 ma5Var7 = this.E.d;
                if (ma5Var7 != null) {
                    ma5Var7.setRenderer(hb5Var11);
                }
                oa5 oa5Var14 = this.E.e;
                if (oa5Var14 != null) {
                    oa5Var14.setRenderer(hb5Var11);
                }
                hb5Var11.setAlpha(0.0f);
                hb5Var11.setScaleX(0.5f);
                hb5Var11.setScaleY(0.5f);
                hb5Var11.F = true;
                pf4 pf4Var = new pf4(this, hb5Var11, (byte) 24);
                if (hb5Var11.a.d.c.P) {
                    pf4Var.run();
                } else {
                    gl.e3(pf4Var, 250L);
                    hb5Var11.m0.add(pf4Var);
                }
                hb5 hb5Var102 = new hb5(this, this.j0, ha5Var);
                hb5Var102.x = ed2Var;
                hb5Var102.g(this.b, false);
                hb5Var102.h(true, false);
                hb5Var102.F = true;
                hb5Var102.setAlpha(0.0f);
                this.F = this.E;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.O0 = ofFloat32;
                ofFloat32.addUpdateListener(new kk(this, hb5Var102, (byte) 16));
                this.O0.addListener(new ic5(this, hb5Var102, objArr2 == true ? 1 : 0));
                this.O0.start();
                d();
                this.E = hb5Var102;
                hb5Var102.h(true, false);
                this.E.j(false);
                j();
            } else {
                this.b = true;
                d();
                hb5 hb5Var13 = new hb5(this, this.j0, ha5Var);
                this.E = hb5Var13;
                hb5Var13.x = ed2Var;
                hb5Var13.g(this.b, false);
                this.E.h(true, false);
                this.E.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.E, (Property<hb5, Float>) property, 0.0f, 1.0f);
                this.O0 = ofFloat4;
                ofFloat4.addListener(new jc5(this, objArr == true ? 1 : 0));
                this.O0.start();
                invalidate();
                l43Var.a(this.f, false);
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
                    gl.r(this.i0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new hc5(this, b));
            hb5 hb5Var14 = this.E;
            hb5Var14.r = true;
            int i3 = ha5Var.a;
            this.M0 = this.H0;
            this.y.d();
            this.r.addListener(new ic5(this, hb5Var14, b));
            this.r.setInterpolator(t43.f);
            this.r.setDuration(350L);
            db5 db5Var2 = this.E.a;
            ValueAnimator valueAnimator4 = this.r;
            if (db5Var2.F) {
                db5Var2.H.add(valueAnimator4);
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
            if (y57.B1(((hb5) arrayList.get(i)).x.a.peer) == y57.B1(groupCallParticipant.peer)) {
                ((hb5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = ha5.v5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = gl.M(328.0f);
        } else if (ha5.u5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = gl.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.o0.setVisibility((!ha5.u5 || ha5.v5) ? 8 : 0);
        b81 b81Var = this.g0;
        b81Var.getLayoutParams().height = gl.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        b81Var.getLayoutParams().width = gl.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.J.getLayoutParams()).rightMargin = ha5.u5 ? gl.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.L0[i3].getLayoutParams();
            if (this.N0) {
                marginLayoutParams.rightMargin = gl.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = ha5.u5 ? gl.M(180.0f) : 0;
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
        ha5 ha5Var = this.k0;
        if ((z2 || this.H0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.I0 = false;
            if (this.H0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.J0) <= gl.M(120.0f)) {
                    b(false);
                } else {
                    ha5Var.W0(null);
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
        hb5 hb5Var = this.E;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        fx0 fx0Var = hb5Var.O;
        Rect rect = hb5Var.z0;
        fx0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.H0) {
                RectF rectF = gl.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.E.getMeasuredWidth() + ((ha5.u5 && this.W) ? -gl.M(90.0f) : 0), this.E.getMeasuredHeight() + ((ha5.u5 || !this.W) ? 0 : -gl.M(90.0f)));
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
                    RectF rectF2 = gl.P;
                    st stVar = this.J;
                    rectF2.set(stVar.getX(), stVar.getY(), stVar.getX() + stVar.getWidth(), stVar.getY() + stVar.getHeight());
                    if (this.j0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.j0.f.size(); i++) {
                            if (this.N == y57.B1(((ed2) this.j0.f.get(i)).a.peer)) {
                                ha5Var.W0((ed2) this.j0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            ha5Var.W0(new ed2((TLRPC.GroupCallParticipant) this.j0.d.f(this.N), false));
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
                        zoc zocVar = this.E.a.d;
                        RectF rectF3 = gl.P;
                        rectF3.set(zocVar.getX(), zocVar.getY(), zocVar.getX() + zocVar.getMeasuredWidth(), zocVar.getY() + zocVar.getMeasuredHeight());
                        rectF3.inset(((zocVar.getMeasuredHeight() * this.E.a.U) - zocVar.getMeasuredHeight()) / 2.0f, ((zocVar.getMeasuredWidth() * this.E.a.U) - zocVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = ha5.u5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.E.getMeasuredWidth() - gl.M(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.E.getMeasuredHeight() - gl.M(90.0f));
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

    public void setGroupCall(dd2 dd2Var) {
        this.j0 = dd2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.N0 != z) {
            this.N0 = z;
            e41 e41Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) e41Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? gl.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -gl.M(8.0f) : 0;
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
            hb5 hb5Var = this.E;
            if (hb5Var != null) {
                hb5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        jc0 jc0Var;
        boolean z2;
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
        int i = this.k0.a;
        long j = 500;
        byte b = 2;
        if (System.currentTimeMillis() - this.P0 < 500) {
            if (this.Q0 == null) {
                ib5 ib5Var = new ib5(this, b);
                this.Q0 = ib5Var;
                gl.e3(ib5Var, (System.currentTimeMillis() - this.P0) + 50);
                return;
            }
            return;
        }
        this.P0 = System.currentTimeMillis();
        int i2 = 0;
        int i3 = 0;
        SpannableStringBuilder spannableStringBuilder = null;
        while (true) {
            int m = this.j0.P.m();
            jc0Var = this.K;
            if (i2 >= m) {
                break;
            }
            long j2 = j;
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i2));
            if (!groupCallParticipant.self && !groupCallParticipant.muted_by_you && y57.B1(this.e.a.peer) != y57.B1(groupCallParticipant.peer)) {
                long B1 = y57.B1(groupCallParticipant.peer);
                if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime < j2) {
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                    }
                    if (i3 == 0) {
                        this.N = y57.B1(groupCallParticipant.peer);
                    }
                    if (i3 < 3) {
                        if (B1 > 0) {
                            user = ce7.s1(i).X1(Long.valueOf(B1));
                            M0 = null;
                        } else {
                            M0 = ce7.s1(i).M0(Long.valueOf(B1));
                            user = null;
                        }
                        if (user != null || M0 != null) {
                            jc0Var.b(i3, i, groupCallParticipant);
                            if (i3 != 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            if (user != null) {
                                spannableStringBuilder.append(cec.k(user, true), new qac(gl.o()), 0);
                            } else {
                                spannableStringBuilder.append(M0.title, new qac(gl.o()), 0);
                            }
                        }
                    }
                    i3++;
                    if (i3 == 3) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            i2++;
            j = j2;
        }
        boolean z3 = i3 != 0;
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
        String J0 = sc6.J0(i3, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i3 != 0 ? i3 == 1 ? gl.M(40.0f) : i3 == 2 ? gl.M(64.0f) : gl.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = gl.M(16.0f);
        this.M = z3;
        invalidate();
        while (i3 < 3) {
            jc0Var.b(i3, i, null);
            i3++;
        }
        jc0Var.a(z2);
    }
}
