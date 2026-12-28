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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class fi5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public lh5 H;
    public boolean H0;
    public lh5 I;
    public float I0;
    public final qx J;
    public float J0;
    public final ov K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final u6a M;
    public float M0;
    public final ie0 N;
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
    public r45 T0;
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
    public oe2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final z53 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final t91 j0;
    public boolean k0;
    public final qu3 l0;
    public ne2 m0;
    public float n;
    public final mg5 n0;
    public final u51 o0;
    public final c7 p0;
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
    public final cp y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public fi5(LaunchActivity launchActivity, qx qxVar, ov ovVar, ArrayList arrayList, ne2 ne2Var, mg5 mg5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new cp((int[]) null);
        this.S = 1.0f;
        final byte b = 1;
        this.c0 = true;
        final we5 we5Var = (we5) this;
        this.l0 = new qu3(we5Var, (byte) 18);
        this.C0 = 1.0f;
        this.O0 = new UndoView[2];
        this.J = qxVar;
        this.K = ovVar;
        this.L = arrayList;
        this.m0 = ne2Var;
        this.n0 = mg5Var;
        u51 u51Var = new u51((Context) launchActivity, (byte) 2);
        this.o0 = u51Var;
        ff0 ff0Var = new ff0(false);
        ff0Var.a(-1);
        u51Var.setImageDrawable(ff0Var);
        u51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        u51Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        u51Var.setBackground(aje.d0(ro2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, ro2.p(-16777216, yv7.y1)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, nqh.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, ro2.p(-16777216, yv7.y1)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, nqh.e(yv7.p2, -1, 5));
        addView(u51Var, nqh.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        u51Var.setOnClickListener(new View.OnClickListener() { // from class: bi5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = objArr;
                we5 we5Var2 = we5Var;
                switch (b2) {
                    case 0:
                        we5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (we5Var2.b) {
                            boolean z = !we5Var2.f;
                            we5Var2.f = z;
                            we5Var2.g0.a(z, true);
                            we5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        c7 c7Var = new c7((byte) 3, launchActivity, we5Var);
        this.p0 = c7Var;
        int M = nm.M(20.0f);
        int p = ro2.p(-1, 100);
        wu9 h0 = aje.h0(M, M, M, M, 0, p, p);
        t91 t91Var = new t91((Object) we5Var, (Context) launchActivity, (Object) h0, (byte) 8);
        this.j0 = t91Var;
        t91Var.setOnClickListener(new View.OnClickListener() { // from class: bi5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b2 = b;
                we5 we5Var2 = we5Var;
                switch (b2) {
                    case 0:
                        we5Var2.U0.onBackPressed();
                        break;
                    default:
                        if (we5Var2.b) {
                            boolean z = !we5Var2.f;
                            we5Var2.f = z;
                            we5Var2.g0.a(z, true);
                            we5Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        h0.setCallback(t91Var);
        addView(t91Var);
        z53 z53Var = new z53(launchActivity, R.drawable.msg_pin_filled);
        this.g0 = z53Var;
        float f = -nm.M(1.0f);
        float M2 = nm.M(2.0f);
        float M3 = nm.M(1.0f);
        z53Var.i = f;
        z53Var.j = M2;
        z53Var.k = M3;
        z53Var.invalidateSelf();
        c7Var.setImageDrawable(z53Var);
        c7Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        addView(c7Var, nqh.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.o());
        textView.setText(ki6.M0(2131752542, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(nm.o());
        textView2.setText(ki6.M0(2131752541, null));
        addView(textView, nqh.e(-2, -2, 51));
        addView(textView2, nqh.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(ki6.M0(2131754803, null));
        int M4 = nm.M(4.0f);
        imageView.setPadding(M4, M4, M4, M4);
        imageView.setBackground(aje.d0(ro2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new uh3(we5Var, mg5Var, (byte) 28));
        addView(imageView, nqh.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        u6a u6aVar = new u6a(we5Var, launchActivity, aje.Z(nm.M(18.0f), ro2.p(aje.v0(null, aje.ch, false), yv7.h3)), (byte) 21);
        this.M = u6aVar;
        ie0 ie0Var = new ie0(launchActivity, true);
        this.N = ie0Var;
        ie0Var.setStyle(10);
        u6aVar.setClipChildren(false);
        u6aVar.setClipToPadding(false);
        u6aVar.addView(ie0Var, nqh.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        u6aVar.addView(textView3, nqh.e(-2, -2, 16));
        addView(u6aVar, nqh.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new nt1(we5Var, launchActivity, (byte) 3);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(nm.M(10.0f));
            addView(this.O0[i], nqh.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(mg5.u5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            mg5 mg5Var = ((we5) this).U0;
            if (mg5Var.S3 != null) {
                mg5Var.n5.a(!r1.c0, true);
            }
            qu3 qu3Var = this.l0;
            if (!z || !this.b) {
                this.k0 = false;
                nm.r(qu3Var);
            } else if (!this.k0) {
                this.k0 = true;
                nm.i3(qu3Var, 3000L);
            }
            lh5 lh5Var = this.H;
            if (lh5Var != null) {
                lh5Var.requestLayout();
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
            ofFloat.addUpdateListener(new ci5(this, b));
            this.N0.addListener(new ei5(this, b2));
            ValueAnimator valueAnimator = this.N0;
            h63 h63Var = h63.f;
            valueAnimator.setInterpolator(h63Var);
            this.N0.setDuration(z ? 350L : 200L);
            this.N0.setInterpolator(h63Var);
            lh5 lh5Var = this.H;
            if (lh5Var != null) {
                hh5 hh5Var = lh5Var.a;
                ValueAnimator valueAnimator2 = this.N0;
                if (hh5Var.I) {
                    hh5Var.K.add(valueAnimator2);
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
        lh5 lh5Var = this.H;
        if (lh5Var != null) {
            if (lh5Var.r0 || lh5Var.s0 != 0.0f) {
                lh5Var.r0 = false;
                lh5Var.s0 = 0.0f;
                lh5Var.a.invalidate();
                lh5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lh5 lh5Var;
        lh5 lh5Var2;
        lh5 lh5Var3;
        UndoView[] undoViewArr;
        if (mg5.u5) {
            this.W = true;
            super.dispatchDraw(canvas);
            this.W = false;
        }
        this.a0 = true;
        super.dispatchDraw(canvas);
        this.a0 = false;
        if (this.I != null || this.H != null) {
            qx qxVar = this.J;
            float y = qxVar.getY() - getTop();
            float measuredHeight = (qxVar.getMeasuredHeight() + y) - qxVar.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = mg5.u5;
            if (!z && (lh5Var = this.H) != null && !lh5Var.S && lh5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            lh5 lh5Var4 = this.I;
            if (lh5Var4 != null && lh5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            lh5 lh5Var5 = this.H;
            if (lh5Var5 != null && lh5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = nm.P;
                    rectF.set(this.H.getX(), this.H.getY(), this.H.getX() + this.H.getMeasuredWidth(), this.H.getY() + this.H.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.H.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.K0 || this.N0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((mg5.t5 || mg5.u5) ? 0 : nm.M(90.0f)));
                }
                canvas.translate(this.H.getX(), this.H.getY());
                lh5 lh5Var6 = this.H;
                float f3 = this.M0;
                if (lh5Var6.r0 != z2 || lh5Var6.s0 != f3) {
                    lh5Var6.r0 = z2;
                    lh5Var6.s0 = f3;
                    lh5Var6.a.invalidate();
                    lh5Var6.invalidate();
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
                float f4 = mg5.t5 ? 0.0f : (1.0f - this.d0) * (-nm.M(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (mg5.t5 ? 0 : nm.M(90.0f))) + f4) - nm.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i].getX() - nm.M(8.0f), undoViewArr2[i].getY() - nm.M(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - nm.M(8.0f), ((undoViewArr2[i].getY() - (mg5.t5 ? 0 : nm.M(90.0f))) + f4) - nm.M(26.0f));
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
        if (valueAnimator == null || (lh5Var2 = this.I) == null || (lh5Var3 = this.H) == null) {
            lh5 lh5Var7 = this.H;
            float f6 = 255.0f * f5;
            if (lh5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - lh5Var7.d0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = lh5Var2.c0;
            boolean z4 = lh5Var3.c0;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - lh5Var3.getAlpha() : lh5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.o0.setAlpha(f5);
        ne2 ne2Var = this.m0;
        c7 c7Var = this.p0;
        ImageView imageView = this.w;
        if (ne2Var == null || !ne2Var.b.rtmp_stream) {
            c7Var.setAlpha(f5);
            c7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (mg5.t5) {
                imageView.setTranslationX((1.0f - this.d0) * (-nm.M(72.0f)));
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
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - nm.M(1.0f);
        z53 z53Var = this.g0;
        float f7 = z53Var.g;
        float z5 = (rh4.z(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - nm.M(21.0f)) - (mg5.u5 ? nm.M(328.0f) : mg5.t5 ? nm.M(180.0f) : 0);
        textView.setTranslationX(z5);
        textView2.setTranslationX(z5);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        t91 t91Var = this.j0;
        t91Var.setTranslationX(z5 - nm.M(36.0f));
        t91Var.setTranslationY((a.getCurrentActionBarHeight() - t91Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(z5 - nm.M(44.0f));
        textView.setAlpha((1.0f - z53Var.g) * f5);
        textView2.setAlpha(z53Var.g * f5);
        t91Var.setAlpha(f5);
        float f8 = this.S;
        u6a u6aVar = this.M;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.S = f9;
            if (f9 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            u6aVar.invalidate();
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
        if (mg5.t5) {
            u6aVar.setTranslationY(nm.M(16.0f));
        } else {
            u6aVar.setTranslationY((nm.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + nm.M(8.0f));
        }
        u6aVar.setAlpha(this.R * this.c);
        u6aVar.setScaleX((this.R * 0.5f) + 0.5f);
        u6aVar.setScaleY((this.R * 0.5f) + 0.5f);
        if (mg5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        ov ovVar = this.K;
        if (ovVar.getVisibility() == 0) {
            for (int i3 = 0; i3 < ovVar.getChildCount(); i3++) {
                qg5 qg5Var = (qg5) ovVar.getChildAt(i3);
                if (qg5Var.getVisibility() == 0 && qg5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(ovVar.getX() + qg5Var.getX(), ovVar.getY() + qg5Var.getY());
                    canvas.scale(qg5Var.getScaleX(), qg5Var.getScaleY(), qg5Var.getMeasuredWidth() / 2.0f, qg5Var.getMeasuredHeight() / 2.0f);
                    qg5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.a0;
        qx qxVar = this.J;
        if (!z) {
            UndoView[] undoViewArr = this.O0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof lh5) {
                    lh5 lh5Var = (lh5) view;
                    if (lh5Var != this.H && lh5Var != this.I && !this.b0 && !lh5Var.B0) {
                        if (lh5Var.c == null) {
                            if (!mg5.u5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = qxVar.getY() - getTop();
                        float measuredHeight = (qxVar.getMeasuredHeight() + y) - qxVar.getTranslationY();
                        float f = this.c;
                        if (lh5Var.d == null) {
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
        } else if ((view instanceof lh5) && ((lh5) view).B0) {
            float y2 = qxVar.getY() - getTop();
            float measuredHeight2 = (qxVar.getMeasuredHeight() + y2) - qxVar.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(lh5 lh5Var) {
        this.L.remove(lh5Var);
        long G1 = xa7.G1(lh5Var.x.a.peer);
        this.x.put(G1, r2.get(G1, 0) - 1);
    }

    public final void f() {
        fi5 fi5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            fi5Var = this;
            ofFloat.addUpdateListener(new dy4(fi5Var, this.C0, this.v0, this.w0, (byte) 1));
            fi5Var.F0.addListener(new ei5(fi5Var, (byte) 2));
            fi5Var.F0.setDuration(350L);
            fi5Var.F0.setInterpolator(h63.f);
            fi5Var.F0.start();
            fi5Var.h = System.currentTimeMillis();
        } else {
            fi5Var = this;
        }
        fi5Var.E0 = false;
        fi5Var.x0 = false;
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
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(oe2 oe2Var) {
        long G1;
        lh5 lh5Var;
        lh5 lh5Var2;
        hh5 hh5Var;
        sg5 sg5Var;
        qg5 qg5Var;
        sg5 sg5Var2;
        oe2 oe2Var2;
        oe2 oe2Var3 = this.e;
        if (oe2Var == null) {
            if (oe2Var3 == null) {
                return;
            } else {
                G1 = 0;
            }
        } else if (oe2Var.equals(oe2Var3)) {
            return;
        } else {
            G1 = xa7.G1(oe2Var.a.peer);
        }
        lh5 lh5Var3 = this.H;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (lh5Var3 != null) {
            ArrayList arrayList = lh5Var3.p0;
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
        if (sharedInstance != null && (oe2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(oe2Var2.a, false, oe2Var2.b);
        }
        this.e = oe2Var;
        byte b = 1;
        if (sharedInstance != null && oe2Var != null) {
            sharedInstance.requestFullScreen(oe2Var.a, true, oe2Var.b);
        }
        this.d = G1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        u51 u51Var = this.o0;
        mg5 mg5Var = this.n0;
        if (oe2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                lh5 lh5Var4 = this.H;
                if (lh5Var4.c != null || lh5Var4.d != null || lh5Var4.e != null) {
                    oe2 oe2Var4 = lh5Var4.x;
                    if (ne2.E(oe2Var4.a, oe2Var4.b, this.m0)) {
                        this.H.h(false, true);
                    }
                }
                this.H.b(true);
                sg5 sg5Var3 = this.H.c;
                if (sg5Var3 != null) {
                    sg5Var3.setRenderer(null);
                }
                qg5 qg5Var2 = this.H.d;
                if (qg5Var2 != null) {
                    qg5Var2.setRenderer(null);
                }
                sg5 sg5Var4 = this.H.e;
                if (sg5Var4 != null) {
                    sg5Var4.setRenderer(null);
                }
                lh5 lh5Var5 = this.H;
                lh5Var5.animate().alpha(0.0f).setListener(new di5(this, lh5Var5, b2)).setDuration(350L).start();
            }
            u51Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.L;
                if (i2 >= arrayList2.size()) {
                    lh5Var = null;
                    break;
                } else {
                    if (((lh5) arrayList2.get(i2)).x.equals(oe2Var)) {
                        lh5Var = (lh5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            z53 z53Var = this.g0;
            if (lh5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    z53Var.a(false, false);
                    this.H.b(false);
                    lh5Var.b(false);
                    if (!this.Q0) {
                        lh5 lh5Var6 = this.H;
                        if (lh5Var6.c != null || lh5Var6.d != null || lh5Var6.e != null) {
                            lh5Var2 = new lh5(this, this.m0, mg5Var);
                            lh5 lh5Var7 = this.H;
                            sg5 sg5Var5 = lh5Var7.c;
                            qg5 qg5Var3 = lh5Var7.d;
                            sg5 sg5Var6 = lh5Var7.e;
                            lh5Var2.c = sg5Var5;
                            lh5Var2.d = qg5Var3;
                            lh5Var2.e = sg5Var6;
                            lh5Var2.g(this.b, false);
                            lh5Var2.j(false);
                            sg5 sg5Var7 = this.H.c;
                            if (sg5Var7 != null) {
                                sg5Var7.setRenderer(lh5Var2);
                            }
                            qg5 qg5Var4 = this.H.d;
                            if (qg5Var4 != null) {
                                qg5Var4.setRenderer(lh5Var2);
                            }
                            sg5 sg5Var8 = this.H.e;
                            if (sg5Var8 != null) {
                                sg5Var8.setRenderer(lh5Var2);
                            }
                            lh5 lh5Var8 = new lh5(this, this.m0, mg5Var);
                            lh5Var8.x = lh5Var.x;
                            sg5 sg5Var9 = lh5Var.c;
                            qg5 qg5Var5 = lh5Var.d;
                            sg5 sg5Var10 = lh5Var.e;
                            lh5Var8.c = sg5Var9;
                            lh5Var8.d = qg5Var5;
                            lh5Var8.e = sg5Var10;
                            lh5Var8.g(this.b, false);
                            lh5Var8.j(false);
                            hh5Var = lh5Var8.a;
                            hh5Var.d.setAlpha(1.0f);
                            hh5Var.e.setAlpha(1.0f);
                            sg5Var = lh5Var.c;
                            if (sg5Var != null) {
                                sg5Var.setRenderer(lh5Var8);
                            }
                            qg5Var = lh5Var.d;
                            if (qg5Var != null) {
                                qg5Var.setRenderer(lh5Var8);
                            }
                            sg5Var2 = lh5Var.e;
                            if (sg5Var2 != null) {
                                sg5Var2.setRenderer(lh5Var8);
                            }
                            lh5Var8.I = true;
                            lh5Var8.setAlpha(0.0f);
                            this.I = this.H;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(lh5Var8, (Property<lh5, Float>) property, 0.0f, 1.0f);
                            this.R0 = ofFloat;
                            ofFloat.addListener(new i8(this, lh5Var8, lh5Var, (byte) 8));
                            if (lh5Var2 != null) {
                                lh5Var2.setAlpha(0.0f);
                                lh5Var2.setScaleX(0.5f);
                                lh5Var2.setScaleY(0.5f);
                                lh5Var2.I = true;
                            }
                            rj4 rj4Var = new rj4((Object) this, (Object) lh5Var, (Object) lh5Var2, (byte) 22);
                            if (hh5Var.d.c.S) {
                                nm.i3(rj4Var, 250L);
                                lh5Var8.p0.add(rj4Var);
                            } else {
                                rj4Var.run();
                            }
                            d();
                            this.H = lh5Var8;
                            lh5Var8.h(true, false);
                            j();
                        }
                    }
                    lh5Var2 = null;
                    lh5 lh5Var82 = new lh5(this, this.m0, mg5Var);
                    lh5Var82.x = lh5Var.x;
                    sg5 sg5Var92 = lh5Var.c;
                    qg5 qg5Var52 = lh5Var.d;
                    sg5 sg5Var102 = lh5Var.e;
                    lh5Var82.c = sg5Var92;
                    lh5Var82.d = qg5Var52;
                    lh5Var82.e = sg5Var102;
                    lh5Var82.g(this.b, false);
                    lh5Var82.j(false);
                    hh5Var = lh5Var82.a;
                    hh5Var.d.setAlpha(1.0f);
                    hh5Var.e.setAlpha(1.0f);
                    sg5Var = lh5Var.c;
                    if (sg5Var != null) {
                    }
                    qg5Var = lh5Var.d;
                    if (qg5Var != null) {
                    }
                    sg5Var2 = lh5Var.e;
                    if (sg5Var2 != null) {
                    }
                    lh5Var82.I = true;
                    lh5Var82.setAlpha(0.0f);
                    this.I = this.H;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(lh5Var82, (Property<lh5, Float>) property, 0.0f, 1.0f);
                    this.R0 = ofFloat2;
                    ofFloat2.addListener(new i8(this, lh5Var82, lh5Var, (byte) 8));
                    if (lh5Var2 != null) {
                    }
                    rj4 rj4Var2 = new rj4((Object) this, (Object) lh5Var, (Object) lh5Var2, (byte) 22);
                    if (hh5Var.d.c.S) {
                    }
                    d();
                    this.H = lh5Var82;
                    lh5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.H = lh5Var;
                    lh5Var.h(true, true);
                    invalidate();
                    z53Var.a(this.f, false);
                }
            } else if (this.b) {
                lh5 lh5Var9 = this.H;
                if (lh5Var9.c == null) {
                    if (!((lh5Var9.d != null) | (lh5Var9.e != null))) {
                        lh5Var9.b(true);
                        lh5 lh5Var10 = new lh5(this, this.m0, mg5Var);
                        lh5Var10.x = oe2Var;
                        lh5Var10.g(this.b, false);
                        lh5Var10.h(true, false);
                        lh5Var10.I = true;
                        lh5Var10.setAlpha(0.0f);
                        this.I = this.H;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.R0 = ofFloat3;
                        ofFloat3.addUpdateListener(new rl(this, lh5Var10, (byte) 19));
                        this.R0.addListener(new di5(this, lh5Var10, objArr2 == true ? 1 : 0));
                        this.R0.start();
                        d();
                        this.H = lh5Var10;
                        lh5Var10.h(true, false);
                        this.H.j(false);
                        j();
                    }
                }
                lh5Var9.b(false);
                lh5 lh5Var11 = new lh5(this, this.m0, mg5Var);
                lh5 lh5Var12 = this.H;
                sg5 sg5Var11 = lh5Var12.c;
                qg5 qg5Var6 = lh5Var12.d;
                sg5 sg5Var12 = lh5Var12.e;
                lh5Var11.c = sg5Var11;
                lh5Var11.d = qg5Var6;
                lh5Var11.e = sg5Var12;
                lh5Var11.g(this.b, false);
                lh5Var11.j(false);
                sg5 sg5Var13 = this.H.c;
                if (sg5Var13 != null) {
                    sg5Var13.setRenderer(lh5Var11);
                }
                qg5 qg5Var7 = this.H.d;
                if (qg5Var7 != null) {
                    qg5Var7.setRenderer(lh5Var11);
                }
                sg5 sg5Var14 = this.H.e;
                if (sg5Var14 != null) {
                    sg5Var14.setRenderer(lh5Var11);
                }
                lh5Var11.setAlpha(0.0f);
                lh5Var11.setScaleX(0.5f);
                lh5Var11.setScaleY(0.5f);
                lh5Var11.I = true;
                va5 va5Var = new va5(this, lh5Var11, (byte) 7);
                if (lh5Var11.a.d.c.S) {
                    va5Var.run();
                } else {
                    nm.i3(va5Var, 250L);
                    lh5Var11.p0.add(va5Var);
                }
                lh5 lh5Var102 = new lh5(this, this.m0, mg5Var);
                lh5Var102.x = oe2Var;
                lh5Var102.g(this.b, false);
                lh5Var102.h(true, false);
                lh5Var102.I = true;
                lh5Var102.setAlpha(0.0f);
                this.I = this.H;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.R0 = ofFloat32;
                ofFloat32.addUpdateListener(new rl(this, lh5Var102, (byte) 19));
                this.R0.addListener(new di5(this, lh5Var102, objArr2 == true ? 1 : 0));
                this.R0.start();
                d();
                this.H = lh5Var102;
                lh5Var102.h(true, false);
                this.H.j(false);
                j();
            } else {
                this.b = true;
                d();
                lh5 lh5Var13 = new lh5(this, this.m0, mg5Var);
                this.H = lh5Var13;
                lh5Var13.x = oe2Var;
                lh5Var13.g(this.b, false);
                this.H.h(true, false);
                this.H.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.H, (Property<lh5, Float>) property, 0.0f, 1.0f);
                this.R0 = ofFloat4;
                ofFloat4.addListener(new ei5(this, objArr == true ? 1 : 0));
                this.R0.start();
                invalidate();
                z53Var.a(this.f, false);
            }
            u51Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                u51Var.setVisibility(0);
                this.p0.setVisibility(0);
                this.i0.setVisibility(0);
                this.j0.setVisibility(0);
            } else {
                setUiVisible(true);
                if (this.k0) {
                    this.k0 = false;
                    nm.r(this.l0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new ci5(this, b));
            lh5 lh5Var14 = this.H;
            lh5Var14.r = true;
            int i3 = mg5Var.a;
            this.P0 = this.K0;
            this.y.d();
            this.r.addListener(new di5(this, lh5Var14, b));
            this.r.setInterpolator(h63.f);
            this.r.setDuration(350L);
            hh5 hh5Var2 = this.H.a;
            ValueAnimator valueAnimator4 = this.r;
            if (hh5Var2.I) {
                hh5Var2.K.add(valueAnimator4);
            } else {
                valueAnimator4.start();
            }
        }
        b(this.e == null);
    }

    public final void i(d1c d1cVar, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i >= arrayList.size()) {
                return;
            }
            if (xa7.G1(((lh5) arrayList.get(i)).x.a.peer) == xa7.G1(d1cVar.peer)) {
                ((lh5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = mg5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = nm.M(328.0f);
        } else if (mg5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = nm.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.r0.setVisibility((!mg5.t5 || mg5.u5) ? 8 : 0);
        t91 t91Var = this.j0;
        t91Var.getLayoutParams().height = nm.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        t91Var.getLayoutParams().width = nm.M(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.M.getLayoutParams()).rightMargin = mg5.t5 ? nm.M(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.O0[i3].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams.rightMargin = nm.M(344.0f);
            } else {
                marginLayoutParams.rightMargin = mg5.t5 ? nm.M(180.0f) : 0;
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
        mg5 mg5Var = this.n0;
        if ((z2 || this.K0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.L0 = false;
            if (this.K0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.M0) <= nm.M(120.0f)) {
                    b(false);
                } else {
                    mg5Var.R0(null);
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
        lh5 lh5Var = this.H;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        vy0 vy0Var = lh5Var.R;
        Rect rect = lh5Var.C0;
        vy0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.K0) {
                RectF rectF = nm.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.H.getMeasuredWidth() + ((mg5.t5 && this.c0) ? -nm.M(90.0f) : 0), this.H.getMeasuredHeight() + ((mg5.t5 || !this.c0) ? 0 : -nm.M(90.0f)));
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
                    RectF rectF2 = nm.P;
                    u6a u6aVar = this.M;
                    rectF2.set(u6aVar.getX(), u6aVar.getY(), u6aVar.getX() + u6aVar.getWidth(), u6aVar.getY() + u6aVar.getHeight());
                    if (this.m0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.m0.f.size(); i++) {
                            if (this.Q == xa7.G1(((oe2) this.m0.f.get(i)).a.peer)) {
                                mg5Var.R0((oe2) this.m0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            mg5Var.R0(new oe2((d1c) this.m0.d.f(this.Q), false));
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
                        ijf ijfVar = this.H.a.d;
                        RectF rectF3 = nm.P;
                        rectF3.set(ijfVar.getX(), ijfVar.getY(), ijfVar.getX() + ijfVar.getMeasuredWidth(), ijfVar.getY() + ijfVar.getMeasuredHeight());
                        rectF3.inset(((ijfVar.getMeasuredHeight() * this.H.a.a0) - ijfVar.getMeasuredHeight()) / 2.0f, ((ijfVar.getMeasuredWidth() * this.H.a.a0) - ijfVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = mg5.t5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.H.getMeasuredWidth() - nm.M(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.H.getMeasuredHeight() - nm.M(90.0f));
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

    public void setGroupCall(ne2 ne2Var) {
        this.m0 = ne2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            u51 u51Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u51Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? nm.M(328.0f) : 0;
            layoutParams.bottomMargin = z ? -nm.M(8.0f) : 0;
            if (this.Q0) {
                u51Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            ff0 ff0Var = new ff0(false);
            ff0Var.a(-1);
            u51Var.setImageDrawable(ff0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            lh5 lh5Var = this.H;
            if (lh5Var != null) {
                lh5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        ie0 ie0Var;
        boolean z2;
        int i;
        long j;
        tub O0;
        qzc qzcVar;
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
                r45 r45Var = new r45(this, (byte) 18);
                this.T0 = r45Var;
                nm.i3(r45Var, (System.currentTimeMillis() - this.S0) + 50);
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
            ie0Var = this.N;
            if (i3 >= m) {
                break;
            }
            d1c d1cVar = (d1c) this.m0.P.f(this.m0.P.j(i3));
            if (d1cVar.self || d1cVar.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (xa7.G1(this.e.a.peer) == xa7.G1(d1cVar.peer)) {
                    i = i3;
                } else {
                    long G1 = xa7.G1(d1cVar.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - d1cVar.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.Q = xa7.G1(d1cVar.peer);
                        }
                        if (i4 < 3) {
                            if (G1 > 0) {
                                qzcVar = gj7.w1(i2).b2(Long.valueOf(G1));
                                O0 = null;
                            } else {
                                O0 = gj7.w1(i2).O0(Long.valueOf(G1));
                                qzcVar = null;
                            }
                            if (qzcVar != null || O0 != null) {
                                ie0Var.b(i4, i2, d1cVar);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (qzcVar != null) {
                                    spannableStringBuilder.append(n6f.k(qzcVar, true), new a3f(nm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(O0.title, new a3f(nm.o()), 0);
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
                u6a u6aVar = this.M;
                this.T = u6aVar.getLeft();
                this.V = u6aVar.getRight();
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
        String J0 = ki6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? nm.M(40.0f) : i4 == 2 ? nm.M(64.0f) : nm.M(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = nm.M(16.0f);
        this.P = z3;
        invalidate();
        while (i4 < 3) {
            ie0Var.b(i4, i2, null);
            i4++;
        }
        ie0Var.a(z2);
    }
}
