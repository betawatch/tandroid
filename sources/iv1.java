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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class iv1 extends FrameLayout implements b94, hqb {
    public static final int[] J = {R.drawable.msg_search, R.drawable.input_gift_s, R.drawable.input_message, R.drawable.msg_help, R.drawable.msg_help};
    public static final int[] K = {0};
    public static final int[] L = {1, 2, 3, 4};
    public static final RectF M = new RectF();
    public float E;
    public float F;
    public float G;
    public final Paint H;
    public int I;
    public final qx[] a;
    public final View.OnClickListener[] b;
    public final gl1[] c;
    public hv1 d;
    public final FrameLayout e;
    public final HashSet f;
    public final kqb h;
    public final ll0 n;
    public final bl0 r;
    public boolean s;
    public jl0 w;
    public final fm0 x;
    public final fm0 y;

    public iv1(Context context, kqb kqbVar, bl0 bl0Var, ll0 ll0Var) {
        super(context);
        this.a = new qx[5];
        this.b = new View.OnClickListener[5];
        this.c = new gl1[5];
        this.f = new HashSet();
        t43 t43Var = t43.h;
        this.x = new fm0(99, this, t43Var, 320L, false);
        this.y = new fm0(100, this, t43Var, 320L, false);
        this.H = new Paint(1);
        this.I = 0;
        this.n = ll0Var;
        this.r = bl0Var;
        this.h = kqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipToOutline(true);
        float M2 = gl.M(22.0f);
        xi xiVar = pkc.a;
        frameLayout.setOutlineProvider(new nkc(0, M2));
        addView(frameLayout, que.e(-1, 44, 16));
    }

    public final void a() {
        int[] iArr;
        float f = 0.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        qx[] qxVarArr = this.a;
        for (qx qxVar : qxVarArr) {
            if (qxVar != null) {
                ev1 ev1Var = (ev1) qxVar.c;
                float f2 = ((fm0) qxVar.d).e * this.E;
                ev1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                ev1Var.setAlpha(f2);
                ev1Var.setScaleX(gl.S1(0.4f, 1.0f, f2));
                ev1Var.setScaleY(gl.S1(0.4f, 1.0f, f2));
            }
        }
        int[] iArr2 = K;
        qx qxVar2 = qxVarArr[iArr2[0]];
        if (qxVar2 != null) {
            float M2 = ((fm0) qxVar2.d).e * gl.M(54.0f);
            ((ev1) qxVar2.c).setTranslationX(gl.M(1.0f) + this.F);
            this.F += M2;
        }
        int i = 0;
        while (true) {
            iArr = L;
            if (i >= 4) {
                break;
            }
            qx qxVar3 = qxVarArr[iArr[i]];
            if (qxVar3 != null) {
                ev1 ev1Var2 = (ev1) qxVar3.c;
                float M3 = ((fm0) qxVar3.d).e * gl.M(54.0f);
                ev1Var2.setTranslationX(((getMeasuredWidth() - ev1Var2.getMeasuredWidth()) - gl.M(1.0f)) - this.G);
                this.G += M3;
            }
            i++;
        }
        if (this.E < 1.0f) {
            qx qxVar4 = qxVarArr[iArr2[0]];
            if (qxVar4 != null) {
                ev1 ev1Var3 = (ev1) qxVar4.c;
                ev1Var3.setTranslationX(ev1Var3.getTranslationX() - ((1.0f - this.E) * this.F));
            }
            for (int i2 = 0; i2 < 4; i2++) {
                qx qxVar5 = qxVarArr[iArr[i2]];
                if (qxVar5 != null) {
                    ev1 ev1Var4 = (ev1) qxVar5.c;
                    ev1Var4.setTranslationX(((1.0f - this.E) * this.G) + ev1Var4.getTranslationX());
                }
            }
            float f3 = this.F;
            float f4 = this.E;
            this.F = f3 * f4;
            this.G *= f4;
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
            this.F = gl.S1(this.F, measuredWidth - gl.M(3.33f), f5);
            this.G = gl.S1(this.G, (getMeasuredWidth() - f) - gl.M(17.66f), f5);
        }
        hv1 hv1Var = this.d;
        if (hv1Var != null) {
            float f6 = this.F;
            float f7 = this.G;
            ga2 ga2Var = ((gl1) hv1Var).b.U;
            ga2Var.G = f6;
            ga2Var.H = f7;
            ga2Var.invalidate();
        }
    }

    public final void b(boolean z) {
        int M2 = gl.M(7.0f);
        int M3 = gl.M(7.0f);
        int i = K[0];
        qx[] qxVarArr = this.a;
        qx qxVar = qxVarArr[i];
        if (qxVar != null) {
            M2 += ((fm0) qxVar.d).f ? gl.M(54.0f) : 0;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            qx qxVar2 = qxVarArr[L[i2]];
            if (qxVar2 != null) {
                M3 += ((fm0) qxVar2.d).f ? gl.M(54.0f) : 0;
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
            qx[] qxVarArr = this.a;
            if (i < qxVarArr.length) {
                if (qxVarArr[i] == null) {
                    if (!z) {
                        return;
                    }
                    byte b = 1;
                    fm0 fm0Var = new fm0((i << 16) | 1, this, t43.h, 300L, false);
                    ev1 d = ev1.d(getContext(), this.n, this.r, this.h, J[i], 48);
                    if (i == 1) {
                        d.setContentDescription(sc6.M0(2131746456, null));
                    } else if (i == 2) {
                        d.setContentDescription(sc6.M0(2131752299, null));
                    } else if (i == 0) {
                        d.setContentDescription(sc6.M0(2131745556, null));
                    } else if (i == 3) {
                        d.setContentDescription(sc6.M0(2131752853, null));
                    }
                    g1f.b(d, 0.13f, 2.0f);
                    d.setVisibility(8);
                    d.setOnClickListener(new hb(this, i, b));
                    addView(d, que.c(56.0f, 56));
                    qxVarArr[i] = new qx(d, fm0Var);
                    a();
                }
                ((fm0) qxVarArr[i].d).a(z, z2);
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
        int i = (int) (this.E * 255.0f * this.x.e);
        if (i > 0 && !this.s) {
            float M2 = this.F + gl.M(10.0f);
            float M3 = gl.M(9.0f);
            float measuredWidth = (getMeasuredWidth() - gl.M(10.0f)) - this.G;
            float measuredHeight = getMeasuredHeight() - gl.M(9.0f);
            RectF rectF = M;
            rectF.set(M2, M3, measuredWidth, measuredHeight);
            int i2 = this.I;
            Paint paint = this.H;
            paint.setColor(i2);
            paint.setAlpha(i);
            canvas.drawRoundRect(rectF, gl.M(19.0f), gl.M(19.0f), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.e && this.w != null && !this.s) {
            float M2 = this.F + gl.M(1.0f);
            float measuredWidth = (getMeasuredWidth() - gl.M(1.0f)) - this.G;
            float measuredHeight = getMeasuredHeight();
            RectF rectF = M;
            rectF.set(M2, 0.0f, measuredWidth, measuredHeight);
            Rect rect = gl.Q;
            rectF.round(rect);
            this.w.setBounds(rect);
            this.w.draw(canvas);
        }
        return super.drawChild(canvas, view, j);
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
        this.I = i;
    }

    public void setCenterMenuVisible(boolean z) {
        this.s = z;
        this.e.setAlpha(z ? 0.0f : 1.0f);
        invalidate();
    }

    public void setOnButtonsTotalWidthChanged(hv1 hv1Var) {
        this.d = hv1Var;
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.E != f) {
            this.E = f;
            a();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        d(false);
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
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
            qx[] qxVarArr = this.a;
            if (i2 >= qxVarArr.length || qxVarArr[i2] == null || i3 != 1) {
                return;
            }
            b(true);
            a();
            invalidate();
        }
    }

    @Override // hqb
    public final void updateColors() {
        for (qx qxVar : this.a) {
            if (qxVar != null) {
                ((ev1) qxVar.c).updateColors();
            }
        }
    }

    @Override // b94
    public final void v0(float f, int i) {
        qx qxVar;
        jh5 jh5Var;
        if (i == 99 || i == 100) {
            invalidate();
        }
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            qx[] qxVarArr = this.a;
            if (i2 >= qxVarArr.length || (qxVar = qxVarArr[i2]) == null) {
                return;
            }
            final byte b = 1;
            if (i3 == 1 && ((fm0) qxVar.d).f) {
                gl1 gl1Var = this.c[i2];
                if (gl1Var != null) {
                    final ev1 ev1Var = (ev1) qxVar.c;
                    boolean z = qxVar.b;
                    byte b2 = gl1Var.a;
                    final cv1 cv1Var = gl1Var.b;
                    switch (b2) {
                        case 26:
                            if (cv1Var.Y0 == null && !z && (((jh5Var = cv1Var.a1) == null || !jh5Var.W) && lh5.h.c())) {
                                gl.e3(new Runnable() { // from class: zl1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b;
                                        ev1 ev1Var2 = ev1Var;
                                        cv1 cv1Var2 = cv1Var;
                                        switch (b3) {
                                            case 0:
                                                if (cv1Var2.getParentActivity() != null) {
                                                    float f2 = cv1Var2.w.f(2).d / gl.p;
                                                    float width = ((ev1Var2.getWidth() / 2.0f) + (cv1Var2.m1.getWidth() - (ev1Var2.getX() + ev1Var2.getWidth()))) / gl.p;
                                                    jh5 jh5Var2 = new jh5(cv1Var2.getParentActivity(), 3);
                                                    cv1Var2.a1 = jh5Var2;
                                                    jh5Var2.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                                                    cv1Var2.a1.l(cv1Var2.L);
                                                    cv1Var2.a1.q(false);
                                                    jh5 jh5Var3 = cv1Var2.a1;
                                                    String M0 = sc6.M0(2131744069, null);
                                                    if (jh5Var3.getMeasuredWidth() < 0) {
                                                        jh5Var3.H = M0;
                                                    } else {
                                                        jh5Var3.I.t(M0, !sc6.a0, true);
                                                    }
                                                    cv1Var2.a1.o(1.0f, (-width) + 7.33f);
                                                    cv1Var2.m1.addView(cv1Var2.a1, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    jh5 jh5Var4 = cv1Var2.a1;
                                                    jh5Var4.r0 = new jm1(cv1Var2, (byte) 26);
                                                    jh5Var4.w();
                                                    lh5.f.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (cv1Var2.getParentActivity() != null) {
                                                    float f3 = cv1Var2.w.f(2).d / gl.p;
                                                    float width2 = ((ev1Var2.getWidth() / 2.0f) + (cv1Var2.m1.getWidth() - (ev1Var2.getX() + ev1Var2.getWidth()))) / gl.p;
                                                    jh5 jh5Var5 = new jh5(cv1Var2.getParentActivity(), 3);
                                                    cv1Var2.Y0 = jh5Var5;
                                                    jh5Var5.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                                                    cv1Var2.Y0.l(cv1Var2.L);
                                                    cv1Var2.Y0.q(false);
                                                    cv1Var2.Y0.u(sc6.M0(2131750202, null));
                                                    cv1Var2.Y0.o(1.0f, (-width2) + 7.33f);
                                                    cv1Var2.m1.addView(cv1Var2.Y0, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    jh5 jh5Var6 = cv1Var2.Y0;
                                                    jh5Var6.r0 = new jm1(cv1Var2, (byte) 10);
                                                    jh5Var6.w();
                                                    lh5.h.b();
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
                            if (cv1Var.a1 == null && !z && lh5.f.c()) {
                                final byte b3 = 0;
                                gl.e3(new Runnable() { // from class: zl1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        ev1 ev1Var2 = ev1Var;
                                        cv1 cv1Var2 = cv1Var;
                                        switch (b32) {
                                            case 0:
                                                if (cv1Var2.getParentActivity() != null) {
                                                    float f2 = cv1Var2.w.f(2).d / gl.p;
                                                    float width = ((ev1Var2.getWidth() / 2.0f) + (cv1Var2.m1.getWidth() - (ev1Var2.getX() + ev1Var2.getWidth()))) / gl.p;
                                                    jh5 jh5Var2 = new jh5(cv1Var2.getParentActivity(), 3);
                                                    cv1Var2.a1 = jh5Var2;
                                                    jh5Var2.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                                                    cv1Var2.a1.l(cv1Var2.L);
                                                    cv1Var2.a1.q(false);
                                                    jh5 jh5Var3 = cv1Var2.a1;
                                                    String M0 = sc6.M0(2131744069, null);
                                                    if (jh5Var3.getMeasuredWidth() < 0) {
                                                        jh5Var3.H = M0;
                                                    } else {
                                                        jh5Var3.I.t(M0, !sc6.a0, true);
                                                    }
                                                    cv1Var2.a1.o(1.0f, (-width) + 7.33f);
                                                    cv1Var2.m1.addView(cv1Var2.a1, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f2 + 50.0f));
                                                    jh5 jh5Var4 = cv1Var2.a1;
                                                    jh5Var4.r0 = new jm1(cv1Var2, (byte) 26);
                                                    jh5Var4.w();
                                                    lh5.f.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (cv1Var2.getParentActivity() != null) {
                                                    float f3 = cv1Var2.w.f(2).d / gl.p;
                                                    float width2 = ((ev1Var2.getWidth() / 2.0f) + (cv1Var2.m1.getWidth() - (ev1Var2.getX() + ev1Var2.getWidth()))) / gl.p;
                                                    jh5 jh5Var5 = new jh5(cv1Var2.getParentActivity(), 3);
                                                    cv1Var2.Y0 = jh5Var5;
                                                    jh5Var5.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                                                    cv1Var2.Y0.l(cv1Var2.L);
                                                    cv1Var2.Y0.q(false);
                                                    cv1Var2.Y0.u(sc6.M0(2131750202, null));
                                                    cv1Var2.Y0.o(1.0f, (-width2) + 7.33f);
                                                    cv1Var2.m1.addView(cv1Var2.Y0, que.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, f3 + 50.0f));
                                                    jh5 jh5Var6 = cv1Var2.Y0;
                                                    jh5Var6.r0 = new jm1(cv1Var2, (byte) 10);
                                                    jh5Var6.w();
                                                    lh5.h.b();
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
                qxVar.b = true;
            }
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
