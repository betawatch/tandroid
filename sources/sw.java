// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sw implements crf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // crf
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vw vwVar = (vw) obj;
                vwVar.x = i;
                vwVar.d.invalidate();
                break;
            case 1:
                rd5 rd5Var = (rd5) obj;
                rd5Var.k1.H0.k(i);
                ec5 ec5Var = rd5Var.s4;
                ec5Var.N = ec5Var.P;
                ec5Var.O = ec5Var.Q;
                ec5Var.R = 0.0f;
                ec5Var.S = 1;
                ec5Var.invalidate();
                break;
            case 2:
                break;
            case 3:
                ((pv5) obj).L = i;
                break;
            case 4:
                b18 b18Var = (b18) obj;
                LinearLayout linearLayout = b18Var.d;
                crf crfVar = b18Var.c;
                if (crfVar != null) {
                    crfVar.a(i);
                }
                int i2 = 0;
                while (i2 < linearLayout.getChildCount()) {
                    linearLayout.getChildAt(i2).setSelected(i2 == i);
                    i2++;
                }
                break;
            case 5:
            case 6:
                break;
            default:
                ((kxe) obj).f0.invalidate();
                break;
        }
    }

    @Override // crf
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vw vwVar = (vw) obj;
                float measuredWidth = vwVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    vwVar.w = c50.c(vwVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    vwVar.d.invalidate();
                    break;
                }
                break;
            case 2:
                uc5 uc5Var = (uc5) obj;
                uc5Var.p1 = i;
                uc5Var.o1 = f;
                uc5Var.z0();
                break;
            case 3:
                pv5 pv5Var = (pv5) obj;
                ey0 ey0Var = pv5Var.e;
                ey0Var.b = f;
                ey0Var.c = i;
                ey0Var.invalidate();
                float measuredWidth2 = pv5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (pv5Var.L * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 4:
                b18 b18Var = (b18) obj;
                b18Var.h = i;
                b18Var.n = f;
                if (b18Var.d.getChildAt(i) != null) {
                    b18Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    b18Var.invalidate();
                    crf crfVar = b18Var.c;
                    if (crfVar != null) {
                        crfVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 5:
                wx8 wx8Var = (wx8) obj;
                if (!wx8Var.a && Math.abs(i - wx8Var.x) == 1) {
                    int i3 = wx8Var.x;
                    if (i > i3) {
                        wx8Var.i(0, 1, 1);
                    } else if (i < i3) {
                        wx8Var.i(1, 0, 0);
                        wx8Var.i(2, 0, -1);
                    }
                }
                int i4 = wx8Var.x;
                int i5 = wx8Var.y;
                wx8Var.x = i;
                wx8Var.y = i2;
                if (i4 != i || i5 != i2) {
                    wx8Var.L = true;
                    wx8Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 6:
                b8a b8aVar = (b8a) obj;
                if (b8aVar.x) {
                    v7a v7aVar = b8aVar.h;
                    v7aVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = v7aVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            v7aVar.Q = null;
                        }
                        float f3 = (v7aVar.s / 2.0f) + ((-v7aVar.getMeasuredWidth()) / 2.0f) + ((r4 + v7aVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (v7aVar.s / 2.0f) + ((-v7aVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + v7aVar.n));
                        } else {
                            f2 = (v7aVar.s / 2.0f) + ((-v7aVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + v7aVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            v7aVar.e = f3;
                        } else {
                            v7aVar.e = pm.V1(f3, f2, f);
                        }
                        v7aVar.P = false;
                        v7aVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // crf
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                pv5 pv5Var = (pv5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (pv5Var.O) {
                            pv5Var.O = false;
                        }
                        if (pv5Var.x != pv5Var.d.getCurrentItem()) {
                            pv5Var.x = pv5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    pv5Var.O = true;
                    pv5Var.d.getCurrentItem();
                    pv5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 4:
                b18 b18Var = (b18) obj;
                if (i == 0) {
                    b18Var.d(b18Var.e.getCurrentItem(), 0);
                }
                crf crfVar = b18Var.c;
                if (crfVar != null) {
                    crfVar.c(i);
                    break;
                }
                break;
            case 6:
                b8a b8aVar = (b8a) obj;
                if (i == 1) {
                    b8aVar.x = true;
                    break;
                }
                break;
        }
    }

    private final void d(int i) {
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }

    private final void g(int i) {
    }

    private final void h(int i) {
    }

    private final void k(int i) {
    }

    private final void l(int i) {
    }

    private final void m(int i) {
    }

    private final void i(float f, int i, int i2) {
    }

    private final void j(float f, int i, int i2) {
    }
}
