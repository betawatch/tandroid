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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class hf5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public fe5 E;
    public boolean E0;
    public fe5 F;
    public float F0;
    public final mc5 G;
    public float G0;
    public final va5 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final eu J;
    public float J0;
    public final gd0 K;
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
    public rc5 Q0;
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
    public final b63 d0;
    public me2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final y81 g0;
    public long h;
    public boolean h0;
    public final fw3 i0;
    public le2 j0;
    public final ed5 k0;
    public final b51 l0;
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
    public final bo y;
    public int y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public hf5(LaunchActivity launchActivity, mc5 mc5Var, va5 va5Var, ArrayList arrayList, le2 le2Var, ed5 ed5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new bo((int[]) null);
        this.P = 1.0f;
        final byte b = 1;
        this.W = true;
        final za5 za5Var = (za5) this;
        this.i0 = new fw3(za5Var, (byte) 15);
        this.z0 = 1.0f;
        byte b2 = 2;
        this.L0 = new UndoView[2];
        this.G = mc5Var;
        this.H = va5Var;
        this.I = arrayList;
        this.j0 = le2Var;
        this.k0 = ed5Var;
        b51 b51Var = new b51(launchActivity, b2);
        this.l0 = b51Var;
        de0 de0Var = new de0(false);
        de0Var.a(-1);
        b51Var.setImageDrawable(de0Var);
        b51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        b51Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        b51Var.setBackground(xtb.f0(lo2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, lo2.o(-16777216, es7.y1)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, tye.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, lo2.o(-16777216, es7.y1)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, tye.e(es7.p2, -1, 5));
        addView(b51Var, tye.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        b51Var.setOnClickListener(new View.OnClickListener() { // from class: df5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                za5 za5Var2 = za5Var;
                switch (b3) {
                    case 0:
                        za5Var2.R0.onBackPressed();
                        break;
                    default:
                        if (za5Var2.b) {
                            boolean z = !za5Var2.f;
                            za5Var2.f = z;
                            za5Var2.d0.a(z, true);
                            za5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        c7 c7Var = new c7(b2, launchActivity, za5Var);
        this.m0 = c7Var;
        int M = ol.M(20.0f);
        int o = lo2.o(-1, 100);
        eg0 i0 = xtb.i0(M, M, M, M, 0, o, o);
        y81 y81Var = new y81((Object) za5Var, (Context) launchActivity, (Object) i0, (byte) 9);
        this.g0 = y81Var;
        y81Var.setOnClickListener(new View.OnClickListener() { // from class: df5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                za5 za5Var2 = za5Var;
                switch (b3) {
                    case 0:
                        za5Var2.R0.onBackPressed();
                        break;
                    default:
                        if (za5Var2.b) {
                            boolean z = !za5Var2.f;
                            za5Var2.f = z;
                            za5Var2.d0.a(z, true);
                            za5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        i0.setCallback(y81Var);
        addView(y81Var);
        b63 b63Var = new b63(launchActivity, R.drawable.msg_pin_filled, -1);
        this.d0 = b63Var;
        float f = -ol.M(1.0f);
        float M2 = ol.M(2.0f);
        float M3 = ol.M(1.0f);
        b63Var.i = f;
        b63Var.j = M2;
        b63Var.k = M3;
        b63Var.invalidateSelf();
        c7Var.setImageDrawable(b63Var);
        c7Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        addView(c7Var, tye.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ol.o());
        textView.setText(pf6.M0(2131752572, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(pf6.M0(2131752571, null));
        addView(textView, tye.e(-2, -2, 51));
        addView(textView2, tye.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(pf6.M0(2131754803, null));
        int M4 = ol.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(xtb.f0(lo2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new ig3(za5Var, ed5Var, (byte) 25));
        addView(imageView, tye.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        eu euVar = new eu(za5Var, launchActivity, xtb.b0(ol.M(18.0f), lo2.o(xtb.w0(null, xtb.kh, false), es7.h3)), (byte) 18);
        this.J = euVar;
        gd0 gd0Var = new gd0(launchActivity, true);
        this.K = gd0Var;
        gd0Var.setStyle(10);
        euVar.setClipChildren(false);
        euVar.setClipToPadding(false);
        euVar.addView(gd0Var, tye.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        euVar.addView(textView3, tye.e(-2, -2, 16));
        addView(euVar, tye.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new mt1(za5Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(ol.M(10.0f));
            addView(this.L0[i], tye.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(ed5.r5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            ed5 ed5Var = ((za5) this).R0;
            if (ed5Var.P3 != null) {
                ed5Var.k5.a(!r1.W, true);
            }
            fw3 fw3Var = this.i0;
            if (!z || !this.b) {
                this.h0 = false;
                ol.r(fw3Var);
            } else if (!this.h0) {
                this.h0 = true;
                ol.e3(fw3Var, 3000L);
            }
            fe5 fe5Var = this.E;
            if (fe5Var != null) {
                fe5Var.requestLayout();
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
            ofFloat.addUpdateListener(new ef5(this, b));
            this.K0.addListener(new gf5(this, b2));
            ValueAnimator valueAnimator = this.K0;
            j63 j63Var = j63.f;
            valueAnimator.setInterpolator(j63Var);
            this.K0.setDuration(z ? 350L : 200L);
            this.K0.setInterpolator(j63Var);
            fe5 fe5Var = this.E;
            if (fe5Var != null) {
                be5 be5Var = fe5Var.a;
                ValueAnimator valueAnimator2 = this.K0;
                if (be5Var.F) {
                    be5Var.H.add(valueAnimator2);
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
        fe5 fe5Var = this.E;
        if (fe5Var != null) {
            if (fe5Var.o0 || fe5Var.p0 != 0.0f) {
                fe5Var.o0 = false;
                fe5Var.p0 = 0.0f;
                fe5Var.a.invalidate();
                fe5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fe5 fe5Var;
        fe5 fe5Var2;
        fe5 fe5Var3;
        UndoView[] undoViewArr;
        if (ed5.r5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            mc5 mc5Var = this.G;
            float y = mc5Var.getY() - getTop();
            float measuredHeight = (mc5Var.getMeasuredHeight() + y) - mc5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = ed5.r5;
            if (!z && (fe5Var = this.E) != null && !fe5Var.P && fe5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            fe5 fe5Var4 = this.F;
            if (fe5Var4 != null && fe5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            fe5 fe5Var5 = this.E;
            if (fe5Var5 != null && fe5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = ol.P;
                    rectF.set(this.E.getX(), this.E.getY(), this.E.getX() + this.E.getMeasuredWidth(), this.E.getY() + this.E.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.E.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.H0 || this.K0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((ed5.q5 || ed5.r5) ? 0 : ol.M(90.0f)));
                }
                canvas.translate(this.E.getX(), this.E.getY());
                fe5 fe5Var6 = this.E;
                float f3 = this.J0;
                if (fe5Var6.o0 != z2 || fe5Var6.p0 != f3) {
                    fe5Var6.o0 = z2;
                    fe5Var6.p0 = f3;
                    fe5Var6.a.invalidate();
                    fe5Var6.invalidate();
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
                float f4 = ed5.q5 ? 0.0f : (1.0f - this.a0) * (-ol.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (ed5.q5 ? 0 : ol.M(90.0f))) + f4) - ol.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i].getX() - ol.M(8.0f), undoViewArr2[i].getY() - ol.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - ol.M(8.0f), ((undoViewArr2[i].getY() - (ed5.q5 ? 0 : ol.M(90.0f))) + f4) - ol.M(26.0f));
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
        if (valueAnimator == null || (fe5Var2 = this.F) == null || (fe5Var3 = this.E) == null) {
            fe5 fe5Var7 = this.E;
            float f6 = 255.0f * f5;
            if (fe5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - fe5Var7.a0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = fe5Var2.W;
            boolean z4 = fe5Var3.W;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - fe5Var3.getAlpha() : fe5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.l0.setAlpha(f5);
        le2 le2Var = this.j0;
        c7 c7Var = this.m0;
        ImageView imageView = this.w;
        if (le2Var == null || !le2Var.b.rtmp_stream) {
            c7Var.setAlpha(f5);
            c7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (ed5.q5) {
                imageView.setTranslationX((1.0f - this.a0) * (-ol.M(72.0f)));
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
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - ol.M(1.0f);
        b63 b63Var = this.d0;
        float f7 = b63Var.g;
        float A = (jg4.A(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - ol.M(21.0f)) - (ed5.r5 ? ol.M(328.0f) : ed5.q5 ? ol.M(180.0f) : 0);
        textView.setTranslationX(A);
        textView2.setTranslationX(A);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        y81 y81Var = this.g0;
        y81Var.setTranslationX(A - ol.M(36.0f));
        y81Var.setTranslationY((a.getCurrentActionBarHeight() - y81Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(A - ol.M(44.0f));
        textView.setAlpha((1.0f - b63Var.g) * f5);
        textView2.setAlpha(b63Var.g * f5);
        y81Var.setAlpha(f5);
        float f8 = this.P;
        eu euVar = this.J;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.P = f9;
            if (f9 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            euVar.invalidate();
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
        if (ed5.q5) {
            euVar.setTranslationY(ol.M(16.0f));
        } else {
            euVar.setTranslationY((ol.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + ol.M(8.0f));
        }
        euVar.setAlpha(this.O * this.c);
        euVar.setScaleX((this.O * 0.5f) + 0.5f);
        euVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (ed5.r5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        va5 va5Var = this.H;
        if (va5Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < va5Var.getChildCount(); i3++) {
                jd5 jd5Var = (jd5) va5Var.getChildAt(i3);
                if (jd5Var.getVisibility() == 0 && jd5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(va5Var.getX() + jd5Var.getX(), va5Var.getY() + jd5Var.getY());
                    canvas.scale(jd5Var.getScaleX(), jd5Var.getScaleY(), jd5Var.getMeasuredWidth() / 2.0f, jd5Var.getMeasuredHeight() / 2.0f);
                    jd5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        mc5 mc5Var = this.G;
        if (!z) {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof fe5) {
                    fe5 fe5Var = (fe5) view;
                    if (fe5Var != this.E && fe5Var != this.F && !this.V && !fe5Var.y0) {
                        if (fe5Var.c == null) {
                            if (!ed5.r5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = mc5Var.getY() - getTop();
                        float measuredHeight = (mc5Var.getMeasuredHeight() + y) - mc5Var.getTranslationY();
                        float f = this.c;
                        if (fe5Var.d == null) {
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
        } else if ((view instanceof fe5) && ((fe5) view).y0) {
            float y2 = mc5Var.getY() - getTop();
            float measuredHeight2 = (mc5Var.getMeasuredHeight() + y2) - mc5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(fe5 fe5Var) {
        this.I.remove(fe5Var);
        long B1 = t87.B1(fe5Var.x.a.peer);
        this.x.put(B1, r2.get(B1, 0) - 1);
    }

    public final void f() {
        hf5 hf5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            hf5Var = this;
            ofFloat.addUpdateListener(new tv4(hf5Var, this.z0, this.s0, this.t0, (byte) 1));
            hf5Var.C0.addListener(new gf5(hf5Var, (byte) 2));
            hf5Var.C0.setDuration(350L);
            hf5Var.C0.setInterpolator(j63.f);
            hf5Var.C0.start();
            hf5Var.h = System.currentTimeMillis();
        } else {
            hf5Var = this;
        }
        hf5Var.B0 = false;
        hf5Var.u0 = false;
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
    public final void h(me2 me2Var) {
        long B1;
        fe5 fe5Var;
        fe5 fe5Var2;
        be5 be5Var;
        ld5 ld5Var;
        jd5 jd5Var;
        ld5 ld5Var2;
        me2 me2Var2;
        me2 me2Var3 = this.e;
        if (me2Var == null) {
            if (me2Var3 == null) {
                return;
            } else {
                B1 = 0;
            }
        } else if (me2Var.equals(me2Var3)) {
            return;
        } else {
            B1 = t87.B1(me2Var.a.peer);
        }
        fe5 fe5Var3 = this.E;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (fe5Var3 != null) {
            ArrayList arrayList = fe5Var3.m0;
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
        if (sharedInstance != null && (me2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(me2Var2.a, false, me2Var2.b);
        }
        this.e = me2Var;
        byte b = 1;
        if (sharedInstance != null && me2Var != null) {
            sharedInstance.requestFullScreen(me2Var.a, true, me2Var.b);
        }
        this.d = B1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        b51 b51Var = this.l0;
        ed5 ed5Var = this.k0;
        if (me2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                fe5 fe5Var4 = this.E;
                if (fe5Var4.c != null || fe5Var4.d != null || fe5Var4.e != null) {
                    me2 me2Var4 = fe5Var4.x;
                    if (le2.E(me2Var4.a, me2Var4.b, this.j0)) {
                        this.E.h(false, true);
                    }
                }
                this.E.b(true);
                ld5 ld5Var3 = this.E.c;
                if (ld5Var3 != null) {
                    ld5Var3.setRenderer(null);
                }
                jd5 jd5Var2 = this.E.d;
                if (jd5Var2 != null) {
                    jd5Var2.setRenderer(null);
                }
                ld5 ld5Var4 = this.E.e;
                if (ld5Var4 != null) {
                    ld5Var4.setRenderer(null);
                }
                fe5 fe5Var5 = this.E;
                fe5Var5.animate().alpha(0.0f).setListener(new ff5(this, fe5Var5, b2)).setDuration(350L).start();
            }
            b51Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.I;
                if (i2 >= arrayList2.size()) {
                    fe5Var = null;
                    break;
                } else {
                    if (((fe5) arrayList2.get(i2)).x.equals(me2Var)) {
                        fe5Var = (fe5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            b63 b63Var = this.d0;
            if (fe5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    b63Var.a(false, false);
                    this.E.b(false);
                    fe5Var.b(false);
                    if (!this.N0) {
                        fe5 fe5Var6 = this.E;
                        if (fe5Var6.c != null || fe5Var6.d != null || fe5Var6.e != null) {
                            fe5Var2 = new fe5(this, this.j0, ed5Var);
                            fe5 fe5Var7 = this.E;
                            ld5 ld5Var5 = fe5Var7.c;
                            jd5 jd5Var3 = fe5Var7.d;
                            ld5 ld5Var6 = fe5Var7.e;
                            fe5Var2.c = ld5Var5;
                            fe5Var2.d = jd5Var3;
                            fe5Var2.e = ld5Var6;
                            fe5Var2.g(this.b, false);
                            fe5Var2.j(false);
                            ld5 ld5Var7 = this.E.c;
                            if (ld5Var7 != null) {
                                ld5Var7.setRenderer(fe5Var2);
                            }
                            jd5 jd5Var4 = this.E.d;
                            if (jd5Var4 != null) {
                                jd5Var4.setRenderer(fe5Var2);
                            }
                            ld5 ld5Var8 = this.E.e;
                            if (ld5Var8 != null) {
                                ld5Var8.setRenderer(fe5Var2);
                            }
                            fe5 fe5Var8 = new fe5(this, this.j0, ed5Var);
                            fe5Var8.x = fe5Var.x;
                            ld5 ld5Var9 = fe5Var.c;
                            jd5 jd5Var5 = fe5Var.d;
                            ld5 ld5Var10 = fe5Var.e;
                            fe5Var8.c = ld5Var9;
                            fe5Var8.d = jd5Var5;
                            fe5Var8.e = ld5Var10;
                            fe5Var8.g(this.b, false);
                            fe5Var8.j(false);
                            be5Var = fe5Var8.a;
                            be5Var.d.setAlpha(1.0f);
                            be5Var.e.setAlpha(1.0f);
                            ld5Var = fe5Var.c;
                            if (ld5Var != null) {
                                ld5Var.setRenderer(fe5Var8);
                            }
                            jd5Var = fe5Var.d;
                            if (jd5Var != null) {
                                jd5Var.setRenderer(fe5Var8);
                            }
                            ld5Var2 = fe5Var.e;
                            if (ld5Var2 != null) {
                                ld5Var2.setRenderer(fe5Var8);
                            }
                            fe5Var8.F = true;
                            fe5Var8.setAlpha(0.0f);
                            this.F = this.E;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fe5Var8, (Property<fe5, Float>) property, 0.0f, 1.0f);
                            this.O0 = ofFloat;
                            ofFloat.addListener(new i8(this, fe5Var8, fe5Var, (byte) 7));
                            if (fe5Var2 != null) {
                                fe5Var2.setAlpha(0.0f);
                                fe5Var2.setScaleX(0.5f);
                                fe5Var2.setScaleY(0.5f);
                                fe5Var2.F = true;
                            }
                            ph4 ph4Var = new ph4((Object) this, (Object) fe5Var, (Object) fe5Var2, (byte) 22);
                            if (be5Var.d.c.P) {
                                ol.e3(ph4Var, 250L);
                                fe5Var8.m0.add(ph4Var);
                            } else {
                                ph4Var.run();
                            }
                            d();
                            this.E = fe5Var8;
                            fe5Var8.h(true, false);
                            j();
                        }
                    }
                    fe5Var2 = null;
                    fe5 fe5Var82 = new fe5(this, this.j0, ed5Var);
                    fe5Var82.x = fe5Var.x;
                    ld5 ld5Var92 = fe5Var.c;
                    jd5 jd5Var52 = fe5Var.d;
                    ld5 ld5Var102 = fe5Var.e;
                    fe5Var82.c = ld5Var92;
                    fe5Var82.d = jd5Var52;
                    fe5Var82.e = ld5Var102;
                    fe5Var82.g(this.b, false);
                    fe5Var82.j(false);
                    be5Var = fe5Var82.a;
                    be5Var.d.setAlpha(1.0f);
                    be5Var.e.setAlpha(1.0f);
                    ld5Var = fe5Var.c;
                    if (ld5Var != null) {
                    }
                    jd5Var = fe5Var.d;
                    if (jd5Var != null) {
                    }
                    ld5Var2 = fe5Var.e;
                    if (ld5Var2 != null) {
                    }
                    fe5Var82.F = true;
                    fe5Var82.setAlpha(0.0f);
                    this.F = this.E;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fe5Var82, (Property<fe5, Float>) property, 0.0f, 1.0f);
                    this.O0 = ofFloat2;
                    ofFloat2.addListener(new i8(this, fe5Var82, fe5Var, (byte) 7));
                    if (fe5Var2 != null) {
                    }
                    ph4 ph4Var2 = new ph4((Object) this, (Object) fe5Var, (Object) fe5Var2, (byte) 22);
                    if (be5Var.d.c.P) {
                    }
                    d();
                    this.E = fe5Var82;
                    fe5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.E = fe5Var;
                    fe5Var.h(true, true);
                    invalidate();
                    b63Var.a(this.f, false);
                }
            } else if (this.b) {
                fe5 fe5Var9 = this.E;
                if (fe5Var9.c == null) {
                    if (!((fe5Var9.d != null) | (fe5Var9.e != null))) {
                        fe5Var9.b(true);
                        fe5 fe5Var10 = new fe5(this, this.j0, ed5Var);
                        fe5Var10.x = me2Var;
                        fe5Var10.g(this.b, false);
                        fe5Var10.h(true, false);
                        fe5Var10.F = true;
                        fe5Var10.setAlpha(0.0f);
                        this.F = this.E;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.O0 = ofFloat3;
                        ofFloat3.addUpdateListener(new sk(this, fe5Var10, (byte) 17));
                        this.O0.addListener(new ff5(this, fe5Var10, objArr2 == true ? 1 : 0));
                        this.O0.start();
                        d();
                        this.E = fe5Var10;
                        fe5Var10.h(true, false);
                        this.E.j(false);
                        j();
                    }
                }
                fe5Var9.b(false);
                fe5 fe5Var11 = new fe5(this, this.j0, ed5Var);
                fe5 fe5Var12 = this.E;
                ld5 ld5Var11 = fe5Var12.c;
                jd5 jd5Var6 = fe5Var12.d;
                ld5 ld5Var12 = fe5Var12.e;
                fe5Var11.c = ld5Var11;
                fe5Var11.d = jd5Var6;
                fe5Var11.e = ld5Var12;
                fe5Var11.g(this.b, false);
                fe5Var11.j(false);
                ld5 ld5Var13 = this.E.c;
                if (ld5Var13 != null) {
                    ld5Var13.setRenderer(fe5Var11);
                }
                jd5 jd5Var7 = this.E.d;
                if (jd5Var7 != null) {
                    jd5Var7.setRenderer(fe5Var11);
                }
                ld5 ld5Var14 = this.E.e;
                if (ld5Var14 != null) {
                    ld5Var14.setRenderer(fe5Var11);
                }
                fe5Var11.setAlpha(0.0f);
                fe5Var11.setScaleX(0.5f);
                fe5Var11.setScaleY(0.5f);
                fe5Var11.F = true;
                ji4 ji4Var = new ji4(this, fe5Var11, (byte) 24);
                if (fe5Var11.a.d.c.P) {
                    ji4Var.run();
                } else {
                    ol.e3(ji4Var, 250L);
                    fe5Var11.m0.add(ji4Var);
                }
                fe5 fe5Var102 = new fe5(this, this.j0, ed5Var);
                fe5Var102.x = me2Var;
                fe5Var102.g(this.b, false);
                fe5Var102.h(true, false);
                fe5Var102.F = true;
                fe5Var102.setAlpha(0.0f);
                this.F = this.E;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.O0 = ofFloat32;
                ofFloat32.addUpdateListener(new sk(this, fe5Var102, (byte) 17));
                this.O0.addListener(new ff5(this, fe5Var102, objArr2 == true ? 1 : 0));
                this.O0.start();
                d();
                this.E = fe5Var102;
                fe5Var102.h(true, false);
                this.E.j(false);
                j();
            } else {
                this.b = true;
                d();
                fe5 fe5Var13 = new fe5(this, this.j0, ed5Var);
                this.E = fe5Var13;
                fe5Var13.x = me2Var;
                fe5Var13.g(this.b, false);
                this.E.h(true, false);
                this.E.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.E, (Property<fe5, Float>) property, 0.0f, 1.0f);
                this.O0 = ofFloat4;
                ofFloat4.addListener(new gf5(this, objArr == true ? 1 : 0));
                this.O0.start();
                invalidate();
                b63Var.a(this.f, false);
            }
            b51Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                b51Var.setVisibility(0);
                this.m0.setVisibility(0);
                this.f0.setVisibility(0);
                this.g0.setVisibility(0);
            } else {
                setUiVisible(true);
                if (this.h0) {
                    this.h0 = false;
                    ol.r(this.i0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new ef5(this, b));
            fe5 fe5Var14 = this.E;
            fe5Var14.r = true;
            int i3 = ed5Var.a;
            this.M0 = this.H0;
            this.y.d();
            this.r.addListener(new ff5(this, fe5Var14, b));
            this.r.setInterpolator(j63.f);
            this.r.setDuration(350L);
            be5 be5Var2 = this.E.a;
            ValueAnimator valueAnimator4 = this.r;
            if (be5Var2.F) {
                be5Var2.H.add(valueAnimator4);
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
            if (t87.B1(((fe5) arrayList.get(i)).x.a.peer) == t87.B1(groupCallParticipant.peer)) {
                ((fe5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = ed5.r5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = ol.M(328.0f);
        } else if (ed5.q5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = ol.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.o0.setVisibility((!ed5.q5 || ed5.r5) ? 8 : 0);
        y81 y81Var = this.g0;
        y81Var.getLayoutParams().height = ol.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        y81Var.getLayoutParams().width = ol.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.J.getLayoutParams()).rightMargin = ed5.q5 ? ol.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.L0[i3].getLayoutParams();
            if (this.N0) {
                marginLayoutParams.rightMargin = ol.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = ed5.q5 ? ol.M(180.0f) : 0;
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
        ed5 ed5Var = this.k0;
        if ((z2 || this.H0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.I0 = false;
            if (this.H0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.J0) <= ol.M(120.0f)) {
                    b(false);
                } else {
                    ed5Var.Q0(null);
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
        fe5 fe5Var = this.E;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        cy0 cy0Var = fe5Var.O;
        Rect rect = fe5Var.z0;
        cy0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.H0) {
                RectF rectF = ol.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.E.getMeasuredWidth() + ((ed5.q5 && this.W) ? -ol.M(90.0f) : 0), this.E.getMeasuredHeight() + ((ed5.q5 || !this.W) ? 0 : -ol.M(90.0f)));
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
                    RectF rectF2 = ol.P;
                    eu euVar = this.J;
                    rectF2.set(euVar.getX(), euVar.getY(), euVar.getX() + euVar.getWidth(), euVar.getY() + euVar.getHeight());
                    if (this.j0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.j0.f.size(); i++) {
                            if (this.N == t87.B1(((me2) this.j0.f.get(i)).a.peer)) {
                                ed5Var.Q0((me2) this.j0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            ed5Var.Q0(new me2((TLRPC.GroupCallParticipant) this.j0.d.f(this.N), false));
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
                        jsc jscVar = this.E.a.d;
                        RectF rectF3 = ol.P;
                        rectF3.set(jscVar.getX(), jscVar.getY(), jscVar.getX() + jscVar.getMeasuredWidth(), jscVar.getY() + jscVar.getMeasuredHeight());
                        rectF3.inset(((jscVar.getMeasuredHeight() * this.E.a.U) - jscVar.getMeasuredHeight()) / 2.0f, ((jscVar.getMeasuredWidth() * this.E.a.U) - jscVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = ed5.q5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.E.getMeasuredWidth() - ol.M(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.E.getMeasuredHeight() - ol.M(90.0f));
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

    public void setGroupCall(le2 le2Var) {
        this.j0 = le2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.N0 != z) {
            this.N0 = z;
            b51 b51Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) b51Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? ol.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -ol.M(8.0f) : 0;
            if (this.N0) {
                b51Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            de0 de0Var = new de0(false);
            de0Var.a(-1);
            b51Var.setImageDrawable(de0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            fe5 fe5Var = this.E;
            if (fe5Var != null) {
                fe5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        gd0 gd0Var;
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
                rc5 rc5Var = new rc5(this, (byte) 6);
                this.Q0 = rc5Var;
                ol.e3(rc5Var, (System.currentTimeMillis() - this.P0) + 50);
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
            gd0Var = this.K;
            if (i3 >= m) {
                break;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i3));
            if (groupCallParticipant.self || groupCallParticipant.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (t87.B1(this.e.a.peer) == t87.B1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long B1 = t87.B1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.N = t87.B1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (B1 > 0) {
                                user = zg7.s1(i2).X1(Long.valueOf(B1));
                                M0 = null;
                            } else {
                                M0 = zg7.s1(i2).M0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                gd0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(mhc.k(user, true), new zdc(ol.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new zdc(ol.o()), 0);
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
                eu euVar = this.J;
                this.Q = euVar.getLeft();
                this.S = euVar.getRight();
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
        String J0 = pf6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? ol.M(40.0f) : i4 == 2 ? ol.M(64.0f) : ol.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = ol.M(16.0f);
        this.M = z3;
        invalidate();
        while (i4 < 3) {
            gd0Var.b(i4, i2, null);
            i4++;
        }
        gd0Var.a(z2);
    }
}
