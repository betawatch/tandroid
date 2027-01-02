// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ru1 extends FrameLayout implements s84, xue {
    public static final int[] M = {R.drawable.msg_search, R.drawable.input_gift_s, R.drawable.input_message, R.drawable.msg_help, R.drawable.msg_help};
    public static final int[] N = {0};
    public static final int[] O = {1, 2, 3, 4};
    public static final RectF P = new RectF();
    public float H;
    public float I;
    public float J;
    public final Paint K;
    public int L;
    public final xy[] a;
    public final View.OnClickListener[] b;
    public final ql1[] c;
    public qu1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final ave h;
    public final bn0 n;
    public final rm0 r;
    public boolean s;
    public zm0 w;
    public final wn0 x;
    public final wn0 y;

    public ru1(Context context, ave aveVar, rm0 rm0Var, bn0 bn0Var) {
        super(context);
        this.a = new xy[5];
        this.b = new View.OnClickListener[5];
        this.c = new ql1[5];
        this.f = new HashSet();
        q33 q33Var = q33.h;
        this.x = new wn0(99, this, q33Var, 320L, false);
        this.y = new wn0(100, this, q33Var, 320L, false);
        this.K = new Paint(1);
        this.L = 0;
        this.n = bn0Var;
        this.r = rm0Var;
        this.h = aveVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        float M2 = pm.M(22.0f);
        jk jkVar = xqf.a;
        frameLayout.setOutlineProvider(new vqf(0, M2));
        addView(frameLayout, f2i.e(-1, 44, 16));
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 99) {
            invalidate();
            return;
        }
        if (i == 100) {
            a();
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            xy[] xyVarArr = this.a;
            if (i2 >= xyVarArr.length || xyVarArr[i2] == null || i3 != 1) {
                return;
            }
            b(true);
            a();
            invalidate();
        }
    }

    public final void a() {
        int[] iArr;
        float f = 0.0f;
        this.I = 0.0f;
        this.J = 0.0f;
        xy[] xyVarArr = this.a;
        for (xy xyVar : xyVarArr) {
            if (xyVar != null) {
                nu1 nu1Var = (nu1) xyVar.c;
                float f2 = ((wn0) xyVar.d).e * this.H;
                nu1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                nu1Var.setAlpha(f2);
                nu1Var.setScaleX(pm.V1(0.4f, 1.0f, f2));
                nu1Var.setScaleY(pm.V1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = N;
        xy xyVar2 = xyVarArr[iArr2[0]];
        if (xyVar2 != null) {
            float M2 = ((wn0) xyVar2.d).e * pm.M(54.0f);
            ((nu1) xyVar2.c).setTranslationX(pm.M(1.0f) + this.I);
            this.I += M2;
        }
        int i = 0;
        while (true) {
            iArr = O;
            if (i >= 4) {
                break;
            }
            xy xyVar3 = xyVarArr[iArr[i]];
            if (xyVar3 != null) {
                nu1 nu1Var2 = (nu1) xyVar3.c;
                float M3 = ((wn0) xyVar3.d).e * pm.M(54.0f);
                nu1Var2.setTranslationX(((getMeasuredWidth() - nu1Var2.getMeasuredWidth()) - pm.M(1.0f)) - this.J);
                this.J += M3;
            }
            i++;
        }
        if (this.H < 1.0f) {
            xy xyVar4 = xyVarArr[iArr2[0]];
            if (xyVar4 != null) {
                nu1 nu1Var3 = (nu1) xyVar4.c;
                nu1Var3.setTranslationX(nu1Var3.getTranslationX() - ((1.0f - this.H) * this.I));
            }
            for (int i2 = 0; i2 < 4; i2++) {
                xy xyVar5 = xyVarArr[iArr[i2]];
                if (xyVar5 != null) {
                    nu1 nu1Var4 = (nu1) xyVar5.c;
                    nu1Var4.setTranslationX(((1.0f - this.H) * this.J) + nu1Var4.getTranslationX());
                }
            }
            float f3 = this.I;
            float f4 = this.H;
            this.I = f3 * f4;
            this.J *= f4;
        }
        float f5 = this.y.e;
        if (f5 > 0.0f && getMeasuredWidth() > 0) {
            float measuredWidth = getMeasuredWidth();
            for (int i3 = 0; i3 < getContainer().getChildCount(); i3++) {
                if (this.f.contains(getContainer().getChildAt(i3))) {
                    measuredWidth = Math.min(measuredWidth, r4.getLeft());
                    f = Math.max(f, r4.getRight());
                }
            }
            if (measuredWidth > f) {
                f = (measuredWidth + f) / 2.0f;
                measuredWidth = f;
            }
            this.I = pm.V1(this.I, measuredWidth - pm.M(3.33f), f5);
            this.J = pm.V1(this.J, (getMeasuredWidth() - f) - pm.M(17.66f), f5);
        }
        qu1 qu1Var = this.d;
        if (qu1Var != null) {
            float f6 = this.I;
            float f7 = this.J;
            r92 r92Var = ((ip1) qu1Var).b.Y;
            r92Var.J = f6;
            r92Var.K = f7;
            r92Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = pm.M(7.0f);
        int M3 = pm.M(7.0f);
        int i = N[0];
        xy[] xyVarArr = this.a;
        xy xyVar = xyVarArr[i];
        if (xyVar != null) {
            M2 += Math.round(((wn0) xyVar.d).e * pm.M(54.0f));
        }
        for (int i2 = 0; i2 < 4; i2++) {
            xy xyVar2 = xyVarArr[O[i2]];
            if (xyVar2 != null) {
                M3 = Math.round(((wn0) xyVar2.d).e * pm.M(54.0f)) + M3;
            }
        }
        FrameLayout frameLayout = this.e;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
        if (marginLayoutParams.leftMargin == M2 && marginLayoutParams.rightMargin == M3) {
            return;
        }
        marginLayoutParams.leftMargin = M2;
        marginLayoutParams.rightMargin = M3;
        if (z) {
            frameLayout.requestLayout();
        }
    }

    public final void c(int i, boolean z, boolean z2) {
        if (i >= 0) {
            xy[] xyVarArr = this.a;
            if (i < xyVarArr.length) {
                if (xyVarArr[i] == null) {
                    if (!z) {
                        return;
                    }
                    byte b = 1;
                    wn0 wn0Var = new wn0((i << 16) | 1, this, q33.h, 300L, false);
                    nu1 d = nu1.d(getContext(), this.n, this.r, this.h, M[i], 48);
                    if (i == 1) {
                        d.setContentDescription(md6.M0(2131746268, null));
                    } else if (i == 2) {
                        d.setContentDescription(md6.M0(2131752266, null));
                    } else if (i == 0) {
                        d.setContentDescription(md6.M0(2131745365, null));
                    } else if (i == 3) {
                        d.setContentDescription(md6.M0(2131752823, null));
                    }
                    bai.b(d, 0.13f, 2.0f);
                    d.setVisibility(8);
                    d.setOnClickListener(new lb(this, i, b));
                    addView(d, f2i.c(56.0f, 56));
                    xyVarArr[i] = new xy(d, wn0Var);
                    a();
                }
                ((wn0) xyVarArr[i].d).a(z, z2);
            }
        }
    }

    public final void d(boolean z) {
        boolean z2 = false;
        z2 = false;
        if (getVisibility() == 0 && getContainer().getVisibility() == 0) {
            boolean z3 = false;
            for (int i = 0; i < getContainer().getChildCount(); i++) {
                View childAt = getContainer().getChildAt(i);
                if (this.f.contains(childAt) && childAt.getVisibility() == 0) {
                    z3 = true;
                }
            }
            z2 = z3;
        }
        this.y.a(z2, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i = (int) (this.H * 255.0f * this.x.e);
        if (i > 0 && !this.s) {
            float M2 = this.I + pm.M(10.0f);
            float M3 = pm.M(9.0f);
            float measuredWidth = (getMeasuredWidth() - pm.M(10.0f)) - this.J;
            float measuredHeight = getMeasuredHeight() - pm.M(9.0f);
            RectF rectF = P;
            rectF.set(M2, M3, measuredWidth, measuredHeight);
            int i2 = this.L;
            Paint paint = this.K;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, pm.M(19.0f), pm.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            float M2 = this.I + pm.M(1.0f);
            float measuredWidth = (getMeasuredWidth() - pm.M(1.0f)) - this.J;
            float measuredHeight = getMeasuredHeight();
            RectF rectF = P;
            rectF.set(M2, 0.0f, measuredWidth, measuredHeight);
            Rect rect = pm.Q;
            rectF.round(rect);
            this.w.setBounds(rect);
            this.w.draw(canvas);
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // s84
    public final void f0(float f, int i) {
        xy xyVar;
        yh5 yh5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            xy[] xyVarArr = this.a;
            if (i2 >= xyVarArr.length || (xyVar = xyVarArr[i2]) == null) {
                return;
            }
            final byte b = 1;
            if (i3 == 1 && ((wn0) xyVar.d).f) {
                ql1 ql1Var = this.c[i2];
                if (ql1Var != null) {
                    final nu1 nu1Var = (nu1) xyVar.c;
                    boolean z = xyVar.b;
                    byte b2 = ql1Var.a;
                    final ku1 ku1Var = ql1Var.b;
                    switch (b2) {
                        case 28:
                            if (ku1Var.c1 == null && !z && (((yh5Var = ku1Var.e1) == null || !yh5Var.c0) && ai5.h.c())) {
                                final byte b3 = 0;
                                pm.i3(new Runnable() { // from class: rl1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        nu1 nu1Var2 = nu1Var;
                                        ku1 ku1Var2 = ku1Var;
                                        switch (b4) {
                                            case 0:
                                                if (ku1Var2.getParentActivity() != null) {
                                                    float f2 = ku1Var2.w.f(2).d / pm.p;
                                                    float width = ((nu1Var2.getWidth() / 2.0f) + (ku1Var2.q1.getWidth() - (nu1Var2.getX() + nu1Var2.getWidth()))) / pm.p;
                                                    yh5 yh5Var2 = new yh5(ku1Var2.getParentActivity(), 3);
                                                    ku1Var2.c1 = yh5Var2;
                                                    yh5Var2.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                                                    ku1Var2.c1.l(ku1Var2.P, null);
                                                    ku1Var2.c1.r(false);
                                                    ku1Var2.c1.v(md6.M0(2131750129, null));
                                                    ku1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    ku1Var2.q1.addView(ku1Var2.c1, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    yh5 yh5Var3 = ku1Var2.c1;
                                                    yh5Var3.u0 = new hm1(ku1Var2, (byte) 20);
                                                    yh5Var3.y();
                                                    ai5.h.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (ku1Var2.getParentActivity() != null) {
                                                    float f3 = ku1Var2.w.f(2).d / pm.p;
                                                    float width2 = ((nu1Var2.getWidth() / 2.0f) + (ku1Var2.q1.getWidth() - (nu1Var2.getX() + nu1Var2.getWidth()))) / pm.p;
                                                    yh5 yh5Var4 = new yh5(ku1Var2.getParentActivity(), 3);
                                                    ku1Var2.e1 = yh5Var4;
                                                    yh5Var4.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                                                    ku1Var2.e1.l(ku1Var2.P, null);
                                                    ku1Var2.e1.r(false);
                                                    ku1Var2.e1.w(md6.M0(2131743775, null), true);
                                                    ku1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    ku1Var2.q1.addView(ku1Var2.e1, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    yh5 yh5Var5 = ku1Var2.e1;
                                                    yh5Var5.u0 = new hm1(ku1Var2, (byte) 29);
                                                    yh5Var5.y();
                                                    ai5.f.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                }, 400L);
                                break;
                            }
                            break;
                        default:
                            if (ku1Var.e1 == null && !z && ai5.f.c()) {
                                pm.i3(new Runnable() { // from class: rl1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b;
                                        nu1 nu1Var2 = nu1Var;
                                        ku1 ku1Var2 = ku1Var;
                                        switch (b4) {
                                            case 0:
                                                if (ku1Var2.getParentActivity() != null) {
                                                    float f2 = ku1Var2.w.f(2).d / pm.p;
                                                    float width = ((nu1Var2.getWidth() / 2.0f) + (ku1Var2.q1.getWidth() - (nu1Var2.getX() + nu1Var2.getWidth()))) / pm.p;
                                                    yh5 yh5Var2 = new yh5(ku1Var2.getParentActivity(), 3);
                                                    ku1Var2.c1 = yh5Var2;
                                                    yh5Var2.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                                                    ku1Var2.c1.l(ku1Var2.P, null);
                                                    ku1Var2.c1.r(false);
                                                    ku1Var2.c1.v(md6.M0(2131750129, null));
                                                    ku1Var2.c1.p(1.0f, (-width) + 7.33f);
                                                    ku1Var2.q1.addView(ku1Var2.c1, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    yh5 yh5Var3 = ku1Var2.c1;
                                                    yh5Var3.u0 = new hm1(ku1Var2, (byte) 20);
                                                    yh5Var3.y();
                                                    ai5.h.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (ku1Var2.getParentActivity() != null) {
                                                    float f3 = ku1Var2.w.f(2).d / pm.p;
                                                    float width2 = ((nu1Var2.getWidth() / 2.0f) + (ku1Var2.q1.getWidth() - (nu1Var2.getX() + nu1Var2.getWidth()))) / pm.p;
                                                    yh5 yh5Var4 = new yh5(ku1Var2.getParentActivity(), 3);
                                                    ku1Var2.e1 = yh5Var4;
                                                    yh5Var4.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                                                    ku1Var2.e1.l(ku1Var2.P, null);
                                                    ku1Var2.e1.r(false);
                                                    ku1Var2.e1.w(md6.M0(2131743775, null), true);
                                                    ku1Var2.e1.p(1.0f, (-width2) + 7.33f);
                                                    ku1Var2.q1.addView(ku1Var2.e1, f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    yh5 yh5Var5 = ku1Var2.e1;
                                                    yh5Var5.u0 = new hm1(ku1Var2, (byte) 29);
                                                    yh5Var5.y();
                                                    ai5.f.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                }, 400L);
                                break;
                            }
                            break;
                    }
                }
                xyVar.b = true;
            }
        }
    }

    public FrameLayout getContainer() {
        return this.e;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        b(false);
        super.onMeasure(i, i2);
        a();
    }

    public void setAccentColor(int i) {
        this.L = i;
    }

    public void setCenterMenuVisible(boolean z) {
        this.s = z;
        this.e.setAlpha(z ? 0.0f : 1.0f);
        invalidate();
    }

    public void setOnButtonsTotalWidthChanged(qu1 qu1Var) {
        this.d = qu1Var;
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.H != f) {
            this.H = f;
            a();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        d(false);
    }

    @Override // xue
    public final void updateColors() {
        for (xy xyVar : this.a) {
            if (xyVar != null) {
                ((nu1) xyVar.c).updateColors();
            }
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
