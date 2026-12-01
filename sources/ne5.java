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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class ne5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public ld5 E;
    public boolean E0;
    public ld5 F;
    public float F0;
    public final sb5 G;
    public float G0;
    public final ba5 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final rt J;
    public float J0;
    public final tc0 K;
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
    public kc5 Q0;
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
    public final i53 d0;
    public zd2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final m81 g0;
    public long h;
    public boolean h0;
    public final mv3 i0;
    public yd2 j0;
    public final jc5 k0;
    public final p41 l0;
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
    public ne5(LaunchActivity launchActivity, sb5 sb5Var, ba5 ba5Var, ArrayList arrayList, yd2 yd2Var, jc5 jc5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new on((int[]) null);
        this.P = 1.0f;
        final byte b = 1;
        this.W = true;
        final fa5 fa5Var = (fa5) this;
        this.i0 = new mv3(fa5Var, (byte) 15);
        this.z0 = 1.0f;
        byte b2 = 2;
        this.L0 = new UndoView[2];
        this.G = sb5Var;
        this.H = ba5Var;
        this.I = arrayList;
        this.j0 = yd2Var;
        this.k0 = jc5Var;
        p41 p41Var = new p41(launchActivity, b2);
        this.l0 = p41Var;
        qd0 qd0Var = new qd0(false);
        qd0Var.a(-1);
        p41Var.setImageDrawable(qd0Var);
        p41Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        p41Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        p41Var.setBackground(ctb.f0(yn2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, yn2.o(-16777216, nr7.y1)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, uxe.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, yn2.o(-16777216, nr7.y1)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, uxe.e(nr7.p2, -1, 5));
        addView(p41Var, uxe.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        p41Var.setOnClickListener(new View.OnClickListener() { // from class: je5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                fa5 fa5Var2 = fa5Var;
                switch (b3) {
                    case 0:
                        fa5Var2.R0.onBackPressed();
                        break;
                    default:
                        if (fa5Var2.b) {
                            boolean z = !fa5Var2.f;
                            fa5Var2.f = z;
                            fa5Var2.d0.a(z, true);
                            fa5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        c7 c7Var = new c7(b2, launchActivity, fa5Var);
        this.m0 = c7Var;
        int M = gl.M(20.0f);
        int o = yn2.o(-1, 100);
        rf0 i0 = ctb.i0(M, M, M, M, 0, o, o);
        m81 m81Var = new m81((Object) fa5Var, (Context) launchActivity, (Object) i0, (byte) 9);
        this.g0 = m81Var;
        m81Var.setOnClickListener(new View.OnClickListener() { // from class: je5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                fa5 fa5Var2 = fa5Var;
                switch (b3) {
                    case 0:
                        fa5Var2.R0.onBackPressed();
                        break;
                    default:
                        if (fa5Var2.b) {
                            boolean z = !fa5Var2.f;
                            fa5Var2.f = z;
                            fa5Var2.d0.a(z, true);
                            fa5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        i0.setCallback(m81Var);
        addView(m81Var);
        i53 i53Var = new i53(launchActivity, R.drawable.msg_pin_filled, -1);
        this.d0 = i53Var;
        float f = -gl.M(1.0f);
        float M2 = gl.M(2.0f);
        float M3 = gl.M(1.0f);
        i53Var.i = f;
        i53Var.j = M2;
        i53Var.k = M3;
        i53Var.invalidateSelf();
        c7Var.setImageDrawable(i53Var);
        c7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        addView(c7Var, uxe.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        textView.setText(ve6.M0(2131752572, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(ve6.M0(2131752571, null));
        addView(textView, uxe.e(-2, -2, 51));
        addView(textView2, uxe.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(ve6.M0(2131754803, null));
        int M4 = gl.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(ctb.f0(yn2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new pf3(fa5Var, jc5Var, (byte) 25));
        addView(imageView, uxe.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        rt rtVar = new rt(fa5Var, launchActivity, ctb.b0(gl.M(18.0f), yn2.o(ctb.w0(null, ctb.kh, false), nr7.h3)), (byte) 18);
        this.J = rtVar;
        tc0 tc0Var = new tc0(launchActivity, true);
        this.K = tc0Var;
        tc0Var.setStyle(10);
        rtVar.setClipChildren(false);
        rtVar.setClipToPadding(false);
        rtVar.addView(tc0Var, uxe.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        rtVar.addView(textView3, uxe.e(-2, -2, 16));
        addView(rtVar, uxe.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new zs1(fa5Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(gl.M(10.0f));
            addView(this.L0[i], uxe.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(jc5.r5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            jc5 jc5Var = ((fa5) this).R0;
            if (jc5Var.P3 != null) {
                jc5Var.k5.a(!r1.W, true);
            }
            mv3 mv3Var = this.i0;
            if (!z || !this.b) {
                this.h0 = false;
                gl.r(mv3Var);
            } else if (!this.h0) {
                this.h0 = true;
                gl.e3(mv3Var, 3000L);
            }
            ld5 ld5Var = this.E;
            if (ld5Var != null) {
                ld5Var.requestLayout();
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
            ofFloat.addUpdateListener(new ke5(this, b));
            this.K0.addListener(new me5(this, b2));
            ValueAnimator valueAnimator = this.K0;
            q53 q53Var = q53.f;
            valueAnimator.setInterpolator(q53Var);
            this.K0.setDuration(z ? 350L : 200L);
            this.K0.setInterpolator(q53Var);
            ld5 ld5Var = this.E;
            if (ld5Var != null) {
                hd5 hd5Var = ld5Var.a;
                ValueAnimator valueAnimator2 = this.K0;
                if (hd5Var.F) {
                    hd5Var.H.add(valueAnimator2);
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
        ld5 ld5Var = this.E;
        if (ld5Var != null) {
            if (ld5Var.o0 || ld5Var.p0 != 0.0f) {
                ld5Var.o0 = false;
                ld5Var.p0 = 0.0f;
                ld5Var.a.invalidate();
                ld5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ld5 ld5Var;
        ld5 ld5Var2;
        ld5 ld5Var3;
        UndoView[] undoViewArr;
        if (jc5.r5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            sb5 sb5Var = this.G;
            float y = sb5Var.getY() - getTop();
            float measuredHeight = (sb5Var.getMeasuredHeight() + y) - sb5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = jc5.r5;
            if (!z && (ld5Var = this.E) != null && !ld5Var.P && ld5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            ld5 ld5Var4 = this.F;
            if (ld5Var4 != null && ld5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            ld5 ld5Var5 = this.E;
            if (ld5Var5 != null && ld5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = gl.P;
                    rectF.set(this.E.getX(), this.E.getY(), this.E.getX() + this.E.getMeasuredWidth(), this.E.getY() + this.E.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.E.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.H0 || this.K0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((jc5.q5 || jc5.r5) ? 0 : gl.M(90.0f)));
                }
                canvas.translate(this.E.getX(), this.E.getY());
                ld5 ld5Var6 = this.E;
                float f3 = this.J0;
                if (ld5Var6.o0 != z2 || ld5Var6.p0 != f3) {
                    ld5Var6.o0 = z2;
                    ld5Var6.p0 = f3;
                    ld5Var6.a.invalidate();
                    ld5Var6.invalidate();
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
                float f4 = jc5.q5 ? 0.0f : (1.0f - this.a0) * (-gl.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (jc5.q5 ? 0 : gl.M(90.0f))) + f4) - gl.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i].getX() - gl.M(8.0f), undoViewArr2[i].getY() - gl.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - gl.M(8.0f), ((undoViewArr2[i].getY() - (jc5.q5 ? 0 : gl.M(90.0f))) + f4) - gl.M(26.0f));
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
        if (valueAnimator == null || (ld5Var2 = this.F) == null || (ld5Var3 = this.E) == null) {
            ld5 ld5Var7 = this.E;
            float f6 = 255.0f * f5;
            if (ld5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - ld5Var7.a0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = ld5Var2.W;
            boolean z4 = ld5Var3.W;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - ld5Var3.getAlpha() : ld5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.l0.setAlpha(f5);
        yd2 yd2Var = this.j0;
        c7 c7Var = this.m0;
        ImageView imageView = this.w;
        if (yd2Var == null || !yd2Var.b.rtmp_stream) {
            c7Var.setAlpha(f5);
            c7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (jc5.q5) {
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
        i53 i53Var = this.d0;
        float f7 = i53Var.g;
        float A = (of4.A(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - gl.M(21.0f)) - (jc5.r5 ? gl.M(328.0f) : jc5.q5 ? gl.M(180.0f) : 0);
        textView.setTranslationX(A);
        textView2.setTranslationX(A);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        m81 m81Var = this.g0;
        m81Var.setTranslationX(A - gl.M(36.0f));
        m81Var.setTranslationY((a.getCurrentActionBarHeight() - m81Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(A - gl.M(44.0f));
        textView.setAlpha((1.0f - i53Var.g) * f5);
        textView2.setAlpha(i53Var.g * f5);
        m81Var.setAlpha(f5);
        float f8 = this.P;
        rt rtVar = this.J;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.P = f9;
            if (f9 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            rtVar.invalidate();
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
        if (jc5.q5) {
            rtVar.setTranslationY(gl.M(16.0f));
        } else {
            rtVar.setTranslationY((gl.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + gl.M(8.0f));
        }
        rtVar.setAlpha(this.O * this.c);
        rtVar.setScaleX((this.O * 0.5f) + 0.5f);
        rtVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (jc5.r5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        ba5 ba5Var = this.H;
        if (ba5Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < ba5Var.getChildCount(); i3++) {
                pc5 pc5Var = (pc5) ba5Var.getChildAt(i3);
                if (pc5Var.getVisibility() == 0 && pc5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(ba5Var.getX() + pc5Var.getX(), ba5Var.getY() + pc5Var.getY());
                    canvas.scale(pc5Var.getScaleX(), pc5Var.getScaleY(), pc5Var.getMeasuredWidth() / 2.0f, pc5Var.getMeasuredHeight() / 2.0f);
                    pc5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        sb5 sb5Var = this.G;
        if (!z) {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof ld5) {
                    ld5 ld5Var = (ld5) view;
                    if (ld5Var != this.E && ld5Var != this.F && !this.V && !ld5Var.y0) {
                        if (ld5Var.c == null) {
                            if (!jc5.r5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = sb5Var.getY() - getTop();
                        float measuredHeight = (sb5Var.getMeasuredHeight() + y) - sb5Var.getTranslationY();
                        float f = this.c;
                        if (ld5Var.d == null) {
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
        } else if ((view instanceof ld5) && ((ld5) view).y0) {
            float y2 = sb5Var.getY() - getTop();
            float measuredHeight2 = (sb5Var.getMeasuredHeight() + y2) - sb5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(ld5 ld5Var) {
        this.I.remove(ld5Var);
        long B1 = a87.B1(ld5Var.x.a.peer);
        this.x.put(B1, r2.get(B1, 0) - 1);
    }

    public final void f() {
        ne5 ne5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            ne5Var = this;
            ofFloat.addUpdateListener(new av4(ne5Var, this.z0, this.s0, this.t0, (byte) 1));
            ne5Var.C0.addListener(new me5(ne5Var, (byte) 2));
            ne5Var.C0.setDuration(350L);
            ne5Var.C0.setInterpolator(q53.f);
            ne5Var.C0.start();
            ne5Var.h = System.currentTimeMillis();
        } else {
            ne5Var = this;
        }
        ne5Var.B0 = false;
        ne5Var.u0 = false;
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
    public final void h(zd2 zd2Var) {
        long B1;
        ld5 ld5Var;
        ld5 ld5Var2;
        hd5 hd5Var;
        rc5 rc5Var;
        pc5 pc5Var;
        rc5 rc5Var2;
        zd2 zd2Var2;
        zd2 zd2Var3 = this.e;
        if (zd2Var == null) {
            if (zd2Var3 == null) {
                return;
            } else {
                B1 = 0;
            }
        } else if (zd2Var.equals(zd2Var3)) {
            return;
        } else {
            B1 = a87.B1(zd2Var.a.peer);
        }
        ld5 ld5Var3 = this.E;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (ld5Var3 != null) {
            ArrayList arrayList = ld5Var3.m0;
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
        if (sharedInstance != null && (zd2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(zd2Var2.a, false, zd2Var2.b);
        }
        this.e = zd2Var;
        byte b = 1;
        if (sharedInstance != null && zd2Var != null) {
            sharedInstance.requestFullScreen(zd2Var.a, true, zd2Var.b);
        }
        this.d = B1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        p41 p41Var = this.l0;
        jc5 jc5Var = this.k0;
        if (zd2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                ld5 ld5Var4 = this.E;
                if (ld5Var4.c != null || ld5Var4.d != null || ld5Var4.e != null) {
                    zd2 zd2Var4 = ld5Var4.x;
                    if (yd2.E(zd2Var4.a, zd2Var4.b, this.j0)) {
                        this.E.h(false, true);
                    }
                }
                this.E.b(true);
                rc5 rc5Var3 = this.E.c;
                if (rc5Var3 != null) {
                    rc5Var3.setRenderer(null);
                }
                pc5 pc5Var2 = this.E.d;
                if (pc5Var2 != null) {
                    pc5Var2.setRenderer(null);
                }
                rc5 rc5Var4 = this.E.e;
                if (rc5Var4 != null) {
                    rc5Var4.setRenderer(null);
                }
                ld5 ld5Var5 = this.E;
                ld5Var5.animate().alpha(0.0f).setListener(new le5(this, ld5Var5, b2)).setDuration(350L).start();
            }
            p41Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.I;
                if (i2 >= arrayList2.size()) {
                    ld5Var = null;
                    break;
                } else {
                    if (((ld5) arrayList2.get(i2)).x.equals(zd2Var)) {
                        ld5Var = (ld5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            i53 i53Var = this.d0;
            if (ld5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    i53Var.a(false, false);
                    this.E.b(false);
                    ld5Var.b(false);
                    if (!this.N0) {
                        ld5 ld5Var6 = this.E;
                        if (ld5Var6.c != null || ld5Var6.d != null || ld5Var6.e != null) {
                            ld5Var2 = new ld5(this, this.j0, jc5Var);
                            ld5 ld5Var7 = this.E;
                            rc5 rc5Var5 = ld5Var7.c;
                            pc5 pc5Var3 = ld5Var7.d;
                            rc5 rc5Var6 = ld5Var7.e;
                            ld5Var2.c = rc5Var5;
                            ld5Var2.d = pc5Var3;
                            ld5Var2.e = rc5Var6;
                            ld5Var2.g(this.b, false);
                            ld5Var2.j(false);
                            rc5 rc5Var7 = this.E.c;
                            if (rc5Var7 != null) {
                                rc5Var7.setRenderer(ld5Var2);
                            }
                            pc5 pc5Var4 = this.E.d;
                            if (pc5Var4 != null) {
                                pc5Var4.setRenderer(ld5Var2);
                            }
                            rc5 rc5Var8 = this.E.e;
                            if (rc5Var8 != null) {
                                rc5Var8.setRenderer(ld5Var2);
                            }
                            ld5 ld5Var8 = new ld5(this, this.j0, jc5Var);
                            ld5Var8.x = ld5Var.x;
                            rc5 rc5Var9 = ld5Var.c;
                            pc5 pc5Var5 = ld5Var.d;
                            rc5 rc5Var10 = ld5Var.e;
                            ld5Var8.c = rc5Var9;
                            ld5Var8.d = pc5Var5;
                            ld5Var8.e = rc5Var10;
                            ld5Var8.g(this.b, false);
                            ld5Var8.j(false);
                            hd5Var = ld5Var8.a;
                            hd5Var.d.setAlpha(1.0f);
                            hd5Var.e.setAlpha(1.0f);
                            rc5Var = ld5Var.c;
                            if (rc5Var != null) {
                                rc5Var.setRenderer(ld5Var8);
                            }
                            pc5Var = ld5Var.d;
                            if (pc5Var != null) {
                                pc5Var.setRenderer(ld5Var8);
                            }
                            rc5Var2 = ld5Var.e;
                            if (rc5Var2 != null) {
                                rc5Var2.setRenderer(ld5Var8);
                            }
                            ld5Var8.F = true;
                            ld5Var8.setAlpha(0.0f);
                            this.F = this.E;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ld5Var8, (Property<ld5, Float>) property, 0.0f, 1.0f);
                            this.O0 = ofFloat;
                            ofFloat.addListener(new i8(this, ld5Var8, ld5Var, (byte) 7));
                            if (ld5Var2 != null) {
                                ld5Var2.setAlpha(0.0f);
                                ld5Var2.setScaleX(0.5f);
                                ld5Var2.setScaleY(0.5f);
                                ld5Var2.F = true;
                            }
                            ug4 ug4Var = new ug4((Object) this, (Object) ld5Var, (Object) ld5Var2, (byte) 22);
                            if (hd5Var.d.c.P) {
                                gl.e3(ug4Var, 250L);
                                ld5Var8.m0.add(ug4Var);
                            } else {
                                ug4Var.run();
                            }
                            d();
                            this.E = ld5Var8;
                            ld5Var8.h(true, false);
                            j();
                        }
                    }
                    ld5Var2 = null;
                    ld5 ld5Var82 = new ld5(this, this.j0, jc5Var);
                    ld5Var82.x = ld5Var.x;
                    rc5 rc5Var92 = ld5Var.c;
                    pc5 pc5Var52 = ld5Var.d;
                    rc5 rc5Var102 = ld5Var.e;
                    ld5Var82.c = rc5Var92;
                    ld5Var82.d = pc5Var52;
                    ld5Var82.e = rc5Var102;
                    ld5Var82.g(this.b, false);
                    ld5Var82.j(false);
                    hd5Var = ld5Var82.a;
                    hd5Var.d.setAlpha(1.0f);
                    hd5Var.e.setAlpha(1.0f);
                    rc5Var = ld5Var.c;
                    if (rc5Var != null) {
                    }
                    pc5Var = ld5Var.d;
                    if (pc5Var != null) {
                    }
                    rc5Var2 = ld5Var.e;
                    if (rc5Var2 != null) {
                    }
                    ld5Var82.F = true;
                    ld5Var82.setAlpha(0.0f);
                    this.F = this.E;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ld5Var82, (Property<ld5, Float>) property, 0.0f, 1.0f);
                    this.O0 = ofFloat2;
                    ofFloat2.addListener(new i8(this, ld5Var82, ld5Var, (byte) 7));
                    if (ld5Var2 != null) {
                    }
                    ug4 ug4Var2 = new ug4((Object) this, (Object) ld5Var, (Object) ld5Var2, (byte) 22);
                    if (hd5Var.d.c.P) {
                    }
                    d();
                    this.E = ld5Var82;
                    ld5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.E = ld5Var;
                    ld5Var.h(true, true);
                    invalidate();
                    i53Var.a(this.f, false);
                }
            } else if (this.b) {
                ld5 ld5Var9 = this.E;
                if (ld5Var9.c == null) {
                    if (!((ld5Var9.d != null) | (ld5Var9.e != null))) {
                        ld5Var9.b(true);
                        ld5 ld5Var10 = new ld5(this, this.j0, jc5Var);
                        ld5Var10.x = zd2Var;
                        ld5Var10.g(this.b, false);
                        ld5Var10.h(true, false);
                        ld5Var10.F = true;
                        ld5Var10.setAlpha(0.0f);
                        this.F = this.E;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.O0 = ofFloat3;
                        ofFloat3.addUpdateListener(new kk(this, ld5Var10, (byte) 17));
                        this.O0.addListener(new le5(this, ld5Var10, objArr2 == true ? 1 : 0));
                        this.O0.start();
                        d();
                        this.E = ld5Var10;
                        ld5Var10.h(true, false);
                        this.E.j(false);
                        j();
                    }
                }
                ld5Var9.b(false);
                ld5 ld5Var11 = new ld5(this, this.j0, jc5Var);
                ld5 ld5Var12 = this.E;
                rc5 rc5Var11 = ld5Var12.c;
                pc5 pc5Var6 = ld5Var12.d;
                rc5 rc5Var12 = ld5Var12.e;
                ld5Var11.c = rc5Var11;
                ld5Var11.d = pc5Var6;
                ld5Var11.e = rc5Var12;
                ld5Var11.g(this.b, false);
                ld5Var11.j(false);
                rc5 rc5Var13 = this.E.c;
                if (rc5Var13 != null) {
                    rc5Var13.setRenderer(ld5Var11);
                }
                pc5 pc5Var7 = this.E.d;
                if (pc5Var7 != null) {
                    pc5Var7.setRenderer(ld5Var11);
                }
                rc5 rc5Var14 = this.E.e;
                if (rc5Var14 != null) {
                    rc5Var14.setRenderer(ld5Var11);
                }
                ld5Var11.setAlpha(0.0f);
                ld5Var11.setScaleX(0.5f);
                ld5Var11.setScaleY(0.5f);
                ld5Var11.F = true;
                oh4 oh4Var = new oh4(this, ld5Var11, (byte) 24);
                if (ld5Var11.a.d.c.P) {
                    oh4Var.run();
                } else {
                    gl.e3(oh4Var, 250L);
                    ld5Var11.m0.add(oh4Var);
                }
                ld5 ld5Var102 = new ld5(this, this.j0, jc5Var);
                ld5Var102.x = zd2Var;
                ld5Var102.g(this.b, false);
                ld5Var102.h(true, false);
                ld5Var102.F = true;
                ld5Var102.setAlpha(0.0f);
                this.F = this.E;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.O0 = ofFloat32;
                ofFloat32.addUpdateListener(new kk(this, ld5Var102, (byte) 17));
                this.O0.addListener(new le5(this, ld5Var102, objArr2 == true ? 1 : 0));
                this.O0.start();
                d();
                this.E = ld5Var102;
                ld5Var102.h(true, false);
                this.E.j(false);
                j();
            } else {
                this.b = true;
                d();
                ld5 ld5Var13 = new ld5(this, this.j0, jc5Var);
                this.E = ld5Var13;
                ld5Var13.x = zd2Var;
                ld5Var13.g(this.b, false);
                this.E.h(true, false);
                this.E.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.E, (Property<ld5, Float>) property, 0.0f, 1.0f);
                this.O0 = ofFloat4;
                ofFloat4.addListener(new me5(this, objArr == true ? 1 : 0));
                this.O0.start();
                invalidate();
                i53Var.a(this.f, false);
            }
            p41Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                p41Var.setVisibility(0);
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
            ofFloat5.addUpdateListener(new ke5(this, b));
            ld5 ld5Var14 = this.E;
            ld5Var14.r = true;
            int i3 = jc5Var.a;
            this.M0 = this.H0;
            this.y.d();
            this.r.addListener(new le5(this, ld5Var14, b));
            this.r.setInterpolator(q53.f);
            this.r.setDuration(350L);
            hd5 hd5Var2 = this.E.a;
            ValueAnimator valueAnimator4 = this.r;
            if (hd5Var2.F) {
                hd5Var2.H.add(valueAnimator4);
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
            if (a87.B1(((ld5) arrayList.get(i)).x.a.peer) == a87.B1(groupCallParticipant.peer)) {
                ((ld5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = jc5.r5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = gl.M(328.0f);
        } else if (jc5.q5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = gl.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.o0.setVisibility((!jc5.q5 || jc5.r5) ? 8 : 0);
        m81 m81Var = this.g0;
        m81Var.getLayoutParams().height = gl.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        m81Var.getLayoutParams().width = gl.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.J.getLayoutParams()).rightMargin = jc5.q5 ? gl.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.L0[i3].getLayoutParams();
            if (this.N0) {
                marginLayoutParams.rightMargin = gl.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = jc5.q5 ? gl.M(180.0f) : 0;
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
        jc5 jc5Var = this.k0;
        if ((z2 || this.H0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.I0 = false;
            if (this.H0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.J0) <= gl.M(120.0f)) {
                    b(false);
                } else {
                    jc5Var.Q0(null);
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
        ld5 ld5Var = this.E;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        qx0 qx0Var = ld5Var.O;
        Rect rect = ld5Var.z0;
        qx0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.H0) {
                RectF rectF = gl.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.E.getMeasuredWidth() + ((jc5.q5 && this.W) ? -gl.M(90.0f) : 0), this.E.getMeasuredHeight() + ((jc5.q5 || !this.W) ? 0 : -gl.M(90.0f)));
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
                    rt rtVar = this.J;
                    rectF2.set(rtVar.getX(), rtVar.getY(), rtVar.getX() + rtVar.getWidth(), rtVar.getY() + rtVar.getHeight());
                    if (this.j0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.j0.f.size(); i++) {
                            if (this.N == a87.B1(((zd2) this.j0.f.get(i)).a.peer)) {
                                jc5Var.Q0((zd2) this.j0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            jc5Var.Q0(new zd2((TLRPC.GroupCallParticipant) this.j0.d.f(this.N), false));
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
                        mrc mrcVar = this.E.a.d;
                        RectF rectF3 = gl.P;
                        rectF3.set(mrcVar.getX(), mrcVar.getY(), mrcVar.getX() + mrcVar.getMeasuredWidth(), mrcVar.getY() + mrcVar.getMeasuredHeight());
                        rectF3.inset(((mrcVar.getMeasuredHeight() * this.E.a.U) - mrcVar.getMeasuredHeight()) / 2.0f, ((mrcVar.getMeasuredWidth() * this.E.a.U) - mrcVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = jc5.q5;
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

    public void setGroupCall(yd2 yd2Var) {
        this.j0 = yd2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.N0 != z) {
            this.N0 = z;
            p41 p41Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p41Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? gl.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -gl.M(8.0f) : 0;
            if (this.N0) {
                p41Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            qd0 qd0Var = new qd0(false);
            qd0Var.a(-1);
            p41Var.setImageDrawable(qd0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            ld5 ld5Var = this.E;
            if (ld5Var != null) {
                ld5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        tc0 tc0Var;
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
                kc5 kc5Var = new kc5(this, (byte) 5);
                this.Q0 = kc5Var;
                gl.e3(kc5Var, (System.currentTimeMillis() - this.P0) + 50);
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
            tc0Var = this.K;
            if (i3 >= m) {
                break;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i3));
            if (groupCallParticipant.self || groupCallParticipant.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (a87.B1(this.e.a.peer) == a87.B1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long B1 = a87.B1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.N = a87.B1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (B1 > 0) {
                                user = fg7.s1(i2).X1(Long.valueOf(B1));
                                M0 = null;
                            } else {
                                M0 = fg7.s1(i2).M0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                tc0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(ogc.k(user, true), new cdc(gl.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new cdc(gl.o()), 0);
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
                rt rtVar = this.J;
                this.Q = rtVar.getLeft();
                this.S = rtVar.getRight();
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
        String J0 = ve6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? gl.M(40.0f) : i4 == 2 ? gl.M(64.0f) : gl.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = gl.M(16.0f);
        this.M = z3;
        invalidate();
        while (i4 < 3) {
            tc0Var.b(i4, i2, null);
            i4++;
        }
        tc0Var.a(z2);
    }
}
