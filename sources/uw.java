// default package

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import org.telegram.messenger.Intro;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uw implements yif {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yif
    public final void a(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yw ywVar = (yw) obj;
                ywVar.x = i;
                ywVar.d.invalidate();
                break;
            case 1:
                og5 og5Var = (og5) obj;
                og5Var.k1.H0.k(i);
                ze5 ze5Var = og5Var.s4;
                ze5Var.N = ze5Var.P;
                ze5Var.O = ze5Var.Q;
                ze5Var.R = 0.0f;
                ze5Var.S = 1;
                ze5Var.invalidate();
                break;
            case 2:
                break;
            case 3:
                ((bz5) obj).L = i;
                break;
            case 4:
                l58 l58Var = (l58) obj;
                LinearLayout linearLayout = l58Var.d;
                yif yifVar = l58Var.c;
                if (yifVar != null) {
                    yifVar.a(i);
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
                ((ooe) obj).f0.invalidate();
                break;
        }
    }

    @Override // yif
    public final void b(float f, int i, int i2) {
        float f2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yw ywVar = (yw) obj;
                float measuredWidth = ywVar.b.getMeasuredWidth();
                if (measuredWidth != 0.0f) {
                    ywVar.w = h50.c(ywVar.x, measuredWidth, (i * measuredWidth) + i2, measuredWidth);
                    ywVar.d.invalidate();
                    break;
                }
                break;
            case 2:
                pf5 pf5Var = (pf5) obj;
                pf5Var.p1 = i;
                pf5Var.o1 = f;
                pf5Var.A0();
                break;
            case 3:
                bz5 bz5Var = (bz5) obj;
                py0 py0Var = bz5Var.e;
                py0Var.b = f;
                py0Var.c = i;
                py0Var.invalidate();
                float measuredWidth2 = bz5Var.d.getMeasuredWidth();
                if (measuredWidth2 != 0.0f) {
                    Intro.setScrollOffset((((i * measuredWidth2) + i2) - (bz5Var.L * measuredWidth2)) / measuredWidth2);
                    break;
                }
                break;
            case 4:
                l58 l58Var = (l58) obj;
                l58Var.h = i;
                l58Var.n = f;
                if (l58Var.d.getChildAt(i) != null) {
                    l58Var.d(i, (int) (r0.getChildAt(i).getWidth() * f));
                    l58Var.invalidate();
                    yif yifVar = l58Var.c;
                    if (yifVar != null) {
                        yifVar.b(f, i, i2);
                        break;
                    }
                }
                break;
            case 5:
                a39 a39Var = (a39) obj;
                if (!a39Var.a && Math.abs(i - a39Var.x) == 1) {
                    int i3 = a39Var.x;
                    if (i > i3) {
                        a39Var.i(0, 1, 1);
                    } else if (i < i3) {
                        a39Var.i(1, 0, 0);
                        a39Var.i(2, 0, -1);
                    }
                }
                int i4 = a39Var.x;
                int i5 = a39Var.y;
                a39Var.x = i;
                a39Var.y = i2;
                if (i4 != i || i5 != i2) {
                    a39Var.L = true;
                    a39Var.postInvalidateOnAnimation();
                    break;
                }
                break;
            case 6:
                dea deaVar = (dea) obj;
                if (deaVar.x) {
                    xda xdaVar = deaVar.h;
                    xdaVar.d.abortAnimation();
                    if (Math.abs(f) <= 1.0f) {
                        ValueAnimator valueAnimator = xdaVar.Q;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            xdaVar.Q = null;
                        }
                        float f3 = (xdaVar.s / 2.0f) + ((-xdaVar.getMeasuredWidth()) / 2.0f) + ((r4 + xdaVar.n) * i);
                        if (f > 0.0f) {
                            f2 = (xdaVar.s / 2.0f) + ((-xdaVar.getMeasuredWidth()) / 2.0f) + ((i + 1) * (r4 + xdaVar.n));
                        } else {
                            f2 = (xdaVar.s / 2.0f) + ((-xdaVar.getMeasuredWidth()) / 2.0f) + ((i - 1) * (r4 + xdaVar.n));
                            f = -f;
                        }
                        if (f == 0.0f) {
                            xdaVar.e = f3;
                        } else {
                            xdaVar.e = nm.V1(f3, f2, f);
                        }
                        xdaVar.P = false;
                        xdaVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // yif
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                bz5 bz5Var = (bz5) obj;
                if (i != 1) {
                    if (i == 0 || i == 2) {
                        if (bz5Var.O) {
                            bz5Var.O = false;
                        }
                        if (bz5Var.x != bz5Var.d.getCurrentItem()) {
                            bz5Var.x = bz5Var.d.getCurrentItem();
                            break;
                        }
                    }
                } else {
                    bz5Var.O = true;
                    bz5Var.d.getCurrentItem();
                    bz5Var.d.getMeasuredWidth();
                    break;
                }
                break;
            case 4:
                l58 l58Var = (l58) obj;
                if (i == 0) {
                    l58Var.d(l58Var.e.getCurrentItem(), 0);
                }
                yif yifVar = l58Var.c;
                if (yifVar != null) {
                    yifVar.c(i);
                    break;
                }
                break;
            case 6:
                dea deaVar = (dea) obj;
                if (i == 1) {
                    deaVar.x = true;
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
