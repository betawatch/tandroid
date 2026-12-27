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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class qn5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public pm5 H;
    public boolean H0;
    public pm5 I;
    public float I0;
    public final yk5 J;
    public float J0;
    public final gj5 K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final pga M;
    public float M0;
    public final bf0 N;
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
    public lb5 T0;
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
    public xg2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final v83 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final ya1 j0;
    public boolean k0;
    public final u04 l0;
    public wg2 m0;
    public float n;
    public final pl5 n0;
    public final x61 o0;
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
    public final pp y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public qn5(LaunchActivity launchActivity, yk5 yk5Var, gj5 gj5Var, ArrayList arrayList, wg2 wg2Var, pl5 pl5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new pp((int[]) null);
        this.S = 1.0f;
        final byte b = 1;
        this.c0 = true;
        final kj5 kj5Var = (kj5) this;
        this.l0 = new u04(kj5Var, (byte) 15);
        this.C0 = 1.0f;
        byte b2 = 2;
        this.O0 = new UndoView[2];
        this.J = yk5Var;
        this.K = gj5Var;
        this.L = arrayList;
        this.m0 = wg2Var;
        this.n0 = pl5Var;
        x61 x61Var = new x61(launchActivity, b2);
        this.o0 = x61Var;
        yf0 yf0Var = new yf0(false);
        yf0Var.a(-1);
        x61Var.setImageDrawable(yf0Var);
        x61Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        x61Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        x61Var.setBackground(ord.d0(gr2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, gr2.p(-16777216, e38.y1)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, tzg.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, gr2.p(-16777216, e38.y1)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, tzg.e(e38.p2, -1, 5));
        addView(x61Var, tzg.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        x61Var.setOnClickListener(new View.OnClickListener() { // from class: mn5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                kj5 kj5Var2 = kj5Var;
                switch (b3) {
                    case 0:
                        kj5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (kj5Var2.b) {
                            boolean z = !kj5Var2.f;
                            kj5Var2.f = z;
                            kj5Var2.g0.a(z, true);
                            kj5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        e7 e7Var = new e7(b2, launchActivity, kj5Var);
        this.p0 = e7Var;
        int M = an.M(20.0f);
        int p = gr2.p(-1, 100);
        e4a h0 = ord.h0(M, M, M, M, 0, p, p);
        ya1 ya1Var = new ya1((Object) kj5Var, (Context) launchActivity, (Object) h0, (byte) 8);
        this.j0 = ya1Var;
        ya1Var.setOnClickListener(new View.OnClickListener() { // from class: mn5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                kj5 kj5Var2 = kj5Var;
                switch (b3) {
                    case 0:
                        kj5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (kj5Var2.b) {
                            boolean z = !kj5Var2.f;
                            kj5Var2.f = z;
                            kj5Var2.g0.a(z, true);
                            kj5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        h0.setCallback(ya1Var);
        addView(ya1Var);
        v83 v83Var = new v83(launchActivity, R.drawable.msg_pin_filled);
        this.g0 = v83Var;
        float f = -an.M(1.0f);
        float M2 = an.M(2.0f);
        float M3 = an.M(1.0f);
        v83Var.i = f;
        v83Var.j = M2;
        v83Var.k = M3;
        v83Var.invalidateSelf();
        e7Var.setImageDrawable(v83Var);
        e7Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        addView(e7Var, tzg.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131752542, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(an.o());
        textView2.setText(qo6.M0(2131752541, null));
        addView(textView, tzg.e(-2, -2, 51));
        addView(textView2, tzg.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(qo6.M0(2131754803, null));
        int M4 = an.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(ord.d0(gr2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new qk3(kj5Var, pl5Var, (byte) 28));
        addView(imageView, tzg.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        pga pgaVar = new pga(kj5Var, launchActivity, ord.Z(an.M(18.0f), gr2.p(ord.v0(null, ord.ch, false), e38.h3)), (byte) 19);
        this.M = pgaVar;
        bf0 bf0Var = new bf0(launchActivity, true);
        this.N = bf0Var;
        bf0Var.setStyle(10);
        pgaVar.setClipChildren(false);
        pgaVar.setClipToPadding(false);
        pgaVar.addView(bf0Var, tzg.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        pgaVar.addView(textView3, tzg.e(-2, -2, 16));
        addView(pgaVar, tzg.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new bv1(kj5Var, launchActivity);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(an.M(10.0f));
            addView(this.O0[i], tzg.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(pl5.u5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            pl5 pl5Var = ((kj5) this).U0;
            if (pl5Var.S3 != null) {
                pl5Var.n5.a(!r1.c0, true);
            }
            u04 u04Var = this.l0;
            if (!z || !this.b) {
                this.k0 = false;
                an.r(u04Var);
            } else if (!this.k0) {
                this.k0 = true;
                an.i3(u04Var, 3000L);
            }
            pm5 pm5Var = this.H;
            if (pm5Var != null) {
                pm5Var.requestLayout();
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
            ofFloat.addUpdateListener(new nn5(this, b));
            this.N0.addListener(new pn5(this, b2));
            ValueAnimator valueAnimator = this.N0;
            d93 d93Var = d93.f;
            valueAnimator.setInterpolator(d93Var);
            this.N0.setDuration(z ? 350L : 200L);
            this.N0.setInterpolator(d93Var);
            pm5 pm5Var = this.H;
            if (pm5Var != null) {
                lm5 lm5Var = pm5Var.a;
                ValueAnimator valueAnimator2 = this.N0;
                if (lm5Var.I) {
                    lm5Var.K.add(valueAnimator2);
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
        pm5 pm5Var = this.H;
        if (pm5Var != null) {
            if (pm5Var.r0 || pm5Var.s0 != 0.0f) {
                pm5Var.r0 = false;
                pm5Var.s0 = 0.0f;
                pm5Var.a.invalidate();
                pm5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pm5 pm5Var;
        pm5 pm5Var2;
        pm5 pm5Var3;
        UndoView[] undoViewArr;
        if (pl5.u5) {
            this.W = true;
            super.dispatchDraw(canvas);
            this.W = false;
        }
        this.a0 = true;
        super.dispatchDraw(canvas);
        this.a0 = false;
        if (this.I != null || this.H != null) {
            yk5 yk5Var = this.J;
            float y = yk5Var.getY() - getTop();
            float measuredHeight = (yk5Var.getMeasuredHeight() + y) - yk5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = pl5.u5;
            if (!z && (pm5Var = this.H) != null && !pm5Var.S && pm5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            pm5 pm5Var4 = this.I;
            if (pm5Var4 != null && pm5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            pm5 pm5Var5 = this.H;
            if (pm5Var5 != null && pm5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = an.P;
                    rectF.set(this.H.getX(), this.H.getY(), this.H.getX() + this.H.getMeasuredWidth(), this.H.getY() + this.H.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.H.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.K0 || this.N0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((pl5.t5 || pl5.u5) ? 0 : an.M(90.0f)));
                }
                canvas.translate(this.H.getX(), this.H.getY());
                pm5 pm5Var6 = this.H;
                float f3 = this.M0;
                if (pm5Var6.r0 != z2 || pm5Var6.s0 != f3) {
                    pm5Var6.r0 = z2;
                    pm5Var6.s0 = f3;
                    pm5Var6.a.invalidate();
                    pm5Var6.invalidate();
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
                float f4 = pl5.t5 ? 0.0f : (1.0f - this.d0) * (-an.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (pl5.t5 ? 0 : an.M(90.0f))) + f4) - an.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i].getX() - an.M(8.0f), undoViewArr2[i].getY() - an.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - an.M(8.0f), ((undoViewArr2[i].getY() - (pl5.t5 ? 0 : an.M(90.0f))) + f4) - an.M(26.0f));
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
        if (valueAnimator == null || (pm5Var2 = this.I) == null || (pm5Var3 = this.H) == null) {
            pm5 pm5Var7 = this.H;
            float f6 = 255.0f * f5;
            if (pm5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - pm5Var7.d0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = pm5Var2.c0;
            boolean z4 = pm5Var3.c0;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - pm5Var3.getAlpha() : pm5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.o0.setAlpha(f5);
        wg2 wg2Var = this.m0;
        e7 e7Var = this.p0;
        ImageView imageView = this.w;
        if (wg2Var == null || !wg2Var.b.rtmp_stream) {
            e7Var.setAlpha(f5);
            e7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (pl5.t5) {
                imageView.setTranslationX((1.0f - this.d0) * (-an.M(72.0f)));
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
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - an.M(1.0f);
        v83 v83Var = this.g0;
        float f7 = v83Var.g;
        float z5 = (kl4.z(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - an.M(21.0f)) - (pl5.u5 ? an.M(328.0f) : pl5.t5 ? an.M(180.0f) : 0);
        textView.setTranslationX(z5);
        textView2.setTranslationX(z5);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        ya1 ya1Var = this.j0;
        ya1Var.setTranslationX(z5 - an.M(36.0f));
        ya1Var.setTranslationY((a.getCurrentActionBarHeight() - ya1Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(z5 - an.M(44.0f));
        textView.setAlpha((1.0f - v83Var.g) * f5);
        textView2.setAlpha(v83Var.g * f5);
        ya1Var.setAlpha(f5);
        float f8 = this.S;
        pga pgaVar = this.M;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.S = f9;
            if (f9 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            pgaVar.invalidate();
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
        if (pl5.t5) {
            pgaVar.setTranslationY(an.M(16.0f));
        } else {
            pgaVar.setTranslationY((an.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + an.M(8.0f));
        }
        pgaVar.setAlpha(this.R * this.c);
        pgaVar.setScaleX((this.R * 0.5f) + 0.5f);
        pgaVar.setScaleY((this.R * 0.5f) + 0.5f);
        if (pl5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        gj5 gj5Var = this.K;
        if (gj5Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < gj5Var.getChildCount(); i3++) {
                ul5 ul5Var = (ul5) gj5Var.getChildAt(i3);
                if (ul5Var.getVisibility() == 0 && ul5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(gj5Var.getX() + ul5Var.getX(), gj5Var.getY() + ul5Var.getY());
                    canvas.scale(ul5Var.getScaleX(), ul5Var.getScaleY(), ul5Var.getMeasuredWidth() / 2.0f, ul5Var.getMeasuredHeight() / 2.0f);
                    ul5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.a0;
        yk5 yk5Var = this.J;
        if (!z) {
            UndoView[] undoViewArr = this.O0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof pm5) {
                    pm5 pm5Var = (pm5) view;
                    if (pm5Var != this.H && pm5Var != this.I && !this.b0 && !pm5Var.B0) {
                        if (pm5Var.c == null) {
                            if (!pl5.u5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = yk5Var.getY() - getTop();
                        float measuredHeight = (yk5Var.getMeasuredHeight() + y) - yk5Var.getTranslationY();
                        float f = this.c;
                        if (pm5Var.d == null) {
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
        } else if ((view instanceof pm5) && ((pm5) view).B0) {
            float y2 = yk5Var.getY() - getTop();
            float measuredHeight2 = (yk5Var.getMeasuredHeight() + y2) - yk5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(pm5 pm5Var) {
        this.L.remove(pm5Var);
        long F1 = vh7.F1(pm5Var.x.a.peer);
        this.x.put(F1, r2.get(F1, 0) - 1);
    }

    public final void f() {
        qn5 qn5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            qn5Var = this;
            ofFloat.addUpdateListener(new d25(qn5Var, this.C0, this.v0, this.w0, (byte) 1));
            qn5Var.F0.addListener(new pn5(qn5Var, (byte) 2));
            qn5Var.F0.setDuration(350L);
            qn5Var.F0.setInterpolator(d93.f);
            qn5Var.F0.start();
            qn5Var.h = System.currentTimeMillis();
        } else {
            qn5Var = this;
        }
        qn5Var.E0 = false;
        qn5Var.x0 = false;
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
    public final void h(xg2 xg2Var) {
        long F1;
        pm5 pm5Var;
        pm5 pm5Var2;
        lm5 lm5Var;
        wl5 wl5Var;
        ul5 ul5Var;
        wl5 wl5Var2;
        xg2 xg2Var2;
        xg2 xg2Var3 = this.e;
        if (xg2Var == null) {
            if (xg2Var3 == null) {
                return;
            } else {
                F1 = 0;
            }
        } else if (xg2Var.equals(xg2Var3)) {
            return;
        } else {
            F1 = vh7.F1(xg2Var.a.peer);
        }
        pm5 pm5Var3 = this.H;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (pm5Var3 != null) {
            ArrayList arrayList = pm5Var3.p0;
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
        if (sharedInstance != null && (xg2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(xg2Var2.a, false, xg2Var2.b);
        }
        this.e = xg2Var;
        byte b = 1;
        if (sharedInstance != null && xg2Var != null) {
            sharedInstance.requestFullScreen(xg2Var.a, true, xg2Var.b);
        }
        this.d = F1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        x61 x61Var = this.o0;
        pl5 pl5Var = this.n0;
        if (xg2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                pm5 pm5Var4 = this.H;
                if (pm5Var4.c != null || pm5Var4.d != null || pm5Var4.e != null) {
                    xg2 xg2Var4 = pm5Var4.x;
                    if (wg2.E(xg2Var4.a, xg2Var4.b, this.m0)) {
                        this.H.h(false, true);
                    }
                }
                this.H.b(true);
                wl5 wl5Var3 = this.H.c;
                if (wl5Var3 != null) {
                    wl5Var3.setRenderer(null);
                }
                ul5 ul5Var2 = this.H.d;
                if (ul5Var2 != null) {
                    ul5Var2.setRenderer(null);
                }
                wl5 wl5Var4 = this.H.e;
                if (wl5Var4 != null) {
                    wl5Var4.setRenderer(null);
                }
                pm5 pm5Var5 = this.H;
                pm5Var5.animate().alpha(0.0f).setListener(new on5(this, pm5Var5, b2)).setDuration(350L).start();
            }
            x61Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 >= arrayList2.size()) {
                    pm5Var = null;
                    break;
                } else {
                    if (((pm5) arrayList2.get(i2)).x.equals(xg2Var)) {
                        pm5Var = (pm5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            v83 v83Var = this.g0;
            if (pm5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    v83Var.a(false, false);
                    this.H.b(false);
                    pm5Var.b(false);
                    if (!this.Q0) {
                        pm5 pm5Var6 = this.H;
                        if (pm5Var6.c != null || pm5Var6.d != null || pm5Var6.e != null) {
                            pm5Var2 = new pm5(this, this.m0, pl5Var);
                            pm5 pm5Var7 = this.H;
                            wl5 wl5Var5 = pm5Var7.c;
                            ul5 ul5Var3 = pm5Var7.d;
                            wl5 wl5Var6 = pm5Var7.e;
                            pm5Var2.c = wl5Var5;
                            pm5Var2.d = ul5Var3;
                            pm5Var2.e = wl5Var6;
                            pm5Var2.g(this.b, false);
                            pm5Var2.j(false);
                            wl5 wl5Var7 = this.H.c;
                            if (wl5Var7 != null) {
                                wl5Var7.setRenderer(pm5Var2);
                            }
                            ul5 ul5Var4 = this.H.d;
                            if (ul5Var4 != null) {
                                ul5Var4.setRenderer(pm5Var2);
                            }
                            wl5 wl5Var8 = this.H.e;
                            if (wl5Var8 != null) {
                                wl5Var8.setRenderer(pm5Var2);
                            }
                            pm5 pm5Var8 = new pm5(this, this.m0, pl5Var);
                            pm5Var8.x = pm5Var.x;
                            wl5 wl5Var9 = pm5Var.c;
                            ul5 ul5Var5 = pm5Var.d;
                            wl5 wl5Var10 = pm5Var.e;
                            pm5Var8.c = wl5Var9;
                            pm5Var8.d = ul5Var5;
                            pm5Var8.e = wl5Var10;
                            pm5Var8.g(this.b, false);
                            pm5Var8.j(false);
                            lm5Var = pm5Var8.a;
                            lm5Var.d.setAlpha(1.0f);
                            lm5Var.e.setAlpha(1.0f);
                            wl5Var = pm5Var.c;
                            if (wl5Var != null) {
                                wl5Var.setRenderer(pm5Var8);
                            }
                            ul5Var = pm5Var.d;
                            if (ul5Var != null) {
                                ul5Var.setRenderer(pm5Var8);
                            }
                            wl5Var2 = pm5Var.e;
                            if (wl5Var2 != null) {
                                wl5Var2.setRenderer(pm5Var8);
                            }
                            pm5Var8.I = true;
                            pm5Var8.setAlpha(0.0f);
                            this.I = this.H;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pm5Var8, (Property<pm5, Float>) property, 0.0f, 1.0f);
                            this.R0 = ofFloat;
                            ofFloat.addListener(new k8(this, pm5Var8, pm5Var, (byte) 7));
                            if (pm5Var2 != null) {
                                pm5Var2.setAlpha(0.0f);
                                pm5Var2.setScaleX(0.5f);
                                pm5Var2.setScaleY(0.5f);
                                pm5Var2.I = true;
                            }
                            jn4 jn4Var = new jn4((Object) this, (Object) pm5Var, (Object) pm5Var2, (byte) 22);
                            if (lm5Var.d.c.S) {
                                an.i3(jn4Var, 250L);
                                pm5Var8.p0.add(jn4Var);
                            } else {
                                jn4Var.run();
                            }
                            d();
                            this.H = pm5Var8;
                            pm5Var8.h(true, false);
                            j();
                        }
                    }
                    pm5Var2 = null;
                    pm5 pm5Var82 = new pm5(this, this.m0, pl5Var);
                    pm5Var82.x = pm5Var.x;
                    wl5 wl5Var92 = pm5Var.c;
                    ul5 ul5Var52 = pm5Var.d;
                    wl5 wl5Var102 = pm5Var.e;
                    pm5Var82.c = wl5Var92;
                    pm5Var82.d = ul5Var52;
                    pm5Var82.e = wl5Var102;
                    pm5Var82.g(this.b, false);
                    pm5Var82.j(false);
                    lm5Var = pm5Var82.a;
                    lm5Var.d.setAlpha(1.0f);
                    lm5Var.e.setAlpha(1.0f);
                    wl5Var = pm5Var.c;
                    if (wl5Var != null) {
                    }
                    ul5Var = pm5Var.d;
                    if (ul5Var != null) {
                    }
                    wl5Var2 = pm5Var.e;
                    if (wl5Var2 != null) {
                    }
                    pm5Var82.I = true;
                    pm5Var82.setAlpha(0.0f);
                    this.I = this.H;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(pm5Var82, (Property<pm5, Float>) property, 0.0f, 1.0f);
                    this.R0 = ofFloat2;
                    ofFloat2.addListener(new k8(this, pm5Var82, pm5Var, (byte) 7));
                    if (pm5Var2 != null) {
                    }
                    jn4 jn4Var2 = new jn4((Object) this, (Object) pm5Var, (Object) pm5Var2, (byte) 22);
                    if (lm5Var.d.c.S) {
                    }
                    d();
                    this.H = pm5Var82;
                    pm5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.H = pm5Var;
                    pm5Var.h(true, true);
                    invalidate();
                    v83Var.a(this.f, false);
                }
            } else if (this.b) {
                pm5 pm5Var9 = this.H;
                if (pm5Var9.c == null) {
                    if (!((pm5Var9.d != null) | (pm5Var9.e != null))) {
                        pm5Var9.b(true);
                        pm5 pm5Var10 = new pm5(this, this.m0, pl5Var);
                        pm5Var10.x = xg2Var;
                        pm5Var10.g(this.b, false);
                        pm5Var10.h(true, false);
                        pm5Var10.I = true;
                        pm5Var10.setAlpha(0.0f);
                        this.I = this.H;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.R0 = ofFloat3;
                        ofFloat3.addUpdateListener(new em(this, pm5Var10, (byte) 19));
                        this.R0.addListener(new on5(this, pm5Var10, objArr2 == true ? 1 : 0));
                        this.R0.start();
                        d();
                        this.H = pm5Var10;
                        pm5Var10.h(true, false);
                        this.H.j(false);
                        j();
                    }
                }
                pm5Var9.b(false);
                pm5 pm5Var11 = new pm5(this, this.m0, pl5Var);
                pm5 pm5Var12 = this.H;
                wl5 wl5Var11 = pm5Var12.c;
                ul5 ul5Var6 = pm5Var12.d;
                wl5 wl5Var12 = pm5Var12.e;
                pm5Var11.c = wl5Var11;
                pm5Var11.d = ul5Var6;
                pm5Var11.e = wl5Var12;
                pm5Var11.g(this.b, false);
                pm5Var11.j(false);
                wl5 wl5Var13 = this.H.c;
                if (wl5Var13 != null) {
                    wl5Var13.setRenderer(pm5Var11);
                }
                ul5 ul5Var7 = this.H.d;
                if (ul5Var7 != null) {
                    ul5Var7.setRenderer(pm5Var11);
                }
                wl5 wl5Var14 = this.H.e;
                if (wl5Var14 != null) {
                    wl5Var14.setRenderer(pm5Var11);
                }
                pm5Var11.setAlpha(0.0f);
                pm5Var11.setScaleX(0.5f);
                pm5Var11.setScaleY(0.5f);
                pm5Var11.I = true;
                xe5 xe5Var = new xe5(this, pm5Var11, (byte) 7);
                if (pm5Var11.a.d.c.S) {
                    xe5Var.run();
                } else {
                    an.i3(xe5Var, 250L);
                    pm5Var11.p0.add(xe5Var);
                }
                pm5 pm5Var102 = new pm5(this, this.m0, pl5Var);
                pm5Var102.x = xg2Var;
                pm5Var102.g(this.b, false);
                pm5Var102.h(true, false);
                pm5Var102.I = true;
                pm5Var102.setAlpha(0.0f);
                this.I = this.H;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.R0 = ofFloat32;
                ofFloat32.addUpdateListener(new em(this, pm5Var102, (byte) 19));
                this.R0.addListener(new on5(this, pm5Var102, objArr2 == true ? 1 : 0));
                this.R0.start();
                d();
                this.H = pm5Var102;
                pm5Var102.h(true, false);
                this.H.j(false);
                j();
            } else {
                this.b = true;
                d();
                pm5 pm5Var13 = new pm5(this, this.m0, pl5Var);
                this.H = pm5Var13;
                pm5Var13.x = xg2Var;
                pm5Var13.g(this.b, false);
                this.H.h(true, false);
                this.H.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.H, (Property<pm5, Float>) property, 0.0f, 1.0f);
                this.R0 = ofFloat4;
                ofFloat4.addListener(new pn5(this, objArr == true ? 1 : 0));
                this.R0.start();
                invalidate();
                v83Var.a(this.f, false);
            }
            x61Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                x61Var.setVisibility(0);
                this.p0.setVisibility(0);
                this.i0.setVisibility(0);
                this.j0.setVisibility(0);
            } else {
                setUiVisible(true);
                if (this.k0) {
                    this.k0 = false;
                    an.r(this.l0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new nn5(this, b));
            pm5 pm5Var14 = this.H;
            pm5Var14.r = true;
            int i3 = pl5Var.a;
            this.P0 = this.K0;
            this.y.d();
            this.r.addListener(new on5(this, pm5Var14, b));
            this.r.setInterpolator(d93.f);
            this.r.setDuration(350L);
            lm5 lm5Var2 = this.H.a;
            ValueAnimator valueAnimator4 = this.r;
            if (lm5Var2.I) {
                lm5Var2.K.add(valueAnimator4);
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
            if (vh7.F1(((pm5) arrayList.get(i)).x.a.peer) == vh7.F1(groupCallParticipant.peer)) {
                ((pm5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = pl5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = an.M(328.0f);
        } else if (pl5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = an.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.r0.setVisibility((!pl5.t5 || pl5.u5) ? 8 : 0);
        ya1 ya1Var = this.j0;
        ya1Var.getLayoutParams().height = an.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        ya1Var.getLayoutParams().width = an.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.M.getLayoutParams()).rightMargin = pl5.t5 ? an.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.O0[i3].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams.rightMargin = an.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = pl5.t5 ? an.M(180.0f) : 0;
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
        pl5 pl5Var = this.n0;
        if ((z2 || this.K0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.L0 = false;
            if (this.K0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.M0) <= an.M(120.0f)) {
                    b(false);
                } else {
                    pl5Var.R0(null);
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
        pm5 pm5Var = this.H;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        vz0 vz0Var = pm5Var.R;
        Rect rect = pm5Var.C0;
        vz0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.K0) {
                RectF rectF = an.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.H.getMeasuredWidth() + ((pl5.t5 && this.c0) ? -an.M(90.0f) : 0), this.H.getMeasuredHeight() + ((pl5.t5 || !this.c0) ? 0 : -an.M(90.0f)));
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
                    RectF rectF2 = an.P;
                    pga pgaVar = this.M;
                    rectF2.set(pgaVar.getX(), pgaVar.getY(), pgaVar.getX() + pgaVar.getWidth(), pgaVar.getY() + pgaVar.getHeight());
                    if (this.m0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.m0.f.size(); i++) {
                            if (this.Q == vh7.F1(((xg2) this.m0.f.get(i)).a.peer)) {
                                pl5Var.R0((xg2) this.m0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            pl5Var.R0(new xg2((TLRPC.GroupCallParticipant) this.m0.d.f(this.Q), false));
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
                        wse wseVar = this.H.a.d;
                        RectF rectF3 = an.P;
                        rectF3.set(wseVar.getX(), wseVar.getY(), wseVar.getX() + wseVar.getMeasuredWidth(), wseVar.getY() + wseVar.getMeasuredHeight());
                        rectF3.inset(((wseVar.getMeasuredHeight() * this.H.a.a0) - wseVar.getMeasuredHeight()) / 2.0f, ((wseVar.getMeasuredWidth() * this.H.a.a0) - wseVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = pl5.t5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.H.getMeasuredWidth() - an.M(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.H.getMeasuredHeight() - an.M(90.0f));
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

    public void setGroupCall(wg2 wg2Var) {
        this.m0 = wg2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            x61 x61Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x61Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? an.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -an.M(8.0f) : 0;
            if (this.Q0) {
                x61Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            yf0 yf0Var = new yf0(false);
            yf0Var.a(-1);
            x61Var.setImageDrawable(yf0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            pm5 pm5Var = this.H;
            if (pm5Var != null) {
                pm5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        bf0 bf0Var;
        boolean z2;
        int i;
        long j;
        TLRPC.Chat O0;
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
                lb5 lb5Var = new lb5(this, (byte) 16);
                this.T0 = lb5Var;
                an.i3(lb5Var, (System.currentTimeMillis() - this.S0) + 50);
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
            bf0Var = this.N;
            if (i3 >= m) {
                break;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.m0.P.f(this.m0.P.j(i3));
            if (groupCallParticipant.self || groupCallParticipant.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (vh7.F1(this.e.a.peer) == vh7.F1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long F1 = vh7.F1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.Q = vh7.F1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (F1 > 0) {
                                user = kq7.w1(i2).b2(Long.valueOf(F1));
                                O0 = null;
                            } else {
                                O0 = kq7.w1(i2).O0(Long.valueOf(F1));
                                user = null;
                            }
                            if (user != null || O0 != null) {
                                bf0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(zfe.k(user, true), new ice(an.o()), 0);
                                } else {
                                    spannableStringBuilder.append(O0.title, new ice(an.o()), 0);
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
                pga pgaVar = this.M;
                this.T = pgaVar.getLeft();
                this.V = pgaVar.getRight();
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
        String J0 = qo6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? an.M(40.0f) : i4 == 2 ? an.M(64.0f) : an.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = an.M(16.0f);
        this.P = z3;
        invalidate();
        while (i4 < 3) {
            bf0Var.b(i4, i2, null);
            i4++;
        }
        bf0Var.a(z2);
    }
}
