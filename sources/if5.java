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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class if5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public ge5 E;
    public boolean E0;
    public ge5 F;
    public float F0;
    public final nc5 G;
    public float G0;
    public final wa5 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final fu J;
    public float J0;
    public final hd0 K;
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
    public sc5 Q0;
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
    public final c63 d0;
    public ne2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final z81 g0;
    public long h;
    public boolean h0;
    public final gw3 i0;
    public me2 j0;
    public final fd5 k0;
    public final c51 l0;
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
    public final co y;
    public int y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public if5(LaunchActivity launchActivity, nc5 nc5Var, wa5 wa5Var, ArrayList arrayList, me2 me2Var, fd5 fd5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new co((int[]) null);
        this.P = 1.0f;
        final byte b = 1;
        this.W = true;
        final ab5 ab5Var = (ab5) this;
        this.i0 = new gw3(ab5Var, (byte) 15);
        this.z0 = 1.0f;
        byte b2 = 2;
        this.L0 = new UndoView[2];
        this.G = nc5Var;
        this.H = wa5Var;
        this.I = arrayList;
        this.j0 = me2Var;
        this.k0 = fd5Var;
        c51 c51Var = new c51(launchActivity, b2);
        this.l0 = c51Var;
        ee0 ee0Var = new ee0(false);
        ee0Var.a(-1);
        c51Var.setImageDrawable(ee0Var);
        c51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        c51Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        c51Var.setBackground(wtb.f0(mo2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, mo2.o(-16777216, es7.y1)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, sye.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, mo2.o(-16777216, es7.y1)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, sye.e(es7.p2, -1, 5));
        addView(c51Var, sye.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        c51Var.setOnClickListener(new View.OnClickListener() { // from class: ef5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                ab5 ab5Var2 = ab5Var;
                switch (b3) {
                    case 0:
                        ab5Var2.R0.onBackPressed();
                        break;
                    default:
                        if (ab5Var2.b) {
                            boolean z = !ab5Var2.f;
                            ab5Var2.f = z;
                            ab5Var2.d0.a(z, true);
                            ab5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        c7 c7Var = new c7(b2, launchActivity, ab5Var);
        this.m0 = c7Var;
        int M = pl.M(20.0f);
        int o = mo2.o(-1, 100);
        fg0 i0 = wtb.i0(M, M, M, M, 0, o, o);
        z81 z81Var = new z81((Object) ab5Var, (Context) launchActivity, (Object) i0, (byte) 9);
        this.g0 = z81Var;
        z81Var.setOnClickListener(new View.OnClickListener() { // from class: ef5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                ab5 ab5Var2 = ab5Var;
                switch (b3) {
                    case 0:
                        ab5Var2.R0.onBackPressed();
                        break;
                    default:
                        if (ab5Var2.b) {
                            boolean z = !ab5Var2.f;
                            ab5Var2.f = z;
                            ab5Var2.d0.a(z, true);
                            ab5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        i0.setCallback(z81Var);
        addView(z81Var);
        c63 c63Var = new c63(launchActivity, R.drawable.msg_pin_filled, -1);
        this.d0 = c63Var;
        float f = -pl.M(1.0f);
        float M2 = pl.M(2.0f);
        float M3 = pl.M(1.0f);
        c63Var.i = f;
        c63Var.j = M2;
        c63Var.k = M3;
        c63Var.invalidateSelf();
        c7Var.setImageDrawable(c63Var);
        c7Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        addView(c7Var, sye.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pl.o());
        textView.setText(qf6.M0(2131752572, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(pl.o());
        textView2.setText(qf6.M0(2131752571, null));
        addView(textView, sye.e(-2, -2, 51));
        addView(textView2, sye.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(qf6.M0(2131754803, null));
        int M4 = pl.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(wtb.f0(mo2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new jg3(ab5Var, fd5Var, (byte) 25));
        addView(imageView, sye.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        fu fuVar = new fu(ab5Var, launchActivity, wtb.b0(pl.M(18.0f), mo2.o(wtb.w0(null, wtb.kh, false), es7.h3)), (byte) 18);
        this.J = fuVar;
        hd0 hd0Var = new hd0(launchActivity, true);
        this.K = hd0Var;
        hd0Var.setStyle(10);
        fuVar.setClipChildren(false);
        fuVar.setClipToPadding(false);
        fuVar.addView(hd0Var, sye.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        fuVar.addView(textView3, sye.e(-2, -2, 16));
        addView(fuVar, sye.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new nt1(ab5Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(pl.M(10.0f));
            addView(this.L0[i], sye.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(fd5.r5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            fd5 fd5Var = ((ab5) this).R0;
            if (fd5Var.P3 != null) {
                fd5Var.k5.a(!r1.W, true);
            }
            gw3 gw3Var = this.i0;
            if (!z || !this.b) {
                this.h0 = false;
                pl.r(gw3Var);
            } else if (!this.h0) {
                this.h0 = true;
                pl.f3(gw3Var, 3000L);
            }
            ge5 ge5Var = this.E;
            if (ge5Var != null) {
                ge5Var.requestLayout();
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
            ofFloat.addUpdateListener(new ff5(this, b));
            this.K0.addListener(new hf5(this, b2));
            ValueAnimator valueAnimator = this.K0;
            k63 k63Var = k63.f;
            valueAnimator.setInterpolator(k63Var);
            this.K0.setDuration(z ? 350L : 200L);
            this.K0.setInterpolator(k63Var);
            ge5 ge5Var = this.E;
            if (ge5Var != null) {
                ce5 ce5Var = ge5Var.a;
                ValueAnimator valueAnimator2 = this.K0;
                if (ce5Var.F) {
                    ce5Var.H.add(valueAnimator2);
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
        ge5 ge5Var = this.E;
        if (ge5Var != null) {
            if (ge5Var.o0 || ge5Var.p0 != 0.0f) {
                ge5Var.o0 = false;
                ge5Var.p0 = 0.0f;
                ge5Var.a.invalidate();
                ge5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ge5 ge5Var;
        ge5 ge5Var2;
        ge5 ge5Var3;
        UndoView[] undoViewArr;
        if (fd5.r5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            nc5 nc5Var = this.G;
            float y = nc5Var.getY() - getTop();
            float measuredHeight = (nc5Var.getMeasuredHeight() + y) - nc5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = fd5.r5;
            if (!z && (ge5Var = this.E) != null && !ge5Var.P && ge5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            ge5 ge5Var4 = this.F;
            if (ge5Var4 != null && ge5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            ge5 ge5Var5 = this.E;
            if (ge5Var5 != null && ge5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = pl.P;
                    rectF.set(this.E.getX(), this.E.getY(), this.E.getX() + this.E.getMeasuredWidth(), this.E.getY() + this.E.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.E.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.H0 || this.K0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((fd5.q5 || fd5.r5) ? 0 : pl.M(90.0f)));
                }
                canvas.translate(this.E.getX(), this.E.getY());
                ge5 ge5Var6 = this.E;
                float f3 = this.J0;
                if (ge5Var6.o0 != z2 || ge5Var6.p0 != f3) {
                    ge5Var6.o0 = z2;
                    ge5Var6.p0 = f3;
                    ge5Var6.a.invalidate();
                    ge5Var6.invalidate();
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
                float f4 = fd5.q5 ? 0.0f : (1.0f - this.a0) * (-pl.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (fd5.q5 ? 0 : pl.M(90.0f))) + f4) - pl.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i].getX() - pl.M(8.0f), undoViewArr2[i].getY() - pl.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - pl.M(8.0f), ((undoViewArr2[i].getY() - (fd5.q5 ? 0 : pl.M(90.0f))) + f4) - pl.M(26.0f));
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
        if (valueAnimator == null || (ge5Var2 = this.F) == null || (ge5Var3 = this.E) == null) {
            ge5 ge5Var7 = this.E;
            float f6 = 255.0f * f5;
            if (ge5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - ge5Var7.a0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = ge5Var2.W;
            boolean z4 = ge5Var3.W;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - ge5Var3.getAlpha() : ge5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.l0.setAlpha(f5);
        me2 me2Var = this.j0;
        c7 c7Var = this.m0;
        ImageView imageView = this.w;
        if (me2Var == null || !me2Var.b.rtmp_stream) {
            c7Var.setAlpha(f5);
            c7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (fd5.q5) {
                imageView.setTranslationX((1.0f - this.a0) * (-pl.M(72.0f)));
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
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - pl.M(1.0f);
        c63 c63Var = this.d0;
        float f7 = c63Var.g;
        float z5 = (en4.z(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - pl.M(21.0f)) - (fd5.r5 ? pl.M(328.0f) : fd5.q5 ? pl.M(180.0f) : 0);
        textView.setTranslationX(z5);
        textView2.setTranslationX(z5);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        z81 z81Var = this.g0;
        z81Var.setTranslationX(z5 - pl.M(36.0f));
        z81Var.setTranslationY((a.getCurrentActionBarHeight() - z81Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(z5 - pl.M(44.0f));
        textView.setAlpha((1.0f - c63Var.g) * f5);
        textView2.setAlpha(c63Var.g * f5);
        z81Var.setAlpha(f5);
        float f8 = this.P;
        fu fuVar = this.J;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.P = f9;
            if (f9 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            fuVar.invalidate();
        }
        boolean z6 = this.M;
        float f10 = this.O;
        if (z6) {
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
        if (fd5.q5) {
            fuVar.setTranslationY(pl.M(16.0f));
        } else {
            fuVar.setTranslationY((pl.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + pl.M(8.0f));
        }
        fuVar.setAlpha(this.O * this.c);
        fuVar.setScaleX((this.O * 0.5f) + 0.5f);
        fuVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (fd5.r5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        wa5 wa5Var = this.H;
        if (wa5Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < wa5Var.getChildCount(); i3++) {
                kd5 kd5Var = (kd5) wa5Var.getChildAt(i3);
                if (kd5Var.getVisibility() == 0 && kd5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(wa5Var.getX() + kd5Var.getX(), wa5Var.getY() + kd5Var.getY());
                    canvas.scale(kd5Var.getScaleX(), kd5Var.getScaleY(), kd5Var.getMeasuredWidth() / 2.0f, kd5Var.getMeasuredHeight() / 2.0f);
                    kd5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        nc5 nc5Var = this.G;
        if (!z) {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof ge5) {
                    ge5 ge5Var = (ge5) view;
                    if (ge5Var != this.E && ge5Var != this.F && !this.V && !ge5Var.y0) {
                        if (ge5Var.c == null) {
                            if (!fd5.r5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = nc5Var.getY() - getTop();
                        float measuredHeight = (nc5Var.getMeasuredHeight() + y) - nc5Var.getTranslationY();
                        float f = this.c;
                        if (ge5Var.d == null) {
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
        } else if ((view instanceof ge5) && ((ge5) view).y0) {
            float y2 = nc5Var.getY() - getTop();
            float measuredHeight2 = (nc5Var.getMeasuredHeight() + y2) - nc5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(ge5 ge5Var) {
        this.I.remove(ge5Var);
        long C1 = u87.C1(ge5Var.x.a.peer);
        this.x.put(C1, r2.get(C1, 0) - 1);
    }

    public final void f() {
        if5 if5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            if5Var = this;
            ofFloat.addUpdateListener(new uv4(if5Var, this.z0, this.s0, this.t0, (byte) 1));
            if5Var.C0.addListener(new hf5(if5Var, (byte) 2));
            if5Var.C0.setDuration(350L);
            if5Var.C0.setInterpolator(k63.f);
            if5Var.C0.start();
            if5Var.h = System.currentTimeMillis();
        } else {
            if5Var = this;
        }
        if5Var.B0 = false;
        if5Var.u0 = false;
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
    public final void h(ne2 ne2Var) {
        long C1;
        ge5 ge5Var;
        ge5 ge5Var2;
        ce5 ce5Var;
        md5 md5Var;
        kd5 kd5Var;
        md5 md5Var2;
        ne2 ne2Var2;
        ne2 ne2Var3 = this.e;
        if (ne2Var == null) {
            if (ne2Var3 == null) {
                return;
            } else {
                C1 = 0;
            }
        } else if (ne2Var.equals(ne2Var3)) {
            return;
        } else {
            C1 = u87.C1(ne2Var.a.peer);
        }
        ge5 ge5Var3 = this.E;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (ge5Var3 != null) {
            ArrayList arrayList = ge5Var3.m0;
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
        if (sharedInstance != null && (ne2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(ne2Var2.a, false, ne2Var2.b);
        }
        this.e = ne2Var;
        byte b = 1;
        if (sharedInstance != null && ne2Var != null) {
            sharedInstance.requestFullScreen(ne2Var.a, true, ne2Var.b);
        }
        this.d = C1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        c51 c51Var = this.l0;
        fd5 fd5Var = this.k0;
        if (ne2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                ge5 ge5Var4 = this.E;
                if (ge5Var4.c != null || ge5Var4.d != null || ge5Var4.e != null) {
                    ne2 ne2Var4 = ge5Var4.x;
                    if (me2.E(ne2Var4.a, ne2Var4.b, this.j0)) {
                        this.E.h(false, true);
                    }
                }
                this.E.b(true);
                md5 md5Var3 = this.E.c;
                if (md5Var3 != null) {
                    md5Var3.setRenderer(null);
                }
                kd5 kd5Var2 = this.E.d;
                if (kd5Var2 != null) {
                    kd5Var2.setRenderer(null);
                }
                md5 md5Var4 = this.E.e;
                if (md5Var4 != null) {
                    md5Var4.setRenderer(null);
                }
                ge5 ge5Var5 = this.E;
                ge5Var5.animate().alpha(0.0f).setListener(new gf5(this, ge5Var5, b2)).setDuration(350L).start();
            }
            c51Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.I;
                if (i2 >= arrayList2.size()) {
                    ge5Var = null;
                    break;
                } else {
                    if (((ge5) arrayList2.get(i2)).x.equals(ne2Var)) {
                        ge5Var = (ge5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            c63 c63Var = this.d0;
            if (ge5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    c63Var.a(false, false);
                    this.E.b(false);
                    ge5Var.b(false);
                    if (!this.N0) {
                        ge5 ge5Var6 = this.E;
                        if (ge5Var6.c != null || ge5Var6.d != null || ge5Var6.e != null) {
                            ge5Var2 = new ge5(this, this.j0, fd5Var);
                            ge5 ge5Var7 = this.E;
                            md5 md5Var5 = ge5Var7.c;
                            kd5 kd5Var3 = ge5Var7.d;
                            md5 md5Var6 = ge5Var7.e;
                            ge5Var2.c = md5Var5;
                            ge5Var2.d = kd5Var3;
                            ge5Var2.e = md5Var6;
                            ge5Var2.g(this.b, false);
                            ge5Var2.j(false);
                            md5 md5Var7 = this.E.c;
                            if (md5Var7 != null) {
                                md5Var7.setRenderer(ge5Var2);
                            }
                            kd5 kd5Var4 = this.E.d;
                            if (kd5Var4 != null) {
                                kd5Var4.setRenderer(ge5Var2);
                            }
                            md5 md5Var8 = this.E.e;
                            if (md5Var8 != null) {
                                md5Var8.setRenderer(ge5Var2);
                            }
                            ge5 ge5Var8 = new ge5(this, this.j0, fd5Var);
                            ge5Var8.x = ge5Var.x;
                            md5 md5Var9 = ge5Var.c;
                            kd5 kd5Var5 = ge5Var.d;
                            md5 md5Var10 = ge5Var.e;
                            ge5Var8.c = md5Var9;
                            ge5Var8.d = kd5Var5;
                            ge5Var8.e = md5Var10;
                            ge5Var8.g(this.b, false);
                            ge5Var8.j(false);
                            ce5Var = ge5Var8.a;
                            ce5Var.d.setAlpha(1.0f);
                            ce5Var.e.setAlpha(1.0f);
                            md5Var = ge5Var.c;
                            if (md5Var != null) {
                                md5Var.setRenderer(ge5Var8);
                            }
                            kd5Var = ge5Var.d;
                            if (kd5Var != null) {
                                kd5Var.setRenderer(ge5Var8);
                            }
                            md5Var2 = ge5Var.e;
                            if (md5Var2 != null) {
                                md5Var2.setRenderer(ge5Var8);
                            }
                            ge5Var8.F = true;
                            ge5Var8.setAlpha(0.0f);
                            this.F = this.E;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ge5Var8, (Property<ge5, Float>) property, 0.0f, 1.0f);
                            this.O0 = ofFloat;
                            ofFloat.addListener(new i8(this, ge5Var8, ge5Var, (byte) 7));
                            if (ge5Var2 != null) {
                                ge5Var2.setAlpha(0.0f);
                                ge5Var2.setScaleX(0.5f);
                                ge5Var2.setScaleY(0.5f);
                                ge5Var2.F = true;
                            }
                            ph4 ph4Var = new ph4((Object) this, (Object) ge5Var, (Object) ge5Var2, (byte) 22);
                            if (ce5Var.d.c.P) {
                                pl.f3(ph4Var, 250L);
                                ge5Var8.m0.add(ph4Var);
                            } else {
                                ph4Var.run();
                            }
                            d();
                            this.E = ge5Var8;
                            ge5Var8.h(true, false);
                            j();
                        }
                    }
                    ge5Var2 = null;
                    ge5 ge5Var82 = new ge5(this, this.j0, fd5Var);
                    ge5Var82.x = ge5Var.x;
                    md5 md5Var92 = ge5Var.c;
                    kd5 kd5Var52 = ge5Var.d;
                    md5 md5Var102 = ge5Var.e;
                    ge5Var82.c = md5Var92;
                    ge5Var82.d = kd5Var52;
                    ge5Var82.e = md5Var102;
                    ge5Var82.g(this.b, false);
                    ge5Var82.j(false);
                    ce5Var = ge5Var82.a;
                    ce5Var.d.setAlpha(1.0f);
                    ce5Var.e.setAlpha(1.0f);
                    md5Var = ge5Var.c;
                    if (md5Var != null) {
                    }
                    kd5Var = ge5Var.d;
                    if (kd5Var != null) {
                    }
                    md5Var2 = ge5Var.e;
                    if (md5Var2 != null) {
                    }
                    ge5Var82.F = true;
                    ge5Var82.setAlpha(0.0f);
                    this.F = this.E;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ge5Var82, (Property<ge5, Float>) property, 0.0f, 1.0f);
                    this.O0 = ofFloat2;
                    ofFloat2.addListener(new i8(this, ge5Var82, ge5Var, (byte) 7));
                    if (ge5Var2 != null) {
                    }
                    ph4 ph4Var2 = new ph4((Object) this, (Object) ge5Var, (Object) ge5Var2, (byte) 22);
                    if (ce5Var.d.c.P) {
                    }
                    d();
                    this.E = ge5Var82;
                    ge5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.E = ge5Var;
                    ge5Var.h(true, true);
                    invalidate();
                    c63Var.a(this.f, false);
                }
            } else if (this.b) {
                ge5 ge5Var9 = this.E;
                if (ge5Var9.c == null) {
                    if (!((ge5Var9.d != null) | (ge5Var9.e != null))) {
                        ge5Var9.b(true);
                        ge5 ge5Var10 = new ge5(this, this.j0, fd5Var);
                        ge5Var10.x = ne2Var;
                        ge5Var10.g(this.b, false);
                        ge5Var10.h(true, false);
                        ge5Var10.F = true;
                        ge5Var10.setAlpha(0.0f);
                        this.F = this.E;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.O0 = ofFloat3;
                        ofFloat3.addUpdateListener(new tk(this, ge5Var10, (byte) 17));
                        this.O0.addListener(new gf5(this, ge5Var10, objArr2 == true ? 1 : 0));
                        this.O0.start();
                        d();
                        this.E = ge5Var10;
                        ge5Var10.h(true, false);
                        this.E.j(false);
                        j();
                    }
                }
                ge5Var9.b(false);
                ge5 ge5Var11 = new ge5(this, this.j0, fd5Var);
                ge5 ge5Var12 = this.E;
                md5 md5Var11 = ge5Var12.c;
                kd5 kd5Var6 = ge5Var12.d;
                md5 md5Var12 = ge5Var12.e;
                ge5Var11.c = md5Var11;
                ge5Var11.d = kd5Var6;
                ge5Var11.e = md5Var12;
                ge5Var11.g(this.b, false);
                ge5Var11.j(false);
                md5 md5Var13 = this.E.c;
                if (md5Var13 != null) {
                    md5Var13.setRenderer(ge5Var11);
                }
                kd5 kd5Var7 = this.E.d;
                if (kd5Var7 != null) {
                    kd5Var7.setRenderer(ge5Var11);
                }
                md5 md5Var14 = this.E.e;
                if (md5Var14 != null) {
                    md5Var14.setRenderer(ge5Var11);
                }
                ge5Var11.setAlpha(0.0f);
                ge5Var11.setScaleX(0.5f);
                ge5Var11.setScaleY(0.5f);
                ge5Var11.F = true;
                ji4 ji4Var = new ji4(this, ge5Var11, (byte) 24);
                if (ge5Var11.a.d.c.P) {
                    ji4Var.run();
                } else {
                    pl.f3(ji4Var, 250L);
                    ge5Var11.m0.add(ji4Var);
                }
                ge5 ge5Var102 = new ge5(this, this.j0, fd5Var);
                ge5Var102.x = ne2Var;
                ge5Var102.g(this.b, false);
                ge5Var102.h(true, false);
                ge5Var102.F = true;
                ge5Var102.setAlpha(0.0f);
                this.F = this.E;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.O0 = ofFloat32;
                ofFloat32.addUpdateListener(new tk(this, ge5Var102, (byte) 17));
                this.O0.addListener(new gf5(this, ge5Var102, objArr2 == true ? 1 : 0));
                this.O0.start();
                d();
                this.E = ge5Var102;
                ge5Var102.h(true, false);
                this.E.j(false);
                j();
            } else {
                this.b = true;
                d();
                ge5 ge5Var13 = new ge5(this, this.j0, fd5Var);
                this.E = ge5Var13;
                ge5Var13.x = ne2Var;
                ge5Var13.g(this.b, false);
                this.E.h(true, false);
                this.E.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.E, (Property<ge5, Float>) property, 0.0f, 1.0f);
                this.O0 = ofFloat4;
                ofFloat4.addListener(new hf5(this, objArr == true ? 1 : 0));
                this.O0.start();
                invalidate();
                c63Var.a(this.f, false);
            }
            c51Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                c51Var.setVisibility(0);
                this.m0.setVisibility(0);
                this.f0.setVisibility(0);
                this.g0.setVisibility(0);
            } else {
                setUiVisible(true);
                if (this.h0) {
                    this.h0 = false;
                    pl.r(this.i0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new ff5(this, b));
            ge5 ge5Var14 = this.E;
            ge5Var14.r = true;
            int i3 = fd5Var.a;
            this.M0 = this.H0;
            this.y.d();
            this.r.addListener(new gf5(this, ge5Var14, b));
            this.r.setInterpolator(k63.f);
            this.r.setDuration(350L);
            ce5 ce5Var2 = this.E.a;
            ValueAnimator valueAnimator4 = this.r;
            if (ce5Var2.F) {
                ce5Var2.H.add(valueAnimator4);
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
            if (u87.C1(((ge5) arrayList.get(i)).x.a.peer) == u87.C1(groupCallParticipant.peer)) {
                ((ge5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = fd5.r5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = pl.M(328.0f);
        } else if (fd5.q5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = pl.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.o0.setVisibility((!fd5.q5 || fd5.r5) ? 8 : 0);
        z81 z81Var = this.g0;
        z81Var.getLayoutParams().height = pl.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        z81Var.getLayoutParams().width = pl.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.J.getLayoutParams()).rightMargin = fd5.q5 ? pl.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.L0[i3].getLayoutParams();
            if (this.N0) {
                marginLayoutParams.rightMargin = pl.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = fd5.q5 ? pl.M(180.0f) : 0;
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
        fd5 fd5Var = this.k0;
        if ((z2 || this.H0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.I0 = false;
            if (this.H0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.J0) <= pl.M(120.0f)) {
                    b(false);
                } else {
                    fd5Var.Q0(null);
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
        ge5 ge5Var = this.E;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        dy0 dy0Var = ge5Var.O;
        Rect rect = ge5Var.z0;
        dy0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.H0) {
                RectF rectF = pl.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.E.getMeasuredWidth() + ((fd5.q5 && this.W) ? -pl.M(90.0f) : 0), this.E.getMeasuredHeight() + ((fd5.q5 || !this.W) ? 0 : -pl.M(90.0f)));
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
                    RectF rectF2 = pl.P;
                    fu fuVar = this.J;
                    rectF2.set(fuVar.getX(), fuVar.getY(), fuVar.getX() + fuVar.getWidth(), fuVar.getY() + fuVar.getHeight());
                    if (this.j0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.j0.f.size(); i++) {
                            if (this.N == u87.C1(((ne2) this.j0.f.get(i)).a.peer)) {
                                fd5Var.Q0((ne2) this.j0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            fd5Var.Q0(new ne2((TLRPC.GroupCallParticipant) this.j0.d.f(this.N), false));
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
                        RectF rectF3 = pl.P;
                        rectF3.set(jscVar.getX(), jscVar.getY(), jscVar.getX() + jscVar.getMeasuredWidth(), jscVar.getY() + jscVar.getMeasuredHeight());
                        rectF3.inset(((jscVar.getMeasuredHeight() * this.E.a.U) - jscVar.getMeasuredHeight()) / 2.0f, ((jscVar.getMeasuredWidth() * this.E.a.U) - jscVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = fd5.q5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.E.getMeasuredWidth() - pl.M(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.E.getMeasuredHeight() - pl.M(90.0f));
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

    public void setGroupCall(me2 me2Var) {
        this.j0 = me2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.N0 != z) {
            this.N0 = z;
            c51 c51Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c51Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? pl.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -pl.M(8.0f) : 0;
            if (this.N0) {
                c51Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            ee0 ee0Var = new ee0(false);
            ee0Var.a(-1);
            c51Var.setImageDrawable(ee0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            ge5 ge5Var = this.E;
            if (ge5Var != null) {
                ge5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        hd0 hd0Var;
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
                sc5 sc5Var = new sc5(this, (byte) 6);
                this.Q0 = sc5Var;
                pl.f3(sc5Var, (System.currentTimeMillis() - this.P0) + 50);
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
            hd0Var = this.K;
            if (i3 >= m) {
                break;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i3));
            if (groupCallParticipant.self || groupCallParticipant.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (u87.C1(this.e.a.peer) == u87.C1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long C1 = u87.C1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.N = u87.C1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (C1 > 0) {
                                user = ah7.s1(i2).X1(Long.valueOf(C1));
                                M0 = null;
                            } else {
                                M0 = ah7.s1(i2).M0(Long.valueOf(C1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                hd0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(mhc.k(user, true), new zdc(pl.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new zdc(pl.o()), 0);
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
                fu fuVar = this.J;
                this.Q = fuVar.getLeft();
                this.S = fuVar.getRight();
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
        String J0 = qf6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? pl.M(40.0f) : i4 == 2 ? pl.M(64.0f) : pl.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = pl.M(16.0f);
        this.M = z3;
        invalidate();
        while (i4 < 3) {
            hd0Var.b(i4, i2, null);
            i4++;
        }
        hd0Var.a(z2);
    }
}
