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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class gd5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public ec5 E;
    public boolean E0;
    public ec5 F;
    public float F0;
    public final la5 G;
    public float G0;
    public final u85 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final su J;
    public float J0;
    public final jd0 K;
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
    public na5 Q0;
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
    public final j53 d0;
    public ce2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final b91 g0;
    public long h;
    public boolean h0;
    public final e14 i0;
    public be2 j0;
    public final db5 k0;
    public final d51 l0;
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
    public final qo y;
    public int y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public gd5(LaunchActivity launchActivity, la5 la5Var, u85 u85Var, ArrayList arrayList, be2 be2Var, db5 db5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new qo((int[]) null);
        this.P = 1.0f;
        final byte b = 1;
        this.W = true;
        final y85 y85Var = (y85) this;
        this.i0 = new e14(y85Var, (byte) 13);
        this.z0 = 1.0f;
        byte b2 = 2;
        this.L0 = new UndoView[2];
        this.G = la5Var;
        this.H = u85Var;
        this.I = arrayList;
        this.j0 = be2Var;
        this.k0 = db5Var;
        d51 d51Var = new d51(launchActivity, b2);
        this.l0 = d51Var;
        ge0 ge0Var = new ge0(false);
        ge0Var.a(-1);
        d51Var.setImageDrawable(ge0Var);
        d51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        d51Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        d51Var.setBackground(brb.f0(co2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, co2.p(-16777216, op7.y1)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, dve.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, co2.p(-16777216, op7.y1)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, dve.e(op7.p2, -1, 5));
        addView(d51Var, dve.e(56, -1, 51));
        final Object[] objArr = 0 == true ? 1 : 0;
        d51Var.setOnClickListener(new View.OnClickListener() { // from class: cd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = objArr;
                y85 y85Var2 = y85Var;
                switch (b3) {
                    case 0:
                        y85Var2.R0.onBackPressed();
                        break;
                    default:
                        if (y85Var2.b) {
                            boolean z = !y85Var2.f;
                            y85Var2.f = z;
                            y85Var2.d0.a(z, true);
                            y85Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        c7 c7Var = new c7(b2, launchActivity, y85Var);
        this.m0 = c7Var;
        int L = hm.L(20.0f);
        int p = co2.p(-1, 100);
        hg0 i0 = brb.i0(L, L, L, L, 0, p, p);
        b91 b91Var = new b91((Object) y85Var, (Context) launchActivity, (Object) i0, (byte) 9);
        this.g0 = b91Var;
        b91Var.setOnClickListener(new View.OnClickListener() { // from class: cd5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                y85 y85Var2 = y85Var;
                switch (b3) {
                    case 0:
                        y85Var2.R0.onBackPressed();
                        break;
                    default:
                        if (y85Var2.b) {
                            boolean z = !y85Var2.f;
                            y85Var2.f = z;
                            y85Var2.d0.a(z, true);
                            y85Var2.requestLayout();
                            break;
                        }
                        break;
                }
            }
        });
        i0.setCallback(b91Var);
        addView(b91Var);
        j53 j53Var = new j53(launchActivity, R.drawable.msg_pin_filled, -1);
        this.d0 = j53Var;
        float f = -hm.L(1.0f);
        float L2 = hm.L(2.0f);
        float L3 = hm.L(1.0f);
        j53Var.i = f;
        j53Var.j = L2;
        j53Var.k = L3;
        j53Var.invalidateSelf();
        c7Var.setImageDrawable(j53Var);
        c7Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        addView(c7Var, dve.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hm.o());
        textView.setText(nd6.M0(2131752548, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(hm.o());
        textView2.setText(nd6.M0(2131752547, null));
        addView(textView, dve.e(-2, -2, 51));
        addView(textView2, dve.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(R.drawable.ic_goinline);
        imageView.setContentDescription(nd6.M0(2131754803, null));
        int L4 = hm.L(4.0f);
        imageView.setPadding(L4, L4, L4, L4);
        imageView.setBackground(brb.f0(co2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new sf3(y85Var, db5Var, (byte) 25));
        addView(imageView, dve.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        su suVar = new su(y85Var, launchActivity, brb.b0(hm.L(18.0f), co2.p(brb.w0(null, brb.kh, false), op7.h3)), (byte) 18);
        this.J = suVar;
        jd0 jd0Var = new jd0(launchActivity, true);
        this.K = jd0Var;
        jd0Var.setStyle(10);
        suVar.setClipChildren(false);
        suVar.setClipToPadding(false);
        suVar.addView(jd0Var, dve.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        suVar.addView(textView3, dve.e(-2, -2, 16));
        addView(suVar, dve.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new lt1(y85Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(hm.L(10.0f));
            addView(this.L0[i], dve.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(db5.v5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            db5 db5Var = ((y85) this).R0;
            if (db5Var.T3 != null) {
                db5Var.o5.a(!r1.W, true);
            }
            e14 e14Var = this.i0;
            if (!z || !this.b) {
                this.h0 = false;
                hm.r(e14Var);
            } else if (!this.h0) {
                this.h0 = true;
                hm.d3(e14Var, 3000L);
            }
            ec5 ec5Var = this.E;
            if (ec5Var != null) {
                ec5Var.requestLayout();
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
            ofFloat.addUpdateListener(new dd5(this, b));
            this.K0.addListener(new fd5(this, b2));
            ValueAnimator valueAnimator = this.K0;
            r53 r53Var = r53.f;
            valueAnimator.setInterpolator(r53Var);
            this.K0.setDuration(z ? 350L : 200L);
            this.K0.setInterpolator(r53Var);
            ec5 ec5Var = this.E;
            if (ec5Var != null) {
                ac5 ac5Var = ec5Var.a;
                ValueAnimator valueAnimator2 = this.K0;
                if (ac5Var.F) {
                    ac5Var.H.add(valueAnimator2);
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
        ec5 ec5Var = this.E;
        if (ec5Var != null) {
            if (ec5Var.o0 || ec5Var.p0 != 0.0f) {
                ec5Var.o0 = false;
                ec5Var.p0 = 0.0f;
                ec5Var.a.invalidate();
                ec5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ec5 ec5Var;
        ec5 ec5Var2;
        ec5 ec5Var3;
        UndoView[] undoViewArr;
        if (db5.v5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            la5 la5Var = this.G;
            float y = la5Var.getY() - getTop();
            float measuredHeight = (la5Var.getMeasuredHeight() + y) - la5Var.getTranslationY();
            float f = this.c;
            canvas.save();
            boolean z = db5.v5;
            if (!z && (ec5Var = this.E) != null && !ec5Var.P && ec5Var.c != null) {
                float f2 = 1.0f - f;
                canvas.clipRect(0.0f, y * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            } else if (z) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            ec5 ec5Var4 = this.F;
            if (ec5Var4 != null && ec5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            ec5 ec5Var5 = this.E;
            if (ec5Var5 != null && ec5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = hm.P;
                    rectF.set(this.E.getX(), this.E.getY(), this.E.getX() + this.E.getMeasuredWidth(), this.E.getY() + this.E.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.E.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                boolean z2 = this.H0 || this.K0 != null;
                if (z2) {
                    canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - ((db5.u5 || db5.v5) ? 0 : hm.L(90.0f)));
                }
                canvas.translate(this.E.getX(), this.E.getY());
                ec5 ec5Var6 = this.E;
                float f3 = this.J0;
                if (ec5Var6.o0 != z2 || ec5Var6.p0 != f3) {
                    ec5Var6.o0 = z2;
                    ec5Var6.p0 = f3;
                    ec5Var6.a.invalidate();
                    ec5Var6.invalidate();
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
                float f4 = db5.u5 ? 0.0f : (1.0f - this.a0) * (-hm.L(90.0f));
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), ((getMeasuredHeight() - (db5.u5 ? 0 : hm.L(90.0f))) + f4) - hm.L(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i].getX() - hm.L(8.0f), undoViewArr2[i].getY() - hm.L(8.0f));
                } else {
                    canvas.translate(undoViewArr2[i].getX() - hm.L(8.0f), ((undoViewArr2[i].getY() - (db5.u5 ? 0 : hm.L(90.0f))) + f4) - hm.L(26.0f));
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
        if (valueAnimator == null || (ec5Var2 = this.F) == null || (ec5Var3 = this.E) == null) {
            ec5 ec5Var7 = this.E;
            float f6 = 255.0f * f5;
            if (ec5Var7 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - ec5Var7.a0) * f6));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f6));
            } else {
                int i2 = (int) f6;
                gradientDrawable.setAlpha(i2);
                gradientDrawable2.setAlpha(i2);
            }
        } else {
            boolean z3 = ec5Var2.W;
            boolean z4 = ec5Var3.W;
            int alpha = (int) ((z3 != z4 ? (!z4 ? 1.0f - ec5Var3.getAlpha() : ec5Var3.getAlpha()) * f5 : !z4 ? 0.0f : f5) * 255.0f);
            gradientDrawable.setAlpha(alpha);
            gradientDrawable2.setAlpha(alpha);
        }
        this.l0.setAlpha(f5);
        be2 be2Var = this.j0;
        c7 c7Var = this.m0;
        ImageView imageView = this.w;
        if (be2Var == null || !be2Var.b.rtmp_stream) {
            c7Var.setAlpha(f5);
            c7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        } else {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f5);
            imageView.setVisibility(0);
            if (db5.u5) {
                imageView.setTranslationX((1.0f - this.a0) * (-hm.L(72.0f)));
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
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - hm.L(1.0f);
        j53 j53Var = this.d0;
        float f7 = j53Var.g;
        float A = (te4.A(1.0f, f7, measuredWidth2, measuredWidth4 * f7) - hm.L(21.0f)) - (db5.v5 ? hm.L(328.0f) : db5.u5 ? hm.L(180.0f) : 0);
        textView.setTranslationX(A);
        textView2.setTranslationX(A);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        b91 b91Var = this.g0;
        b91Var.setTranslationX(A - hm.L(36.0f));
        b91Var.setTranslationY((a.getCurrentActionBarHeight() - b91Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(A - hm.L(44.0f));
        textView.setAlpha((1.0f - j53Var.g) * f5);
        textView2.setAlpha(j53Var.g * f5);
        b91Var.setAlpha(f5);
        float f8 = this.P;
        su suVar = this.J;
        if (f8 != 1.0f) {
            float f9 = f8 + 0.07272727f;
            this.P = f9;
            if (f9 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            suVar.invalidate();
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
        if (db5.u5) {
            suVar.setTranslationY(hm.L(16.0f));
        } else {
            suVar.setTranslationY((hm.L(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + hm.L(8.0f));
        }
        suVar.setAlpha(this.O * this.c);
        suVar.setScaleX((this.O * 0.5f) + 0.5f);
        suVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (db5.v5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        u85 u85Var = this.H;
        if (u85Var.getVisibility() == 0) {
            for (int i3 = 0; i3 < u85Var.getChildCount(); i3++) {
                ib5 ib5Var = (ib5) u85Var.getChildAt(i3);
                if (ib5Var.getVisibility() == 0 && ib5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(u85Var.getX() + ib5Var.getX(), u85Var.getY() + ib5Var.getY());
                    canvas.scale(ib5Var.getScaleX(), ib5Var.getScaleY(), ib5Var.getMeasuredWidth() / 2.0f, ib5Var.getMeasuredHeight() / 2.0f);
                    ib5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        la5 la5Var = this.G;
        if (!z) {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof ec5) {
                    ec5 ec5Var = (ec5) view;
                    if (ec5Var != this.E && ec5Var != this.F && !this.V && !ec5Var.y0) {
                        if (ec5Var.c == null) {
                            if (!db5.v5) {
                                return super.drawChild(canvas, view, j);
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild;
                        }
                        float y = la5Var.getY() - getTop();
                        float measuredHeight = (la5Var.getMeasuredHeight() + y) - la5Var.getTranslationY();
                        float f = this.c;
                        if (ec5Var.d == null) {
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
        } else if ((view instanceof ec5) && ((ec5) view).y0) {
            float y2 = la5Var.getY() - getTop();
            float measuredHeight2 = (la5Var.getMeasuredHeight() + y2) - la5Var.getTranslationY();
            canvas.save();
            canvas.clipRect(0.0f, y2, getMeasuredWidth(), measuredHeight2);
            boolean drawChild3 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild3;
        }
        return true;
    }

    public final void e(ec5 ec5Var) {
        this.I.remove(ec5Var);
        long B1 = s67.B1(ec5Var.x.a.peer);
        this.x.put(B1, r2.get(B1, 0) - 1);
    }

    public final void f() {
        gd5 gd5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            gd5Var = this;
            ofFloat.addUpdateListener(new du4(gd5Var, this.z0, this.s0, this.t0, (byte) 1));
            gd5Var.C0.addListener(new fd5(gd5Var, (byte) 2));
            gd5Var.C0.setDuration(350L);
            gd5Var.C0.setInterpolator(r53.f);
            gd5Var.C0.start();
            gd5Var.h = System.currentTimeMillis();
        } else {
            gd5Var = this;
        }
        gd5Var.B0 = false;
        gd5Var.u0 = false;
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
    public final void h(ce2 ce2Var) {
        long B1;
        ec5 ec5Var;
        ec5 ec5Var2;
        ac5 ac5Var;
        kb5 kb5Var;
        ib5 ib5Var;
        kb5 kb5Var2;
        ce2 ce2Var2;
        ce2 ce2Var3 = this.e;
        if (ce2Var == null) {
            if (ce2Var3 == null) {
                return;
            } else {
                B1 = 0;
            }
        } else if (ce2Var.equals(ce2Var3)) {
            return;
        } else {
            B1 = s67.B1(ce2Var.a.peer);
        }
        ec5 ec5Var3 = this.E;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (ec5Var3 != null) {
            ArrayList arrayList = ec5Var3.m0;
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
        if (sharedInstance != null && (ce2Var2 = this.e) != null) {
            sharedInstance.requestFullScreen(ce2Var2.a, false, ce2Var2.b);
        }
        this.e = ce2Var;
        byte b = 1;
        if (sharedInstance != null && ce2Var != null) {
            sharedInstance.requestFullScreen(ce2Var.a, true, ce2Var.b);
        }
        this.d = B1;
        boolean z = this.b;
        this.h = System.currentTimeMillis();
        byte b2 = 2;
        d51 d51Var = this.l0;
        db5 db5Var = this.k0;
        if (ce2Var == null) {
            if (this.b) {
                ValueAnimator valueAnimator2 = this.r;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                this.b = false;
                ec5 ec5Var4 = this.E;
                if (ec5Var4.c != null || ec5Var4.d != null || ec5Var4.e != null) {
                    ce2 ce2Var4 = ec5Var4.x;
                    if (be2.E(ce2Var4.a, ce2Var4.b, this.j0)) {
                        this.E.h(false, true);
                    }
                }
                this.E.b(true);
                kb5 kb5Var3 = this.E.c;
                if (kb5Var3 != null) {
                    kb5Var3.setRenderer(null);
                }
                ib5 ib5Var2 = this.E.d;
                if (ib5Var2 != null) {
                    ib5Var2.setRenderer(null);
                }
                kb5 kb5Var4 = this.E.e;
                if (kb5Var4 != null) {
                    kb5Var4.setRenderer(null);
                }
                ec5 ec5Var5 = this.E;
                ec5Var5.animate().alpha(0.0f).setListener(new ed5(this, ec5Var5, b2)).setDuration(350L).start();
            }
            d51Var.setEnabled(false);
            this.f = false;
        } else {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.I;
                if (i2 >= arrayList2.size()) {
                    ec5Var = null;
                    break;
                } else {
                    if (((ec5) arrayList2.get(i2)).x.equals(ce2Var)) {
                        ec5Var = (ec5) arrayList2.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            Property property = View.ALPHA;
            j53 j53Var = this.d0;
            if (ec5Var != null) {
                ValueAnimator valueAnimator3 = this.r;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                if (this.b) {
                    this.f = false;
                    j53Var.a(false, false);
                    this.E.b(false);
                    ec5Var.b(false);
                    if (!this.N0) {
                        ec5 ec5Var6 = this.E;
                        if (ec5Var6.c != null || ec5Var6.d != null || ec5Var6.e != null) {
                            ec5Var2 = new ec5(this, this.j0, db5Var);
                            ec5 ec5Var7 = this.E;
                            kb5 kb5Var5 = ec5Var7.c;
                            ib5 ib5Var3 = ec5Var7.d;
                            kb5 kb5Var6 = ec5Var7.e;
                            ec5Var2.c = kb5Var5;
                            ec5Var2.d = ib5Var3;
                            ec5Var2.e = kb5Var6;
                            ec5Var2.g(this.b, false);
                            ec5Var2.j(false);
                            kb5 kb5Var7 = this.E.c;
                            if (kb5Var7 != null) {
                                kb5Var7.setRenderer(ec5Var2);
                            }
                            ib5 ib5Var4 = this.E.d;
                            if (ib5Var4 != null) {
                                ib5Var4.setRenderer(ec5Var2);
                            }
                            kb5 kb5Var8 = this.E.e;
                            if (kb5Var8 != null) {
                                kb5Var8.setRenderer(ec5Var2);
                            }
                            ec5 ec5Var8 = new ec5(this, this.j0, db5Var);
                            ec5Var8.x = ec5Var.x;
                            kb5 kb5Var9 = ec5Var.c;
                            ib5 ib5Var5 = ec5Var.d;
                            kb5 kb5Var10 = ec5Var.e;
                            ec5Var8.c = kb5Var9;
                            ec5Var8.d = ib5Var5;
                            ec5Var8.e = kb5Var10;
                            ec5Var8.g(this.b, false);
                            ec5Var8.j(false);
                            ac5Var = ec5Var8.a;
                            ac5Var.d.setAlpha(1.0f);
                            ac5Var.e.setAlpha(1.0f);
                            kb5Var = ec5Var.c;
                            if (kb5Var != null) {
                                kb5Var.setRenderer(ec5Var8);
                            }
                            ib5Var = ec5Var.d;
                            if (ib5Var != null) {
                                ib5Var.setRenderer(ec5Var8);
                            }
                            kb5Var2 = ec5Var.e;
                            if (kb5Var2 != null) {
                                kb5Var2.setRenderer(ec5Var8);
                            }
                            ec5Var8.F = true;
                            ec5Var8.setAlpha(0.0f);
                            this.F = this.E;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ec5Var8, (Property<ec5, Float>) property, 0.0f, 1.0f);
                            this.O0 = ofFloat;
                            ofFloat.addListener(new i8(this, ec5Var8, ec5Var, (byte) 7));
                            if (ec5Var2 != null) {
                                ec5Var2.setAlpha(0.0f);
                                ec5Var2.setScaleX(0.5f);
                                ec5Var2.setScaleY(0.5f);
                                ec5Var2.F = true;
                            }
                            wf4 wf4Var = new wf4((Object) this, (Object) ec5Var, (Object) ec5Var2, (byte) 23);
                            if (ac5Var.d.c.P) {
                                hm.d3(wf4Var, 250L);
                                ec5Var8.m0.add(wf4Var);
                            } else {
                                wf4Var.run();
                            }
                            d();
                            this.E = ec5Var8;
                            ec5Var8.h(true, false);
                            j();
                        }
                    }
                    ec5Var2 = null;
                    ec5 ec5Var82 = new ec5(this, this.j0, db5Var);
                    ec5Var82.x = ec5Var.x;
                    kb5 kb5Var92 = ec5Var.c;
                    ib5 ib5Var52 = ec5Var.d;
                    kb5 kb5Var102 = ec5Var.e;
                    ec5Var82.c = kb5Var92;
                    ec5Var82.d = ib5Var52;
                    ec5Var82.e = kb5Var102;
                    ec5Var82.g(this.b, false);
                    ec5Var82.j(false);
                    ac5Var = ec5Var82.a;
                    ac5Var.d.setAlpha(1.0f);
                    ac5Var.e.setAlpha(1.0f);
                    kb5Var = ec5Var.c;
                    if (kb5Var != null) {
                    }
                    ib5Var = ec5Var.d;
                    if (ib5Var != null) {
                    }
                    kb5Var2 = ec5Var.e;
                    if (kb5Var2 != null) {
                    }
                    ec5Var82.F = true;
                    ec5Var82.setAlpha(0.0f);
                    this.F = this.E;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ec5Var82, (Property<ec5, Float>) property, 0.0f, 1.0f);
                    this.O0 = ofFloat2;
                    ofFloat2.addListener(new i8(this, ec5Var82, ec5Var, (byte) 7));
                    if (ec5Var2 != null) {
                    }
                    wf4 wf4Var2 = new wf4((Object) this, (Object) ec5Var, (Object) ec5Var2, (byte) 23);
                    if (ac5Var.d.c.P) {
                    }
                    d();
                    this.E = ec5Var82;
                    ec5Var82.h(true, false);
                    j();
                } else {
                    this.b = true;
                    d();
                    this.E = ec5Var;
                    ec5Var.h(true, true);
                    invalidate();
                    j53Var.a(this.f, false);
                }
            } else if (this.b) {
                ec5 ec5Var9 = this.E;
                if (ec5Var9.c == null) {
                    if (!((ec5Var9.d != null) | (ec5Var9.e != null))) {
                        ec5Var9.b(true);
                        ec5 ec5Var10 = new ec5(this, this.j0, db5Var);
                        ec5Var10.x = ce2Var;
                        ec5Var10.g(this.b, false);
                        ec5Var10.h(true, false);
                        ec5Var10.F = true;
                        ec5Var10.setAlpha(0.0f);
                        this.F = this.E;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.O0 = ofFloat3;
                        ofFloat3.addUpdateListener(new ll(this, ec5Var10, (byte) 16));
                        this.O0.addListener(new ed5(this, ec5Var10, objArr2 == true ? 1 : 0));
                        this.O0.start();
                        d();
                        this.E = ec5Var10;
                        ec5Var10.h(true, false);
                        this.E.j(false);
                        j();
                    }
                }
                ec5Var9.b(false);
                ec5 ec5Var11 = new ec5(this, this.j0, db5Var);
                ec5 ec5Var12 = this.E;
                kb5 kb5Var11 = ec5Var12.c;
                ib5 ib5Var6 = ec5Var12.d;
                kb5 kb5Var12 = ec5Var12.e;
                ec5Var11.c = kb5Var11;
                ec5Var11.d = ib5Var6;
                ec5Var11.e = kb5Var12;
                ec5Var11.g(this.b, false);
                ec5Var11.j(false);
                kb5 kb5Var13 = this.E.c;
                if (kb5Var13 != null) {
                    kb5Var13.setRenderer(ec5Var11);
                }
                ib5 ib5Var7 = this.E.d;
                if (ib5Var7 != null) {
                    ib5Var7.setRenderer(ec5Var11);
                }
                kb5 kb5Var14 = this.E.e;
                if (kb5Var14 != null) {
                    kb5Var14.setRenderer(ec5Var11);
                }
                ec5Var11.setAlpha(0.0f);
                ec5Var11.setScaleX(0.5f);
                ec5Var11.setScaleY(0.5f);
                ec5Var11.F = true;
                vf4 vf4Var = new vf4(this, ec5Var11, (byte) 25);
                if (ec5Var11.a.d.c.P) {
                    vf4Var.run();
                } else {
                    hm.d3(vf4Var, 250L);
                    ec5Var11.m0.add(vf4Var);
                }
                ec5 ec5Var102 = new ec5(this, this.j0, db5Var);
                ec5Var102.x = ce2Var;
                ec5Var102.g(this.b, false);
                ec5Var102.h(true, false);
                ec5Var102.F = true;
                ec5Var102.setAlpha(0.0f);
                this.F = this.E;
                ValueAnimator ofFloat32 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.O0 = ofFloat32;
                ofFloat32.addUpdateListener(new ll(this, ec5Var102, (byte) 16));
                this.O0.addListener(new ed5(this, ec5Var102, objArr2 == true ? 1 : 0));
                this.O0.start();
                d();
                this.E = ec5Var102;
                ec5Var102.h(true, false);
                this.E.j(false);
                j();
            } else {
                this.b = true;
                d();
                ec5 ec5Var13 = new ec5(this, this.j0, db5Var);
                this.E = ec5Var13;
                ec5Var13.x = ce2Var;
                ec5Var13.g(this.b, false);
                this.E.h(true, false);
                this.E.h(true, false);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.E, (Property<ec5, Float>) property, 0.0f, 1.0f);
                this.O0 = ofFloat4;
                ofFloat4.addListener(new fd5(this, objArr == true ? 1 : 0));
                this.O0.start();
                invalidate();
                j53Var.a(this.f, false);
            }
            d51Var.setEnabled(true);
        }
        boolean z2 = this.b;
        if (z != z2) {
            if (z2) {
                d51Var.setVisibility(0);
                this.m0.setVisibility(0);
                this.f0.setVisibility(0);
                this.g0.setVisibility(0);
            } else {
                setUiVisible(true);
                if (this.h0) {
                    this.h0 = false;
                    hm.r(this.i0);
                }
            }
            g(true);
            ValueAnimator ofFloat5 = ValueAnimator.ofFloat(this.c, this.b ? 1.0f : 0.0f);
            this.r = ofFloat5;
            ofFloat5.addUpdateListener(new dd5(this, b));
            ec5 ec5Var14 = this.E;
            ec5Var14.r = true;
            int i3 = db5Var.a;
            this.M0 = this.H0;
            this.y.d();
            this.r.addListener(new ed5(this, ec5Var14, b));
            this.r.setInterpolator(r53.f);
            this.r.setDuration(350L);
            ac5 ac5Var2 = this.E.a;
            ValueAnimator valueAnimator4 = this.r;
            if (ac5Var2.F) {
                ac5Var2.H.add(valueAnimator4);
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
            if (s67.B1(((ec5) arrayList.get(i)).x.a.peer) == s67.B1(groupCallParticipant.peer)) {
                ((ec5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = db5.v5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = hm.L(328.0f);
        } else if (db5.u5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = hm.L(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        this.o0.setVisibility((!db5.u5 || db5.v5) ? 8 : 0);
        b91 b91Var = this.g0;
        b91Var.getLayoutParams().height = hm.L(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        b91Var.getLayoutParams().width = hm.L(46.0f) + (!this.f ? textView.getMeasuredWidth() : textView2.getMeasuredWidth());
        ((ViewGroup.MarginLayoutParams) this.J.getLayoutParams()).rightMargin = db5.u5 ? hm.L(45.0f) : 0;
        for (int i3 = 0; i3 < 2; i3++) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.L0[i3].getLayoutParams();
            if (this.N0) {
                marginLayoutParams.rightMargin = hm.L(344.0f);
            } else {
                marginLayoutParams.rightMargin = db5.u5 ? hm.L(180.0f) : 0;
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
        db5 db5Var = this.k0;
        if ((z2 || this.H0) && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            this.I0 = false;
            if (this.H0) {
                if (motionEvent.getActionMasked() != 1 || Math.abs(this.J0) <= hm.L(120.0f)) {
                    b(false);
                } else {
                    db5Var.W0(null);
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
        ec5 ec5Var = this.E;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ey0 ey0Var = ec5Var.O;
        Rect rect = ec5Var.z0;
        ey0Var.getHitRect(rect);
        if (!rect.contains((int) x, (int) y)) {
            if (motionEvent.getActionMasked() == 0 && !this.H0) {
                RectF rectF = hm.P;
                rectF.set(0.0f, a.getCurrentActionBarHeight(), this.E.getMeasuredWidth() + ((db5.u5 && this.W) ? -hm.L(90.0f) : 0), this.E.getMeasuredHeight() + ((db5.u5 || !this.W) ? 0 : -hm.L(90.0f)));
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
                    RectF rectF2 = hm.P;
                    su suVar = this.J;
                    rectF2.set(suVar.getX(), suVar.getY(), suVar.getX() + suVar.getWidth(), suVar.getY() + suVar.getHeight());
                    if (this.j0 != null && rectF2.contains(motionEvent.getX(), motionEvent.getY())) {
                        boolean z3 = false;
                        z = false;
                        for (int i = 0; i < this.j0.f.size(); i++) {
                            if (this.N == s67.B1(((ce2) this.j0.f.get(i)).a.peer)) {
                                db5Var.W0((ce2) this.j0.f.get(i));
                                z3 = true;
                                z = true;
                            }
                        }
                        if (!z3) {
                            db5Var.W0(new ce2((TLRPC.GroupCallParticipant) this.j0.d.f(this.N), false));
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
                        jpc jpcVar = this.E.a.d;
                        RectF rectF3 = hm.P;
                        rectF3.set(jpcVar.getX(), jpcVar.getY(), jpcVar.getX() + jpcVar.getMeasuredWidth(), jpcVar.getY() + jpcVar.getMeasuredHeight());
                        rectF3.inset(((jpcVar.getMeasuredHeight() * this.E.a.U) - jpcVar.getMeasuredHeight()) / 2.0f, ((jpcVar.getMeasuredWidth() * this.E.a.U) - jpcVar.getMeasuredWidth()) / 2.0f);
                        boolean z4 = db5.u5;
                        float f2 = rectF3.top;
                        if (z4) {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.right = Math.min(rectF3.right, this.E.getMeasuredWidth() - hm.L(90.0f));
                        } else {
                            rectF3.top = Math.max(f2, a.getCurrentActionBarHeight());
                            rectF3.bottom = Math.min(rectF3.bottom, this.E.getMeasuredHeight() - hm.L(90.0f));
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

    public void setGroupCall(be2 be2Var) {
        this.j0 = be2Var;
    }

    public void setIsTablet(boolean z) {
        if (this.N0 != z) {
            this.N0 = z;
            d51 d51Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d51Var.getLayoutParams();
            layoutParams.gravity = z ? 85 : 51;
            layoutParams.rightMargin = z ? hm.L(328.0f) : 0;
            layoutParams.bottomMargin = z ? -hm.L(8.0f) : 0;
            if (this.N0) {
                d51Var.setImageDrawable(getContext().getDrawable(R.drawable.msg_calls_minimize));
                return;
            }
            ge0 ge0Var = new ge0(false);
            ge0Var.a(-1);
            d51Var.setImageDrawable(ge0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            ec5 ec5Var = this.E;
            if (ec5Var != null) {
                ec5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        jd0 jd0Var;
        boolean z2;
        int i;
        long j;
        TLRPC.Chat N0;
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
                na5 na5Var = new na5(this, (byte) 7);
                this.Q0 = na5Var;
                hm.d3(na5Var, (System.currentTimeMillis() - this.P0) + 50);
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
            jd0Var = this.K;
            if (i3 >= m) {
                break;
            }
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i3));
            if (groupCallParticipant.self || groupCallParticipant.muted_by_you) {
                i = i3;
                j = j2;
            } else {
                j = j2;
                if (s67.B1(this.e.a.peer) == s67.B1(groupCallParticipant.peer)) {
                    i = i3;
                } else {
                    long B1 = s67.B1(groupCallParticipant.peer);
                    i = i3;
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                        continue;
                    } else {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.N = s67.B1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (B1 > 0) {
                                user = ye7.t1(i2).Y1(Long.valueOf(B1));
                                N0 = null;
                            } else {
                                N0 = ye7.t1(i2).N0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || N0 != null) {
                                jd0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(nec.k(user, true), new bbc(hm.o()), 0);
                                } else {
                                    spannableStringBuilder.append(N0.title, new bbc(hm.o()), 0);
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
                su suVar = this.J;
                this.Q = suVar.getLeft();
                this.S = suVar.getRight();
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
        String J0 = nd6.J0(i4, "MembersAreSpeakingToast");
        int indexOf = J0.indexOf("un1");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
        spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
        textView.setText(spannableStringBuilder2);
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i4 != 0 ? i4 == 1 ? hm.L(40.0f) : i4 == 2 ? hm.L(64.0f) : hm.L(88.0f) : 0;
        ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = hm.L(16.0f);
        this.M = z3;
        invalidate();
        while (i4 < 3) {
            jd0Var.b(i4, i2, null);
            i4++;
        }
        jd0Var.a(z2);
    }
}
